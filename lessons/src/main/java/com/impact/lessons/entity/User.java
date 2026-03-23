package com.impact.lessons.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_personal_data")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(mappedBy = "user")
    private UserCredentials credentials;

    @OneToOne(mappedBy = "user")
    private UserPersonalData personalData;

    @OneToOne(mappedBy = "user")
    private UserStatus status;
}
