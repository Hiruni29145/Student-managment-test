package lk.acpt.demo_afsd.repo;

import lk.acpt.demo_afsd.entity.Customer;
import lk.acpt.demo_afsd.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepo extends JpaRepository<Subject,Integer> {

}
