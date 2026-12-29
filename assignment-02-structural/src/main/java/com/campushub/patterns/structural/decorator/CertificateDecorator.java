package com.campushub.patterns.structural.decorator;

import java.math.BigDecimal;

public class CertificateDecorator extends AddOnDecorator {
    public CertificateDecorator(BookingPrice inside) {
        super(inside, "Certificate", new BigDecimal("5.00"));
    }
}