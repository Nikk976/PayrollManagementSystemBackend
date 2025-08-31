package com.example.payroll.controller;

import com.example.payroll.model.User;
import com.example.payroll.model.Role;
import com.example.payroll.model.Employee;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired private UserService userService;
    @Autowired private UserRepository userRepository;
    @Autowired private EmployeeRepository employeeRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    /**
     * ✅ Create Admin user
     * - If no users exist → allow public access (SecurityConfig handles this)
     * - Otherwise → only existing Admin can create new Admins
     */
    @PostMapping("/create-admin")
    public User createAdmin(@RequestParam String username,
                            @RequestParam String email,
                            @RequestParam String password) {
        long userCount = userRepository.count();

        if (userCount > 0) {
            // Require existing admin after first user
            throw new RuntimeException("Admin already exists. Please log in as Admin to create more users.");
        }

        return userService.createAdmin(username, email, password);
    }

    /**
     * ✅ Create Employee user
     * - Can only be created after an Admin exists
     */
    @PostMapping("/create-employee")
    public User createEmployee(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        // Only allow if at least one Admin already exists
        if (userRepository.count() == 0) {
            throw new RuntimeException("No Admin found. Please create an Admin first.");
        }

        User u = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(Role.ROLE_EMPLOYEE)
                .enabled(true)
                .build();

        User saved = userRepository.save(u);

        // create empty employee record with employee code
        Employee e = Employee.builder()
                .user(saved)
                .firstName("")
                .lastName("")
                .employeeCode("EMP" + saved.getId())
                .build();

        employeeRepository.save(e);

        return saved;
    }

    /**
     * ✅ Get current logged-in user
     */
    @GetMapping("/me")
    public User me(Principal principal) {
        Optional<User> u = userRepository.findByUsername(principal.getName());
        return u.orElseThrow(() -> new RuntimeException("User not found"));
    }

     @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }
}
