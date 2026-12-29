package com.campushub.patterns.structural.decorator;

import com.campushub.domain.AddOn;
import com.campushub.dto.BookingContracts.PriceLine;
import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class OptionalServicesTest {
    private final OptionalServices services = new OptionalServices();
    private final BigDecimal base = new BigDecimal("40.00");

    @Test
    void noExtrasCostsOnlyTheSeat() {
        var price = services.price(base, Set.of());

        assertThat(price.total()).isEqualByComparingTo("40.00");
        assertThat(price.addons()).isEmpty();
    }

    @Test
    void certificateAndMaterialsAreAddedToTheSeat() {
        var price = services.price(base, Set.of(AddOn.CERTIFICATE, AddOn.MATERIALS));

        assertThat(price.total()).isEqualByComparingTo("48.00");
    }

    @Test
    void allExtrasAreListedInFixedOrder() {
        var clickedInReverse = new LinkedHashSet<>(
                List.of(AddOn.MATERIALS, AddOn.CATERING, AddOn.CERTIFICATE));

        var price = services.price(base, clickedInReverse);

        assertThat(price.total()).isEqualByComparingTo("58.00");
        assertThat(price.addons()).containsExactly(
                new PriceLine("Certificate", new BigDecimal("5.00")),
                new PriceLine("Catering", new BigDecimal("10.00")),
                new PriceLine("Printed materials", new BigDecimal("3.00")));
    }
}