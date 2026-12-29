package com.campushub.patterns.creational.prototype;

import com.campushub.domain.*;
import com.campushub.patterns.creational.abstractfactory.OnlineResourceFactory;
import com.campushub.repository.EventRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class EventCopyTest {

    @Autowired EventRepository events;

    @Test
    void addingTagToCopyLeavesOriginalUnchanged() {
        var config = new EventConfig(EventType.WORKSHOP, EventFormat.ONLINE, "Original", "Students",
                LocalDateTime.of(2032, 5, 4, 10, 0), 20, BigDecimal.TEN,
                "Virtual campus", "", List.of("Java"));
        var original = new Event(config, "Hands-on lab", new OnlineResourceFactory().createFamily());

        var copy = original.copyEdition("Copy");
        copy.addTag("Extra");

        assertThat(original.getTags()).containsExactly("Java");
        assertThat(copy.getTags()).containsExactly("Java", "Extra");
    }

    @Test
    void savingCopyCreatesNewRowWithItsOwnId() {
        var original = events.findAllByOrderByIdAsc().getFirst();
        var countBefore = events.count();

        var saved = events.save(original.copyEdition("Copy"));

        assertThat(events.count()).isEqualTo(countBefore + 1);
        assertThat(saved.getId()).isNotEqualTo(original.getId());
    }
}