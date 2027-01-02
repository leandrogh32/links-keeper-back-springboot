package br.com.links_keeper_back_springboot.security;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "security.jwt")
public class JwtProperties {

	private String secret;
	private String issuer;
	private Duration expiration;

	/** Retorna a chave Base64 usada para assinar e validar tokens JWT. */
	public String getSecret() {
		return secret;
	}

	/**
	 * Define a chave Base64 usada para assinar e validar tokens JWT.
	 * @param secret chave de assinatura codificada em Base64
	 */
	public void setSecret(String secret) {
		this.secret = secret;
	}

	/** Retorna o emissor configurado para os tokens JWT. */
	public String getIssuer() {
		return issuer;
	}

	/**
	 * Define o emissor esperado e incluído nos tokens JWT.
	 * @param issuer identificador do emissor dos tokens
	 */
	public void setIssuer(String issuer) {
		this.issuer = issuer;
	}

	/** Retorna o tempo de validade configurado para os tokens JWT. */
	public Duration getExpiration() {
		return expiration;
	}

	/**
	 * Define o tempo de validade dos tokens JWT.
	 * @param expiration duração de validade do token
	 */
	public void setExpiration(Duration expiration) {
		this.expiration = expiration;
	}
}
