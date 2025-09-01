package com.example.payroll.controller;

import com.example.payroll.model.User;
import com.example.payroll.model.Role;
import com.example.payroll.model.Employee;
import com.example.payroll.model.Department;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.DepartmentRepository;
import com.example.payroll.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired 
    private UserService userService;
    @Autowired 
    private UserRepository userRepository;
    @Autowired 
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository; // ✅ Added
    @Autowired 
    private PasswordEncoder passwordEncoder;

    /**
     * ✅ Create Admin user
     */
    @PostMapping("/create-admin")
    public User createAdmin(@RequestParam String username,
                            @RequestParam String email,
                            @RequestParam String password) {
        long userCount = userRepository.count();

        if (userCount > 0) {
            throw new RuntimeException("Admin already exists. Please log in as Admin to create more users.");
        }

        return userService.createAdmin(username, email, password);
    }

    /**
     * ✅ Create Employee user with department
     */
    @PostMapping("/create-employee")
    public User createEmployee(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String firstName,
                               @RequestParam String lastName,
                               @RequestParam Long departmentId) { // ✅ Added

        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.count() == 0) {
            throw new RuntimeException("No Admin found. Please create an Admin first.");
        }

        // Fetch department
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        // Create the user
        User u = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(password))
                .role(Role.ROLE_EMPLOYEE)
                .enabled(true)
                .build();

        User savedUser = userRepository.save(u);

        // Create employee linked to user
        if (!employeeRepository.existsByUser(savedUser)) {
            Employee e = Employee.builder()
                    .user(savedUser)
                    .firstName(firstName)
                    .lastName(lastName)
                    .employeeCode("EMP" + savedUser.getId())
                    .department(department) // ✅ Assign department
                    .build();
            employeeRepository.save(e);
        }

        return savedUser;
    }

    /**
     * ✅ Get current logged-in user
     */
    @GetMapping("/me")
    public User me(Principal principal) {
        Optional<User> u = userRepository.findByUsername(principal.getName());
        return u.orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * ✅ Delete a user by ID
     */
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }
}
