package com.proveedores.ubicacion;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@EnableAutoConfiguration
@ComponentScan(basePackages = "com.proveedores.ubicacion")
public class UbicacionModule {
    
    public UbicacionModule() {
        System.out.println("UbicacionModule cargado - Módulo Modular Monolito");
    }
}