package br.com.links_keeper_back_springboot.security;

import java.time.Instant;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

@Service
public class JwtTokenService {

	private final JwtEncoder jwtEncoder;
	private final JwtDecoder jwtDecoder;
	private final JwtProperties properties;

	/**
	 * Cria o serviço com o codificador JWT e as propriedades de emissão configuradas.
	 * @param jwtEncoder componente responsável por assinar os tokens
	 * @param jwtDecoder componente que valida a assinatura e as claims dos tokens
	 * @param properties emissor e duração de validade dos tokens
	 */
	public JwtTokenService(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder, JwtProperties properties) {
		this.jwtEncoder = jwtEncoder;
		this.jwtDecoder = jwtDecoder;
		this.properties = properties;
	}

	/**
	 * Gera um token HS256 com emissor, sujeito e horários de emissão e expiração.
	 * @param subject identidade que será registrada como sujeito do token
	 * @return token JWT assinado e serializado
	 * @throws IllegalArgumentException se o sujeito for nulo ou estiver em branco
	 */
	public String generateToken(String subject) {
		if (subject == null || subject.isBlank()) {
			throw new IllegalArgumentException("O sujeito do token é obrigatório.");
		}

		Instant issuedAt = Instant.now();
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(properties.getIssuer())
				.subject(subject)
				.issuedAt(issuedAt)
				.expiresAt(issuedAt.plus(properties.getExpiration()))
				.build();

		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}

	/**
	 * Verifica se o token pode ser decodificado e passou pelas validações configuradas.
	 * @param token JWT serializado, sem o prefixo "Bearer "
	 * @return {@code true} se assinatura, emissor e validade forem aceitos; caso contrário, {@code false}
	 */
	public boolean isTokenValid(String token) {
		if (token == null || token.isBlank()) {
			return false;
		}

		try {
			jwtDecoder.decode(token);
			return true;
		} catch (JwtException exception) {
			return false;
		}
	}
}
