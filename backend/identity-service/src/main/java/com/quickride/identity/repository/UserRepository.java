// TODO: Copy User Repository Code Here
package com.quickride.identity.repository;

import com.quickride.identity.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    
    // Custom query method. Spring Data JPA automatically writes the SQL for this!
    Optional<User> findByEmail(String email);
}