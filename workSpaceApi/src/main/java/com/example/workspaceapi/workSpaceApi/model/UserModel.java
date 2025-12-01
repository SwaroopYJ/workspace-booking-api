package com.example.workspaceapi.workSpaceApi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Table(name = "users")
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name= "user_name")
    private String name;
    @Column(name = "email", unique = true)
    private String email;
    @Column(name="password", nullable = false)
    private String  password;
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", referencedColumnName = "id")
    private RoleModel roleModel;


}
