package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Set;

@Component
public class OptionalServices {
    public BookingPrice price(BigDecimal base, Set<AddOn> selected) {
        BookingPrice price = new BaseBookingPrice(base);
        if (selected.contains(AddOn.CERTIFICATE)) {
            price = new CertificateDecorator(price);
        }
        if (selected.contains(AddOn.CATERING)) {
            price = new CateringDecorator(price);
        }
        if (selected.contains(AddOn.MATERIALS)) {
            price = new MaterialsDecorator(price);
        }
        return price;
    }
}