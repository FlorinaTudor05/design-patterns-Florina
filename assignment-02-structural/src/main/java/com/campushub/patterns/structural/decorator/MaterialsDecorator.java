package com.campushub.patterns.structural.decorator;

import java.math.BigDecimal;

public class MaterialsDecorator extends AddOnDecorator {
    public MaterialsDecorator(BookingPrice inside) {
        super(inside, "Printed materials", new BigDecimal("3.00"));
    }
}