package com.example.practice3.controller;

import com.example.practice3.Entity.Customer;
import com.example.practice3.repository.CrudRepository;
import com.example.practice3.service.CrudService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
@RequestMapping("/crud")
public class CrudController {

    @Autowired
    CrudRepository repo;

    @Autowired
    CrudService service;

    //view
    @GetMapping("/view")
    public String viewCustomers(Model model){
        List<Customer> customers = service.getAllCustomers();
        model.addAttribute("customers", customers);
        return "viewPage";
    }

    //add Page
    @GetMapping("/add")
    public String addCustomer(){
        return "addPage";
    }

    //add logic
    @PostMapping("/addCustomer")
    public String newCustomer(Customer customer){
        service.addNewCustomer(customer);
        return "redirect:/crud/view";
    }

    //view by id page
    @GetMapping("/viewById")
    public String getId(){
        return "viewById";
    }

    //view by id logic
    @GetMapping("/customerById")
    public String viewById(@RequestParam Long id, Model model){
        Customer customer = service.getById(id);
        model.addAttribute("customers", customer);
        return "viewPage";
    }

    //delete page
    @GetMapping("/delete")
    public String deletePage(){
        return "deletePage";
    }

    //delete logic
    @GetMapping("/deleteUser")
    public String deleteUser(@RequestParam Long id){
        service.deleteUser(id);
        return "redirect:/crud/view";
    }

    //update pge
    @GetMapping("/edit")
    public String editPage(){
        return "editPage";
    }

    //update logic
    @GetMapping("/editUser")
    public String editUser(@RequestParam Long id, @RequestParam String name, String email, int age){
        service.editUser(id, name, email, age);
        return "redirect:/crud/customerById?id="+id;
    }

}
