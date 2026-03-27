package com.lcdw.electronic.store.electronicstore.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
    @Id
    private String userId;
    @Column(name="user_name",length = 10)
    private String name;
    @Column(name="user_email",unique = true)
    private String email;
    @Column(name="user_password")
    private String password;
    @Column(name="user_gender")
    private String gender;
    private String about;
    @Column(name="user-image-name")
    private String image_name;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}
