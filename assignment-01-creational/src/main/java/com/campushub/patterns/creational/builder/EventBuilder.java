package com.campushub.patterns.creational.builder;

import com.campushub.domain.EventConfig;
import com.campushub.domain.EventFormat;
import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
        tags = value == null ? null : new ArrayList<>(value);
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

        String finalTitle = title.strip();
        String finalOrganizer = organizer.strip();
        if (finalTitle.length() > 120) {
            throw CampusException.invalid("title", "Title cannot be longer than 120 characters.");
        }
        if (finalOrganizer.length() > 100) {
            throw CampusException.invalid("organizer", "Organizer cannot be longer than 100 characters.");
        }

        BigDecimal finalPrice = basePrice == null ? new BigDecimal("0.00") : basePrice;
        String finalDescription = description == null ? "" : description.strip();
        List<String> finalTags = tags == null ? List.of() : tags;

        String defaultLocation = format == EventFormat.ONLINE ? "Virtual campus" : "Main campus";
        String finalLocation = location == null || location.isBlank() ? defaultLocation : location.strip();

        if (finalLocation.length() > 150) {
            throw CampusException.invalid("location", "Location cannot be longer than 150 characters.");
        }
        if (finalDescription.length() > 1000) {
            throw CampusException.invalid("description", "Description cannot be longer than 1000 characters.");
        }

        if (finalPrice.signum() < 0) {
            throw CampusException.invalid("basePrice", "Price cannot be negative.");
        }
        if (finalPrice.compareTo(new BigDecimal("99999999.99")) > 0) {
            throw CampusException.invalid("basePrice", "Price cannot be higher than 99,999,999.99.");
        }
        if (finalPrice.scale() > 2) {
            throw CampusException.invalid("basePrice", "Price cannot have more than 2 decimals.");
        }

        List<String> cleanTags = new ArrayList<>();
        for (String tag : finalTags) {
            if (tag == null || tag.isBlank()) {
                throw CampusException.invalid("tags", "Tags cannot be empty.");
            }
            String clean = tag.strip();
            if (clean.length() > 32) {
                throw CampusException.invalid("tags", "A tag cannot be longer than 32 characters.");
            }
            if (!cleanTags.contains(clean)) {
                cleanTags.add(clean);
            }
        }
        if (cleanTags.size() > 8) {
            throw CampusException.invalid("tags", "An event cannot have more than 8 tags.");
        }

        return new EventConfig(type, format, finalTitle, finalOrganizer, startsAt,
                capacity, finalPrice, finalLocation, finalDescription, cleanTags);
    }
}