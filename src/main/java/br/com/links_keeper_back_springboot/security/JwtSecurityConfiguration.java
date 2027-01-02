package br.com.links_keeper_back_springboot.security;

import java.util.Base64;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.nimbusds.jose.jwk.source.ImmutableSecret;

@Configuration
@EnableConfigurationProperties(JwtProperties.class)
public class JwtSecurityConfiguration {

	/**
	 * Decodifica e valida a chave Base64 configurada para o algoritmo HS256.
	 * @param properties valores JWT carregados da configuração da aplicação
	 * @return chave HMAC usada pelo codificador e pelo decodificador JWT
	 * @throws IllegalStateException se a chave não for Base64 válida ou tiver menos de 32 bytes
	 */
	@Bean
	SecretKey jwtSecretKey(JwtProperties properties) {
		try {
			byte[] keyBytes = Base64.getDecoder().decode(properties.getSecret());
			if (keyBytes.length < 32) {
				throw new IllegalStateException("JWT_SECRET deve conter ao menos 32 bytes após a decodificação Base64.");
			}
			return new SecretKeySpec(keyBytes, "HmacSHA256");
		} catch (IllegalArgumentException exception) {
			throw new IllegalStateException("JWT_SECRET deve ser uma chave válida codificada em Base64.", exception);
		}
	}

	/**
	 * Cria o componente que assina tokens JWT usando a chave HMAC configurada.
	 * @param jwtSecretKey chave HMAC validada
	 * @return codificador de tokens JWT
	 */
	@Bean
	JwtEncoder jwtEncoder(SecretKey jwtSecretKey) {
		return new NimbusJwtEncoder(new ImmutableSecret<>(jwtSecretKey));
	}

	/**
	 * Cria o componente que valida assinatura, validade e emissor dos tokens recebidos.
	 * @param jwtSecretKey chave HMAC validada
	 * @param properties configuração que contém o emissor JWT esperado
	 * @return decodificador e validador de tokens JWT
	 */
	@Bean
	JwtDecoder jwtDecoder(SecretKey jwtSecretKey, JwtProperties properties) {
		NimbusJwtDecoder decoder = NimbusJwtDecoder.withSecretKey(jwtSecretKey)
				.macAlgorithm(MacAlgorithm.HS256)
				.build();
		decoder.setJwtValidator(JwtValidators.createDefaultWithIssuer(properties.getIssuer()));
		return decoder;
	}

	/**
	 * Configura a API como stateless e exige autenticação JWT em todas as rotas.
	 * @param http construtor HTTP fornecido pelo Spring Security
	 * @return cadeia de filtros de segurança configurada
	 * @throws Exception se o Spring Security não conseguir construir a cadeia de filtros
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
				.oauth2ResourceServer(resourceServer -> resourceServer.jwt(Customizer.withDefaults()))
				.build();
	}
}
