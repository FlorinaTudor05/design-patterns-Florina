package com.campushub.patterns.creational.factorymethod;

import com.campushub.domain.EventType;
import com.campushub.exception.CampusException;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class EventCreators {
    private final Map<EventType, EventCreator> creators;

    public EventCreators(List<EventCreator> creators) {
        this.creators = creators.stream().collect(Collectors.toUnmodifiableMap(EventCreator::type, Function.identity()));
    }

    public EventCreator require(EventType type) {
        EventCreator creator = creators.get(type);
        if (creator == null) throw CampusException.incomplete("A1-FM-01");
        return creator;
    }
}
