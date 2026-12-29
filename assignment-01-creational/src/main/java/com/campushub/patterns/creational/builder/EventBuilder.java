package com.campushub.patterns.creational.builder;

import com.campushub.domain.EventConfig;
import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public final class EventBuilder {
    private final EventType type;
    private final EventFormat format;
    private final String title;
    private final String organizer;
    private final LocalDateTime startsAt;
    private final int capacity;
    private BigDecimal basePrice;
    private String location;
    private String description;
    private List<String> tags;

    public EventBuilder(EventType type, EventFormat format, String title, String organizer,
                        LocalDateTime startsAt, int capacity) {
        this.type = type;
        this.format = format;
        this.title = title;
        this.organizer = organizer;
        this.startsAt = startsAt;
        this.capacity = capacity;
    }

    public EventBuilder price(BigDecimal value) { basePrice = value; return this; }
    public EventBuilder location(String value) { location = value; return this; }
    public EventBuilder description(String value) { description = value; return this; }
    public EventBuilder tags(List<String> value) {
        // Snapshot the incoming collection as part of A1-BU-01.
        tags = value;
        return this;
    }

   public EventConfig build() {
    if (type == null) {
        throw CampusException.invalid("type", "Type is required.");
    }
    if (format == null) {
        throw CampusException.invalid("format", "Format is required.");
    }
    if (title == null || title.isBlank()) {
        throw CampusException.invalid("title", "Title is required.");
    }
    if (organizer == null || organizer.isBlank()) {
        throw CampusException.invalid("organizer", "Organizer is required.");
    }
    if (startsAt == null) {
        throw CampusException.invalid("startsAt", "Start date is required.");
    }
    if (capacity < 1 || capacity > 10_000) {
        throw CampusException.invalid("capacity", "Capacity must be between 1 and 10,000.");
    }

    BigDecimal finalPrice = basePrice == null ? new BigDecimal("0.00") : basePrice;
    String finalDescription = description == null ? "" : description;
    List<String> finalTags = tags == null ? List.of() : tags;

    String defaultLocation = format == EventFormat.ONLINE ? "Virtual campus" : "Main campus";
    String finalLocation = location == null || location.isBlank() ? defaultLocation : location;

    return new EventConfig(type, format, title, organizer, startsAt,
            capacity, finalPrice, finalLocation, finalDescription, finalTags);
}
}
