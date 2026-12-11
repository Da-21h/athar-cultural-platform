package com.athar.config;

import com.athar.entity.User;
import com.athar.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("sara@athar.sa").isEmpty()) {
                User user = new User();
                user.setFullName("Sara Ali");
                user.setEmail("sara@athar.sa");
                user.setPassword(passwordEncoder.encode("123456"));
                user.setRole("USER");
                userRepository.save(user);
            }
            if (userRepository.findByEmail("admin@athar.sa").isEmpty()) {
                User admin = new User();
                admin.setFullName("ATHAR Admin");
                admin.setEmail("admin@athar.sa");
                admin.setPassword(passwordEncoder.encode("123456"));
                admin.setRole("ADMIN");
                userRepository.save(admin);
            }
        };
    }
}