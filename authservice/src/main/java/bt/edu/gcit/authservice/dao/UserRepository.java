package bt.edu.gcit.authservice.dao;

import bt.edu.gcit.authservice.entity.User; // <--- UPDATE THIS
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}