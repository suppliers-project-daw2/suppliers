package com.proveedores;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ApplicationModulesTest {

    @Test
    void verifyModuleBoundaries() {
        ApplicationModules.of("com.proveedores").verify();
    }
}