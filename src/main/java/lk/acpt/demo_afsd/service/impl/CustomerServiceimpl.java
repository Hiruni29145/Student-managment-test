package lk.acpt.demo_afsd.service.impl;

import lk.acpt.demo_afsd.dto.CustomerDto;
import lk.acpt.demo_afsd.entity.Customer;
import lk.acpt.demo_afsd.repo.CustomerRepo;
import lk.acpt.demo_afsd.service.CustomerService;
import org.springframework.stereotype.Service;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceimpl implements CustomerService {


    private final CustomerRepo repo;
    @Autowired
    public CustomerServiceimpl(CustomerRepo repo) {
        this.repo = repo;
    }

    @Override
    public CustomerDto saveCustomer(CustomerDto customerDto) {
        Customer save = repo.save(new Customer(null, customerDto.getName(), customerDto.getSalary(), customerDto.getEmail()));
        return new CustomerDto(save.getId(),save.getName(),save.getSalary(),save.getEmail());
    }

    @Override
    public CustomerDto deleteCustomer(int id) {
        Optional<Customer> byId = repo.findById(id);
        if(byId.isPresent()){
            repo.deleteById(id);
            Customer customer=byId.get();
            return new CustomerDto(customer.getId(),customer.getName(),customer.getSalary(),
                    customer.getEmail());
        }
        return null;
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        List<Customer> all= repo.findAll();
        ArrayList<CustomerDto> customerDtos = new ArrayList<>();

        for (Customer cm : all){
            customerDtos.add(new CustomerDto(cm.getId(),cm.getName(),cm.getSalary(),cm.getEmail()));
        }
        return customerDtos;
    }

    @Override
    public CustomerDto updateCustomer(CustomerDto customerDto) {
        Optional<Customer> byId = repo.findById(customerDto.getId());

        if(byId.isPresent()){
            Customer cus =byId.get();
            cus.setName(customerDto.getName());
            cus.setSalary(customerDto.getSalary());
            cus.setEmail(customerDto.getEmail());

            Customer update = repo.save(cus);
            return new CustomerDto(update.getId(),update.getName(),update.getSalary(),update.getEmail());
        }
return null;
    }

    @Override
    public CustomerDto getCustomerById(int id) {
        Optional<Customer> byId = repo.findById(id);
        return byId.map(customer -> new CustomerDto(customer.getId(), customer.getName(), customer.getSalary(), customer.getEmail()))
                .orElse(null);
    }

    @Override
    public CustomerDto getCustomerByEmail(String email) {
        Optional<Customer> byEmail = repo.findByEmail(email);
        if (byEmail.isPresent()) {
            Customer customer = byEmail.get();
            return new CustomerDto(customer.getId(), customer.getName(), customer.getSalary(), customer.getEmail());
        }
        return null;
    }


}
