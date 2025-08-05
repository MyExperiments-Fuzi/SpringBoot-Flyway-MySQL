package com.flyway.learn;

import com.flyway.learn.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LearnOfFlywayApplication {

  public static void main(String[] args) {
    SpringApplication.run(LearnOfFlywayApplication.class, args);
    System.out.println("\nApp is running...\n");
  }

  @Bean
  public CommandLineRunner commandLineRunner(BookRepository bookRepository) {
    return args -> {
      bookRepository.findAll().forEach(System.out::println);
    };
  }
}
