package com.springlearn.course;

import jakarta.websocket.server.PathParam;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;


@SpringBootApplication
@RestController
@RequestMapping("api/v1/customers")
public class CourseApplication {
    private final CustomerRepository customerRepository;

    public CourseApplication(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(CourseApplication.class, args);
    }

//    @GetMapping("/greet")
//    public GreetResponse greet() {
//        GreetResponse response = new GreetResponse("Hello",
//                List.of("Java", "GoLang", "C#"),
//                new Person("John Developer", 28, 300.46)
//        );
//        return response;
//    }
//
//    record Person(String name, Integer age, Double savings) {}
//
//    record GreetResponse(String greet,
//                         List<String> favProgrammingLanguages,
//                         Person person) {}

    @GetMapping
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    record NewCustomerRequest(String name,
                              String email,
                              Integer age
    ) {}

    @PostMapping
    public void addCustomer(@RequestBody NewCustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.name);
        customer.setEmail(request.email);
        customer.setAge(request.age);

        customerRepository.save(customer);
    }

    @DeleteMapping("{customerId}")
    public void deleteCustomer(@PathVariable("customerId") Integer id) {
        customerRepository.deleteById(id);
    }
}
