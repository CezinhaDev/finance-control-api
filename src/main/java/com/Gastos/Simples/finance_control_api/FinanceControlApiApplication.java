package com.Gastos.Simples.finance_control_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.Gastos.Simples.finance_control_api")
public class FinanceControlApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinanceControlApiApplication.class, args);
    }
}
