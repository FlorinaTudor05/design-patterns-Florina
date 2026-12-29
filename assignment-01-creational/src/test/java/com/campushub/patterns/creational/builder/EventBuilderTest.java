package com.campushub.patterns.creational.builder;

import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EventBuilderTest {
    private final LocalDateTime start = LocalDateTime.of(2032, 5, 4, 10, 0);

    @Test
    void missingOptionalValuesGetDefaults() {
        var config = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE,
                "Java basics", "Students", start, 20).build();

        assertThat(config.basePrice()).isEqualByComparingTo("0.00");
        assertThat(config.location()).isEqualTo("Virtual campus");
        assertThat(config.tags()).isEmpty();
    }

    @Test
    void zeroCapacityIsRejected() {
        var builder = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE,
                "Java basics", "Students", start, 0);

        assertThatThrownBy(() -> builder.build())
                .isInstanceOf(CampusException.class);
    }

    @Test
    void changingCallersListDoesNotChangeEventTags() {
        var myTags = new ArrayList<>(List.of("Java"));
        var builder = new EventBuilder(EventType.WORKSHOP, EventFormat.ONLINE,
                "Java basics", "Students", start, 20).tags(myTags);

        myTags.add("Extra");
        var config = builder.build();

        assertThat(config.tags()).containsExactly("Java");
    }
}