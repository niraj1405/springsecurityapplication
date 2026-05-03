package cyb.edu.springsecurity.baseapplication.repository;

import cyb.edu.springsecurity.baseapplication.entity.User; // Aapki User entity
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Ye method Spring Security ko username ke basis par user dhoondne mein madad
    // karega
    Optional<User> findByUsername(String username);
}