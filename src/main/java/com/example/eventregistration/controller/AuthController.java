package com.example.eventregistration.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import com.example.eventregistration.repository.*;
import com.example.eventregistration.model.*;
import com.example.eventregistration.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private UserRepository userRepo;
    @Autowired private RoleRepository roleRepo;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    record SignupRequest(String username, String password, String fullName) {}
    record LoginRequest(String username, String password) {}
    record JwtResponse(String token) {}

    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody SignupRequest req) {
        if (userRepo.existsByUsername(req.username())) {
            return ResponseEntity.badRequest().body("Username already taken");
        }
        User u = new User();
        u.setUsername(req.username());
        u.setPassword(passwordEncoder.encode(req.password()));
        u.setFullName(req.fullName());

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseGet(() -> roleRepo.save(new Role("ROLE_USER")));
        u.setRoles(Set.of(userRole));
        userRepo.save(u);
        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        var opt = userRepo.findByUsername(req.username());
        if (opt.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
        User u = opt.get();
        if (!passwordEncoder.matches(req.password(), u.getPassword())) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
        var roles = u.getRoles().stream().map(Role::getName).collect(Collectors.toList());
        String token = jwtUtil.generateToken(u.getUsername(), roles);
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
