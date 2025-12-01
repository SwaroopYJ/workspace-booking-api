package com.example.workspaceapi.workSpaceApi.config;

import com.example.workspaceapi.workSpaceApi.model.RoleModel;
import com.example.workspaceapi.workSpaceApi.model.UserModel;
import com.example.workspaceapi.workSpaceApi.repo.RoleRepo;
import com.example.workspaceapi.workSpaceApi.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    @Autowired
    private UserRepo userRepo;
    @Autowired private RoleRepo roleRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if(roleRepo.count() == 0) {
            System.out.println("🔥 Creating Roles...");
            createRoles();

            System.out.println("🔥 Creating Users...");
            createUsers();

            System.out.println("✅ DataLoader Complete!");
        }
    }

    private void createRoles() {
        roleRepo.saveAll(List.of(
                RoleModel.builder().role("ADMIN").build(),
                RoleModel.builder().role("USER").build()
        ));
    }

    private void createUsers() {
        RoleModel adminRole = roleRepo.findByRole("ADMIN").orElseThrow();
        RoleModel userRole = roleRepo.findByRole("USER").orElseThrow();

        userRepo.saveAll(List.of(
                UserModel.builder()
                        .name("admin").email("admin@gmail.com")
                        .password(passwordEncoder.encode("password"))
                        .roleModel(adminRole).build(),
                UserModel.builder()
                        .name("user").email("user@gmail.com")
                        .password(passwordEncoder.encode("password1"))
                        .roleModel(userRole).build()
        ));
    }
}
