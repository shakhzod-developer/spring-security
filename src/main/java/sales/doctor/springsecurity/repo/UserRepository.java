package sales.doctor.springsecurity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import sales.doctor.springsecurity.entity.User;

import java.lang.ScopedValue;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findById(String id);

    Optional<User> findByEmail(String username);
}
