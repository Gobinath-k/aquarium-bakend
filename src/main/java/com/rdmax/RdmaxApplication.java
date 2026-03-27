package com.rdmax;

import com.rdmax.entity.Role;
import com.rdmax.entity.User;
import com.rdmax.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class RdmaxApplication {
    public static void main(String[] args) {
        SpringApplication.run(RdmaxApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            userRepository.findByEmail("admin@rdmax.com").ifPresentOrElse(
                admin -> {
                    admin.setPassword(passwordEncoder.encode("Admin@123"));
                    admin.setRole(Role.ADMIN);
                    userRepository.save(admin);
                    System.out.println("Admin user updated successfully.");
                },
                () -> {
                    User admin = User.builder()
                            .name("System Admin")
                            .email("admin@rdmax.com")
                            .password(passwordEncoder.encode("Admin@123"))
                            .role(Role.ADMIN)
                            .build();
                    userRepository.save(admin);
                    System.out.println("Admin user created successfully.");
                }
            );
        };
    }
}
