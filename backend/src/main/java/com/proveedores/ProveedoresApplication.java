package com.proveedores;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@SpringBootApplication
@ComponentScan(basePackages = "com.proveedores",
        excludeFilters = @ComponentScan.Filter(type = FilterType.REGEX,
                pattern = "com\\.proveedores\\.provincia\\..*"))
public class ProveedoresApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProveedoresApplication.class, args);
    }
}
