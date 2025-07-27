package lk.acpt.demo_afsd.repo;

import lk.acpt.demo_afsd.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Integer> {


}
