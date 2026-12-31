package br.devcadim.ecommerce_api.entity;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "tb_users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email", unique = true, nullable = false)
    private String email;


    @Column(name = "password", unique = true, nullable = false)
    private String password;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isDeleted() {
        return this.deletedAt != null;
    }

    public void markAsDeleted() {
        if( this.deletedAt == null) {
            this.deletedAt = Instant.now();
        }
    }

    public void restore() {
        this.deletedAt = null;
    }


    @PrePersist
    protected void onCreate() {
        if( this.createdAt == null ) {
            this.createdAt = Instant.now();
        }
    }

}
