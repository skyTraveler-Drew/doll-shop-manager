package com.dollshop.dollshopmanager;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.dollshop.dollshopmanager.mapper")
public class DollShopManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DollShopManagerApplication.class, args);
    }

}
