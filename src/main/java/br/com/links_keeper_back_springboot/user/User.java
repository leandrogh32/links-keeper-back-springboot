package br.com.links_keeper_back_springboot.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(nullable = false, unique = true, length = 255)
    private String username;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

	/** Construtor exigido pelo JPA para materializar a entidade. */
    protected User() {
    }

	/** Inicializa os horários de criação e atualização antes da primeira persistência. */
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

	/** Atualiza o horário de alteração antes de persistir mudanças na entidade. */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

	/** Retorna o identificador UUID da conta. */
    public UUID getId() {
        return id;
    }

	/** Retorna o nome de usuário da conta. */
    public String getUsername() {
        return username;
    }

	/**
	 * Define o nome de usuário da conta.
	 * @param username nome de usuário a ser armazenado
	 */
    public void setUsername(String username) {
        this.username = username;
    }

	/** Retorna o endereço de e-mail da conta. */
    public String getEmail() {
        return email;
    }

	/**
	 * Define o endereço de e-mail da conta.
	 * @param email endereço de e-mail a ser armazenado
	 */
    public void setEmail(String email) {
        this.email = email;
    }

	/** Retorna o valor armazenado para a senha da conta. */
    public String getPassword() {
        return password;
    }

	/**
	 * Define o valor da senha da conta.
	 * @param password senha no formato esperado pela camada de autenticação
	 */
    public void setPassword(String password) {
        this.password = password;
    }

	/** Retorna a data e hora em que a conta foi criada. */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

	/** Retorna a data e hora da última alteração da conta. */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
