package com.dam2.accessingdatajpa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.management.MBeanAttributeInfo;

@SpringBootApplication
public class AccessingdatajpaApplication {

    private static final Logger logger = LoggerFactory.getLogger(AccessingdatajpaApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(AccessingdatajpaApplication.class, args);
	}

    @Bean
    public CommandLineRunner demo(CustomerRepository repository){
        return (args) -> {
            // Grabar ckientes.
            repository.save(new Customer("Jack", "Bauver"));
            repository.save(new Customer("Jack", "Bauer"));
            repository.save(new Customer("Chloe", "O'Brian"));
            repository.save(new Customer("Kim", "Bauer"));
            repository.save(new Customer("David", "Palmer"));
            repository.save(new Customer("Michelle", "Dessler"));

            // Recuperar clientes
            logger.info("Customer found with finadAll():");
            logger.info("---------------------------------");
            repository.findAll().forEach(customer -> {
                logger.info(customer.toString());
            });
            logger.info("");

            // Recuperar clientes por id
            Customer customer = repository.findById(1L);
            logger.info("Customer found with findById");
            logger.info("--------------------------------");
            logger.info(customer.toString());
            logger.info("");

            // Recuperar clientes por apellido
            logger.info("Customer found with findByLastName('Bauer'):");
            logger.info("--------------------------------");
            repository.findByLastName("Bauer").forEach(cliente ->{logger.info(cliente.toString());});
            logger.info("");
        };
    }
}
