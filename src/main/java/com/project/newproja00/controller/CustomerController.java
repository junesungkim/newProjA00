package com.project.newproja00.controller;

import com.project.newproja00.entity.Customer;
import com.project.newproja00.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping("/register")
    public String register(Customer customer){
        Customer c = new Customer();
        c.setUsername("junesung");
        c.setPassword("123456");
        c.setCustomerName("김준성");
        c.setAge(40);
        c.setRating("ADMIN");
        c.setOccupation("백수");
        Customer cus = customerService.register(c);
        return "redirect:/";
    }

    @GetMapping("/lists")
    public String lists(Model model){
        List<Customer> customers = customerService.getAllCustomer();
        model.addAttribute("customers", customers);
        return "lists";
    }

    @GetMapping("/detail/{id}")
    public String getDetail(@PathVariable Long id, Model model){
        Optional<Customer> cusOpt = customerService.getCustomer(id);
        Customer customer;
        if(cusOpt.isPresent()){
            customer = cusOpt.get();
        }else{
            throw new IllegalStateException("Customer not found");
        }
        model.addAttribute("customer", customer);
        return "detail";
    }

    //@PostMapping("/update")

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model){
        customerService.customerDelete(id);
        return "redirect:/";
    }

    @GetMapping("/login/{username}/{password}")
    public String login(@PathVariable String username,@PathVariable String password, Model model){
        Customer customer = customerService.login(username, password);
        model.addAttribute("customer", customer);
        return "result";
    }
}
