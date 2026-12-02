package com.jobipro.smartrecruitbe.user;

import com.jobipro.smartrecruitbe.shared.validations.ValidBCryptPassword;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name ="users")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false , unique = true)
    private String email;

    @Column(name = "full_name",nullable = false)
    private String fullName;

    @Size(min = 2)
    @NotBlank
    @ValidBCryptPassword
    private String password;


    @Column(name = "user_type",nullable = false)
    @Enumerated(EnumType.STRING)
    private UserEnum userType;

}
