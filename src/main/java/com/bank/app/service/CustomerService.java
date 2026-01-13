package com.bank.app.service;


import com.bank.app.models.Customer;
import com.bank.app.repository.CustomerRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {


    private final CustomerRespository customerRespository;

    public CustomerService(CustomerRespository customerRespository) {
        this.customerRespository = customerRespository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRespository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRespository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRespository.findById(id);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer){
        return customerRespository.findById(id).map(existing -> {
            existing.setFirstName(updatedCustomer.getFirstName());
            existing.setLastName(updatedCustomer.getLastName());
            existing.setEmail(updatedCustomer.getEmail());
            existing.setPhoneNumber(updatedCustomer.getPhoneNumber());
            return customerRespository.save(existing);
        }).orElseThrow(()-> new RuntimeException("Customer not found with id " + id));
    }

    public void deleteCustomer(Long id) {
        if(!customerRespository.existsById(id)){
            throw new RuntimeException("Customer not found with id " + id);

        }
        customerRespository.deleteById(id);
    }
}
