// package com.medtracker.medtracker.controller;

// import com.medtracker.medtracker.model.User;
// import com.medtracker.medtracker.repository.UserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/users")
// public class UserController {

//     @Autowired
//     private UserRepository userRepository;

//     // ✅ Get all users
//     @GetMapping
//     public List<User> getAllUsers() {
//         return userRepository.findAll();
//     }

//     // ✅ Get user by ID
//     @GetMapping("/{id}")
//     public User getUserById(@PathVariable Long id) {
//         return userRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("User not found"));
//     }

//     // ✅ Delete user by ID
//     @DeleteMapping("/{id}")
//     public String deleteUser(@PathVariable Long id) {
//         userRepository.deleteById(id);
//         return "User deleted successfully";
//     }
// }





package com.medtracker.medtracker.controller;

import com.medtracker.medtracker.model.Role;
import com.medtracker.medtracker.model.User;
import com.medtracker.medtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 🔥 Get all patients only
    @GetMapping("/patients")
    public List<User> getAllPatients() {
        return userRepository.findByRole(Role.PATIENT);
    }

    // ✅ Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ Delete user by ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully";
    }
}
