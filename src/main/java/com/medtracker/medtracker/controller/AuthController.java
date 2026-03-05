// package com.medtracker.medtracker.controller;

// import com.medtracker.medtracker.model.User;
// import com.medtracker.medtracker.repository.UserRepository;
// import com.medtracker.medtracker.security.JwtUtil;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.web.bind.annotation.*;

// import java.util.HashMap;
// import java.util.Map;

// @RestController
// @RequestMapping("/api/auth")
// @CrossOrigin("*")
// public class AuthController {

//     @Autowired
//     private UserRepository userRepository;

//     @Autowired
//     private PasswordEncoder passwordEncoder;

//     @Autowired
//     private JwtUtil jwtUtil;


//     // ==========================================
//     // 🔹 REGISTER USER
//     // ==========================================
//     @PostMapping("/register")
//     public Map<String, Object> registerUser(@RequestBody User user) {

//         Map<String, Object> response = new HashMap<>();

//         // ✅ Basic validation
//         if (user.getFullName() == null || user.getFullName().isEmpty() ||
//             user.getEmail() == null || user.getEmail().isEmpty() ||
//             user.getPassword() == null || user.getPassword().isEmpty() ||
//             user.getRole() == null) {

//             response.put("success", false);
//             response.put("message", "All required fields must be filled!");
//             return response;
//         }

//         // ✅ Doctor License Mandatory
//         if (user.getRole().name().equals("DOCTOR") &&
//             (user.getMedicalLicenseNumber() == null ||
//              user.getMedicalLicenseNumber().isEmpty())) {

//             response.put("success", false);
//             response.put("message", "Medical License Number is mandatory for Doctors!");
//             return response;
//         }

//         // ✅ Duplicate Email Check
//         if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//             response.put("success", false);
//             response.put("message", "Email already registered!");
//             return response;
//         }

//         // ✅ Encrypt Password
//         user.setPassword(passwordEncoder.encode(user.getPassword()));

//         userRepository.save(user);

//         response.put("success", true);
//         response.put("message", "User registered successfully!");
//         response.put("role", user.getRole().name());

//         return response;
//     }


//     // ==========================================
//     // 🔹 LOGIN USER (JWT ENABLED)
//     // ==========================================
//     @PostMapping("/login")
//     public Map<String, Object> login(@RequestBody User loginUser) {

//         Map<String, Object> response = new HashMap<>();

//         if (loginUser.getEmail() == null || loginUser.getEmail().isEmpty() ||
//             loginUser.getPassword() == null || loginUser.getPassword().isEmpty()) {

//             response.put("success", false);
//             response.put("message", "Email and password required!");
//             return response;
//         }

//         User user = userRepository.findByEmail(loginUser.getEmail())
//                 .orElse(null);

//         if (user == null) {
//             response.put("success", false);
//             response.put("message", "User not found!");
//             return response;
//         }

//         if (!passwordEncoder.matches(loginUser.getPassword(), user.getPassword())) {
//             response.put("success", false);
//             response.put("message", "Invalid credentials!");
//             return response;
//         }

//         // ✅ Generate JWT Token
//         String token = jwtUtil.generateToken(
//                 user.getEmail(),
//                 user.getRole().name()
//         );

//         response.put("success", true);
// response.put("message", "Login successful");
// response.put("role", user.getRole().name());
// response.put("token", token);
// response.put("userId", user.getId()); // 🔥 IMPORTANT ADD THIS

//         return response;
//     }


//     // ==========================================
//     // 🔥 ADMIN – TOTAL USER COUNT
//     // ==========================================
//     @GetMapping("/admin/user-count")
//     public Map<String, Long> getUserCount() {

//         Map<String, Long> response = new HashMap<>();
//         response.put("count", userRepository.count());

//         return response;
//     }
// }



package com.medtracker.medtracker.controller;

import com.medtracker.medtracker.model.User;
import com.medtracker.medtracker.repository.UserRepository;
import com.medtracker.medtracker.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ================= REGISTER =================
    @PostMapping("/register")
    public Map<String, Object> registerUser(@RequestBody User user) {

        Map<String, Object> response = new HashMap<>();

        if (user.getFullName() == null || user.getFullName().isEmpty() ||
            user.getEmail() == null || user.getEmail().isEmpty() ||
            user.getPassword() == null || user.getPassword().isEmpty() ||
            user.getRole() == null) {

            response.put("success", false);
            response.put("message", "All required fields must be filled!");
            return response;
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            response.put("success", false);
            response.put("message", "Email already registered!");
            return response;
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        response.put("success", true);
        response.put("message", "User registered successfully!");
        return response;
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginUser) {

        Map<String, Object> response = new HashMap<>();

        User user = userRepository.findByEmail(loginUser.getEmail())
                .orElse(null);

        if (user == null ||
            !passwordEncoder.matches(loginUser.getPassword(), user.getPassword())) {

            response.put("success", false);
            response.put("message", "Invalid credentials!");
            return response;
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("role", user.getRole().name());
        response.put("token", token);
        response.put("userId", user.getId());
        response.put("fullName", user.getFullName());   // 🔥 IMPORTANT ADD

        return response;
    }

    // ================= ADMIN USER COUNT =================
    @GetMapping("/admin/user-count")
    public Map<String, Long> getUserCount() {

        Map<String, Long> response = new HashMap<>();
        response.put("count", userRepository.count());
        return response;
    }
}