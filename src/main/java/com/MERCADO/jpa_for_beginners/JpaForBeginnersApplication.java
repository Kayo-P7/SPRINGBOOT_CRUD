package com.MERCADO.jpa_for_beginners;

import com.MERCADO.jpa_for_beginners.domain.Product;
import com.MERCADO.jpa_for_beginners.repository.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class JpaForBeginnersApplication implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(JpaForBeginnersApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Product product = new Product();
        System.out.print("Enter Product Name: ");
        product.setName(sc.nextLine());
        System.out.print("Enter Value Product: ");
        product.setPrice(sc.nextDouble());
        productService.save(product);

        Product productRead = productService.findById(product.getId());
        System.out.println("Name: " + productRead.getName() + "\nValue: " + productRead.getPrice());
        char option;

        do {
            System.out.println("do you want to update? (s/n)");
            option = sc.next().toLowerCase().charAt(0);
            if (option != 's' && option != 'n') {
                System.out.println("Error: Option invalid!");
            } else if (option == 's') {
                System.out.print("Enter Product Name: ");
                product.setName(sc.nextLine());
                sc.nextLine();
                System.out.print("Enter Value Product: ");
                product.setPrice(sc.nextDouble());

                Product update = productService.update(product);
                System.out.println("Update!");
                System.out.println("Name: " + update.getName());
                System.out.println("Value: " + update.getPrice());
            }

        } while (option != 's' && option != 'n');

        do {
            System.out.println("do you want to Deleted? (s/n)");
            option = sc.next().toLowerCase().charAt(0);
            if (option != 's' && option != 'n') {
                System.out.println("Error: Option invalid!");
            } else if (option == 's') {
                System.out.print("Enter Product Id: ");
                Long id = sc.nextLong();
                productService.deleteById(id);
                System.out.println("Product Deleted!");

            }

        } while (option != 's' && option != 'n');

    }
}
