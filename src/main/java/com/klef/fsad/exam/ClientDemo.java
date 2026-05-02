package com.klef.fsad.exam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.Optional;

@SpringBootApplication
public class ClientDemo {

    public static void main(String[] args) {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Bean
    public CommandLineRunner run(CustomerAccountRepository repository) {
        return args -> {
            // 1. Insert a new record into the database
            System.out.println("Creating new customer account object...");
            CustomerAccount account = new CustomerAccount("John Doe", "Premium Customer", new Date(), "Pending");

            System.out.println("Saving the customer account...");
            CustomerAccount savedAccount = repository.save(account);
            System.out.println("Insert successful! Generated ID: " + savedAccount.getId());

            // 2. Update fields such as Name or Status based on the ID
            System.out.println("\nGetting customer account with id: " + savedAccount.getId());
            Optional<CustomerAccount> optionalAccount = repository.findById(savedAccount.getId());

            if (optionalAccount.isPresent()) {
                CustomerAccount existingAccount = optionalAccount.get();
                System.out.println("Updating account...");
                existingAccount.setName("Updated Customer Name");
                existingAccount.setStatus("Active");

                repository.save(existingAccount);
                System.out.println("Update successful!");
                System.out.println("Updated account details: " + existingAccount);
            } else {
                System.out.println("Account with ID " + savedAccount.getId() + " not found!");
            }
        };
    }
}
