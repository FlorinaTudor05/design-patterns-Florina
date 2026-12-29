package com.campushub.patterns.creational.factorymethod;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import com.campushub.domain.EventType;
import java.util.List;

class EventCreatorsTest {

    @Test
    void conferenceHasTalksAndPanels() {
        assertThat(new ConferenceCreator().previewTrack()).isEqualTo("Talks and panels");
    }

    @Test
    void workshopHasHandsOnLab() {
        assertThat(new WorkshopCreator().previewTrack()).isEqualTo("Hands-on lab");
    }

    @Test
    void hackathonHasTeamChallenge() {
        assertThat(new HackathonCreator().previewTrack()).isEqualTo("Team challenge");
    }

    static class TestEventProduct implements EventProduct {
        public String track() {
            return "Test track";
        }
    }

    static class TestEventCreator extends EventCreator {
        @Override
        public EventProduct createProduct() {
            return new TestEventProduct();
        }

        @Override
        public EventType type() {
            return EventType.WORKSHOP;
        }
    }

    @Test
    void findsANewCreatorFromTheList() {
        EventCreators finder = new EventCreators(List.of(new TestEventCreator()));
        assertThat(finder.require(EventType.WORKSHOP).previewTrack()).isEqualTo("Test track");
    }

}