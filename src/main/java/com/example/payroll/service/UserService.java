package com.example.payroll.service;

import com.example.payroll.model.User;
import com.example.payroll.model.Role;
import com.example.payroll.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired 
    private UserRepository userRepository;

    @Autowired 
    private PasswordEncoder encoder;

    /**
     * ✅ Create Admin user
     * - First Admin can be created if DB has no users
     * - After that, Admin creation should be restricted to existing Admins
     */
    public User createAdmin(String username, String email, String rawPassword) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        long userCount = userRepository.count();
        if (userCount > 0) {
            throw new RuntimeException("Admin already exists. Please log in as Admin to create more users.");
        }

        User u = User.builder()
                .username(username)
                .email(email)
                .password(encoder.encode(rawPassword))
                .role(Role.ROLE_ADMIN)
                .enabled(true)
                .build();

        return userRepository.save(u);
    }

    /**
     * ✅ Create Employee user
     * - Can only be created after at least one Admin exists
     */
    public User createEmployee(String username, String email, String rawPassword) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.count() == 0) {
            throw new RuntimeException("No Admin exists. Please create an Admin first.");
        }

        User u = User.builder()
                .username(username)
                .email(email)
                .password(encoder.encode(rawPassword))
                .role(Role.ROLE_EMPLOYEE)
                .enabled(true)
                .build();

        return userRepository.save(u);
    }

    /**
     * Find user by username
     */
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
