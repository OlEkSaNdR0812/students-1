package com.sane4ka.students.controller;

import com.sane4ka.students.model.Role;
import com.sane4ka.students.model.User;
import com.sane4ka.students.repository.RoleRepository;
import com.sane4ka.students.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/add-customer")
    public String addCustomerForm() { return "add-customer"; }

    @PostMapping("/add-customer")
    public String addCustomer(@RequestParam String username, @RequestParam String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        Role role = roleRepository.findByName("ROLE_CUSTOMER").orElseThrow();
        user.setRoles(Set.of(role));
        userRepository.save(user);
        return "redirect:/students";
    }
}