package com.aryan.dmartPathardiPhata;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DmartPathardiPhataApplication {

    public static void main(String[] args) {
        SpringApplication.run(DmartPathardiPhataApplication.class, args);


        Hello h1 = new Hello();
        h1.hello();
    }

}