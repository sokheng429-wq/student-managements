package com.example.studentmanagement.config;
import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;

import com.example.studentmanagement.model.Users;
import com.example.studentmanagement.repository.UsersRepository;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@Transactional
public class DataintiaLizer {

    @Bean
    CommandLineRunner loadSampleData(UsersRepository usersRepository,
                                     PasswordEncoder passwordEncoder) {

        return args -> {
            if (!usersRepository.existsByUsername("Admin")) {
                Users users = new Users();
                users.setUsername("Admin");
                users.setPassword(passwordEncoder.encode("admin@123"));
                users.setActive(true);
                usersRepository.save(users);
            }
        };
    }
}
