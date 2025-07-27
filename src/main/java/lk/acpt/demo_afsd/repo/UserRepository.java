package lk.acpt.demo_afsd.repo;

import lk.acpt.demo_afsd.entity.Student;
import lk.acpt.demo_afsd.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findByName(String name);
}
