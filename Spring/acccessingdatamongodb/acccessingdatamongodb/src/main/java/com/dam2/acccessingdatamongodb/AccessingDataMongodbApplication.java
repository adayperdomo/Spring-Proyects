package com.dam2.acccessingdatamongodb;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AccessingDataMongodbApplication implements CommandLineRunner {
    @Autowired
    private CustomerRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(AccessingDataMongodbApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception{
        repository.deleteAll();

        repository.save(new Customer("Alice", "Smith"));
        repository.save(new  Customer("Bob", "Smith"));

        // Mostrar todos los clientes
        System.out.print("Customer found with findAll()");
        System.out.print("-------------------------------");
        for (Customer customer : repository.findAll()){
            System.out.print(customer);
        }
        System.out.println();

        System.out.println("Customers found with findByFirstName ('Alice'):");
        System.out.println("----------------------------------");
        System.out.println(repository.findByFirstName("Alice"));

        System.out.println("\n Customers found with findByLastName('Smith'):");
        System.out.println("-----------------------------------");
        for (Customer customer : repository.findByLastName("Smith")){
            System.out.println(customer);
        }
    }
}
