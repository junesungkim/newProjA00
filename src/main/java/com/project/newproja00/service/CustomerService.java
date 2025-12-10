package com.project.newproja00.service;

import com.project.newproja00.entity.Customer;
import com.project.newproja00.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;

    //회원 등록
    public Customer register(Customer customer){
        return customerRepository.save(customer);
    }

    //전체회원 조회
    public List<Customer> getAllCustomer(){
        return customerRepository.findAll();
    }

    //회원조회
    public Optional<Customer> getCustomer(Long id){
        return customerRepository.findById(id);
    }

    //회원 수정
    public void updateCustomer(Long id, Customer customer){
        Optional<Customer> cusOpt = customerRepository.findById(id);
        if(cusOpt.isPresent()){
            customerRepository.save(customer);
        }else{
            throw new IllegalArgumentException("Customer not found");
        }
    }

    //회원삭제
    public void customerDelete(Long id){
        customerRepository.deleteById(id);
    }

    //아이디와 패스워드가 일치하는 회원 가져오기
    public Customer login(String username, String password){
        Optional<Customer> cusOpt = customerRepository.findByUsernameAndPassword(username, password);
        Customer customer;
        if(cusOpt.isPresent()){
            customer = cusOpt.get();
        }else{
            throw new IllegalArgumentException("Customer not found");
        }
        return customer;
    }
}
