package com.TicketingSystem.config;

import org.springframework.boot.CommandLineRunner;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.TicketingSystem.entity.Role;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.repository.UserRepository;

@Configuration
public class DataLoader {
	@Bean
    CommandLineRunner init(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin1");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(encoder.encode("admin1234"));
                admin.setRole(Role.ROLE_ADMIN);
                admin.setFullName("Administrator");
                userRepo.save(admin);
                System.out.println("Admin created: admin / admin1234");
            }
        };
    }

}
