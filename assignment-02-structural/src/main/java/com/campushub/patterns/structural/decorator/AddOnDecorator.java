package com.campushub.patterns.structural.decorator;

import com.campushub.dto.BookingContracts.PriceLine;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

abstract class AddOnDecorator implements BookingPrice {
    private final BookingPrice inside;
    private final String name;
    private final BigDecimal amount;

    AddOnDecorator(BookingPrice inside, String name, BigDecimal amount) {
        this.inside = inside;
        this.name = name;
        this.amount = amount;
    }

    @Override
    public BigDecimal total() { return inside.total().add(amount); }

    @Override
    public List<PriceLine> addons() {
        var all = new ArrayList<>(inside.addons());
        all.add(new PriceLine(name, amount));
        return all;
    }
}