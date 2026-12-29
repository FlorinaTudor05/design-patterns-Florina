package com.campushub.patterns.structural.decorator;

import java.math.BigDecimal;

public class CateringDecorator extends AddOnDecorator {
    public CateringDecorator(BookingPrice inside) {
        super(inside, "Catering", new BigDecimal("10.00"));
    }
}