package com.campushub.patterns.structural.composite;

import com.campushub.domain.AgendaEntry;
import com.campushub.exception.CampusException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AgendaAssemblerTest {
    private final AgendaAssembler assembler = new AgendaAssembler();

    @Test
    void nestedGroupsAddUpAllActivities() {
        List<AgendaEntry> rows = List.of(
                row(1L, null, null),
                row(2L, 1L, 45),
                row(3L, 1L, null),
                row(4L, 3L, 35),
                row(5L, 3L, 25),
                row(6L, null, 30));

        AgendaNode agenda = assembler.assemble("Agenda", rows);

        assertThat(agenda.durationMinutes()).isEqualTo(135);
        assertThat(agenda.activityCount()).isEqualTo(4);
    }

    @Test
    void emptyGroupHasNoMinutesAndNoActivities() {
        List<AgendaEntry> rows = List.of(row(1L, null, null));

        AgendaNode agenda = assembler.assemble("Agenda", rows);

        assertThat(agenda.durationMinutes()).isEqualTo(0);
        assertThat(agenda.activityCount()).isEqualTo(0);
    }

    @Test
    void rowWithMissingParentIsRefused() {
        List<AgendaEntry> rows = List.of(row(1L, 99L, 20));

        assertThatThrownBy(() -> assembler.assemble("Agenda", rows))
                .isInstanceOf(CampusException.class);
    }

    @Test
    void rowBelowAnActivityIsRefused() {
        List<AgendaEntry> rows = List.of(
                row(1L, null, 20),
                row(2L, 1L, 10));

        assertThatThrownBy(() -> assembler.assemble("Agenda", rows))
                .isInstanceOf(CampusException.class);
    }

    private AgendaEntry row(Long id, Long parentId, Integer minutes) {
        AgendaEntry entry = new AgendaEntry(2L, parentId, "Title", "", minutes);
        ReflectionTestUtils.setField(entry, "id", id);
        return entry;
    }
}