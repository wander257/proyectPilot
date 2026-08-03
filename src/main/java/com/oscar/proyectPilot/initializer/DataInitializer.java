package com.oscar.proyectPilot.initializer;

import com.oscar.proyectPilot.config.properties.AdminProperties;
import com.oscar.proyectPilot.entity.Role;
import com.oscar.proyectPilot.entity.User;
import com.oscar.proyectPilot.enums.RoleStatus;
import com.oscar.proyectPilot.enums.UserStatus;
import com.oscar.proyectPilot.repository.RoleRepository;
import com.oscar.proyectPilot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminProperties adminProperties;

    @Override
    public void run(String... args) {

        initializeRoles();

        initializeAdmin();

        System.out.println("===== SYSTEM INITIALIZATION COMPLETED =====");
    }

    private void initializeRoles() {

        createRoleIfNotExists("ADMIN", "System Administrator");
        createRoleIfNotExists("PROJECT_MANAGER", "Project Manager");
        createRoleIfNotExists("DEVELOPER", "Software Developer");
        createRoleIfNotExists("CLIENT", "Client User");

        System.out.println("Roles initialized.");
    }

    private void initializeAdmin() {

        if (userRepository.count() > 0) {
            System.out.println("Users already exist. Administrator creation skipped.");
            return;
        }

        Role adminRole = roleRepository.findByName("ADMIN")
                .orElseThrow(() ->
                        new IllegalStateException("ADMIN role not found."));

        User admin = User.builder()
                .firstName(adminProperties.getFirstName())
                .lastName(adminProperties.getLastName())
                .email(adminProperties.getEmail())
                .password(passwordEncoder.encode(adminProperties.getPassword()))
                .phone("")
                .profilePhoto(null)
                .language("es-CO")
                .timezone("America/Bogota")
                .status(UserStatus.ACTIVE)
                .role(adminRole)
                .build();

        userRepository.save(admin);

        System.out.println("Default administrator created.");
    }

    private void createRoleIfNotExists(
            String name,
            String description) {

        if (roleRepository.existsByName(name)) {
            return;
        }

        Role role = Role.builder()
                .name(name)
                .description(description)
                .status(RoleStatus.ACTIVE)
                .build();

        roleRepository.save(role);
    }

}