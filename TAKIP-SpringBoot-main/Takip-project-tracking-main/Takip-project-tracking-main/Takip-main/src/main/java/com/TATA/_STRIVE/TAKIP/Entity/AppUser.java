package com.TATA._STRIVE.TAKIP.Entity;

import jakarta.persistence.*;   // For @Entity, @Table, @Id, etc.
import lombok.*;               // For @Getter, @Setter, @NoArgsConstructor, etc.

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;
}
