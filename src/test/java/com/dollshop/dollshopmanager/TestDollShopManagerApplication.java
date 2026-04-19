package com.dollshop.dollshopmanager;

import org.springframework.boot.SpringApplication;

public class TestDollShopManagerApplication {

    public static void main(String[] args) {
        SpringApplication.from(DollShopManagerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
