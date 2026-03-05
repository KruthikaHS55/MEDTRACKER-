// package com.medtracker.medtracker.repository;

// import com.medtracker.medtracker.model.User;
// import org.springframework.data.jpa.repository.JpaRepository;
// import java.util.Optional;

// public interface UserRepository extends JpaRepository<User, Long> {
//     Optional<User> findByEmail(String email);
// }


package com.medtracker.medtracker.repository;

import com.medtracker.medtracker.model.User;
import com.medtracker.medtracker.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // 🔥 Get all users by role (PATIENT / DOCTOR / etc.)
    List<User> findByRole(Role role);
}