package lk.acpt.demo_afsd.service;

import lk.acpt.demo_afsd.dto.CustomerDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CustomerService {
    public CustomerDto saveCustomer(CustomerDto customerDto);

    public CustomerDto deleteCustomer(int id);

    public List<CustomerDto> getAllCustomers();

    public CustomerDto updateCustomer(CustomerDto customerDto);

    public CustomerDto getCustomerById(int id);

    public CustomerDto getCustomerByEmail(String email);
}
