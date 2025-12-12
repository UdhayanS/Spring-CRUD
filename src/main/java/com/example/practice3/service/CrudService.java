package com.example.practice3.service;

import com.example.practice3.Entity.Customer;
import com.example.practice3.repository.CrudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CrudService {

    @Autowired
    CrudRepository repo;

    public List<Customer> getAllCustomers(){
        return repo.findAll();
    }

    public void addNewCustomer(Customer customer){
        repo.save(customer);
    }

    public Customer getById(Long id){
        Optional<Customer> optional = repo.findById(id);
        if(!optional.isPresent()){
            throw new RuntimeException("Not found");
        }
        return optional.get();
    }

    public void deleteUser(Long id){
        repo.deleteById(id);
    }

    public void editUser(Long id, String name, String email, int age){
        Optional<Customer> optional = repo.findById(id);
        if(optional.isPresent()){
            Customer customer = optional.get();
            customer.setName(name);
            customer.setEmail(email);
            customer.setAge(age);
            repo.save(customer);
        }
        else{
            throw new RuntimeException("Error");
        }

    }
}
