package lk.acpt.demo_afsd.controller;

import lk.acpt.demo_afsd.dto.CustomerDto;
import lk.acpt.demo_afsd.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.support.Repositories;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RequestMapping("/api/v1/customer")
@RestController
public class CustomerController {
    //CustomerService service = new CustomerServiceImpl();
    // spring boot wala service layer eka mehema neme call karanne
    //spring boot wala service layer eka call karanne mehema
    private CustomerService customerService;//customer service variable ekak me thiyenne

    //customerservice impl assign wenna one.(run mohothe assign we.)
    //object ekak hadanawanm customer service eken aniwarenma IMPL
    // object ekak pass karanna ona ,e object eka super class reference
    // variable ekak hadagannawa this use karala ,sub ekak thama danna ona customer
    // service eke ,eka karanne @autowired walin
    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerDto> saveCustomer(@RequestBody CustomerDto customerDto) {
        CustomerDto result = customerService.saveCustomer(customerDto);//return type-customerDto
//dianamic method dispatch
        //run time polimopisam
        return new ResponseEntity<>(result, HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCustomer(@PathVariable int id) {
        CustomerDto result = customerService.deleteCustomer(id);
        if (result != null) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else {
            HashMap<String, Object> res = new HashMap<>();
            res.put("result", "No customer found!");
            return new ResponseEntity<>(res, HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping
    public ResponseEntity<List<CustomerDto>> getAllCustomer() {
        List<CustomerDto> allCustomers = customerService.getAllCustomers();
        return new ResponseEntity<>(allCustomers, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCustomer(@RequestBody CustomerDto customerDto, @PathVariable Integer id) {
        customerDto.setId((id));
        CustomerDto customerDto1 = customerService.updateCustomer(customerDto);

        if (customerDto1 != null) {
            return new ResponseEntity<>(customerDto1, HttpStatus.OK);
        } else {
            HashMap<String, Object> res = new HashMap<>();
            res.put("result", "No customer with id " + id + " was found");
            return new ResponseEntity<>(res, HttpStatus.OK);
        }
    }

    @GetMapping("/{id}")  //customer kenekge name eka ganna
    public ResponseEntity<CustomerDto> getCustomerById(@PathVariable Integer id) {
        CustomerDto customer = customerService.getCustomerById(id);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @GetMapping("/get_by_email/{email}") //customer kenekge email eka ganna
    public ResponseEntity<CustomerDto> getCustomerByEmail(@PathVariable String email) {
        CustomerDto customer = customerService.getCustomerByEmail(email);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
}




