package com.example.loginformauth.controller;

import com.example.loginformauth.user.AppUser;
import com.example.loginformauth.user.AppUserService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AppUserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req, HttpServletRequest request) {
        Optional<AppUser> user = userService.findByCustomerId(req.getUsername());

        if (user.isPresent() && user.get().getPassword().equals(req.getPassword())) {
            // perform login, set session if needed
            // For example, Spring Security will automatically create session
            return ResponseEntity.ok(new LoginResponse(user.get()));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @GetMapping("/profile/{customerCode}")
    public ResponseEntity<?> getCurrentUser(@PathVariable("customerCode") String customerCode) {
        Optional<AppUser> user = userService.findByCustomerId(customerCode);
        if (user.isPresent()) {
            // Use same DTO as login response for consistency
            return ResponseEntity.ok(new LoginResponse(user.get()));
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }


    // DTO classes as static inner classes

    public static class LoginRequest {
        private String username;
        private String password;

        public LoginRequest() {
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    public static class LoginResponse {
        private String message;
        private String customer_code;
        private String name;
        private String plan_name;
        private String phone;
        private String email;
        private String account_type;

        public LoginResponse(AppUser user) {
            this.message = "Welcome, " + user.getName() + "!";
            this.customer_code = user.getCustomerId();
            this.name = user.getName();
            this.plan_name = user.getPlanName();
            this.phone = user.getPhone();
            this.email = user.getEmail();
            this.account_type = user.getAccountType();
        }

        public String getMessage() {
            return message;
        }

        public String getCustomer_code() {
            return customer_code;
        }

        public String getName() {
            return name;
        }

        public String getPlan_name() {
            return plan_name;
        }

        public String getPhone() {
            return phone;
        }

        public String getEmail() {
            return email;
        }

        public String getAccount_type() {
            return account_type;
        }
    }
}
