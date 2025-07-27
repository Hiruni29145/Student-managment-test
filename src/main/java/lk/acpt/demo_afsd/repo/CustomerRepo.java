package lk.acpt.demo_afsd.repo;

import lk.acpt.demo_afsd.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//jpaRepository-data update,dataDelete,save karana hama dema megi atha
public interface CustomerRepo extends JpaRepository<Customer,Integer> {
    Optional<Customer> findByEmail(String email);


}
