package com.ecommerce.user.models;

import com.ecommerce.common.models.Auditable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User extends Auditable {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false, length = 36)
    private String id;

    @Column(name = "token",unique = true)
    private String token;

    @NotBlank
    @Size(max = 30)
    @Column(name = "first_name",nullable = false,length = 30)
    private String firstName;

    @NotBlank
    @Size(max = 30)
    @Column(name = "last_name",nullable = false,length = 30)
    private String lastName;

    @Transient
    private String fullName;

    @Email
    @NotBlank
    @Size(max = 50)
    @Column(name = "email", nullable = false, unique = true, length = 50)
    private String email;

    @NotBlank
    @Column(name = "password", nullable = false)
    private String password;

    private String phoneNumber;

    @Enumerated(value = EnumType.STRING)
    private UserRole role;

    @PrePersist
    public void prePersist(){
        if(this.id == null){
            this.id = UUID.randomUUID().toString();
        }
        if (this.getCreatedBy() == null){
            this.setCreatedBy(this.getEmail());
        }
    }
}
