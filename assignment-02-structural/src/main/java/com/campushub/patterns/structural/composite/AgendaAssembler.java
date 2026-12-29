package com.campushub.patterns.structural.composite;

import com.campushub.domain.AgendaEntry;
import com.campushub.exception.CampusException;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class AgendaAssembler {
    public AgendaNode assemble(String title, List<AgendaEntry> entries) {
        List<AgendaEntry> placed = new ArrayList<>();
        List<AgendaNode> topLevel = childrenOf(null, entries, placed);

        if (placed.size() != entries.size()) {
            throw CampusException.invalid("parentId", "Every agenda row must belong to a group in this agenda.");
        }
        return new AgendaGroup(0L, title, "", topLevel);
    }

    private List<AgendaNode> childrenOf(Long parentId, List<AgendaEntry> entries, List<AgendaEntry> placed) {
        List<AgendaNode> result = new ArrayList<>();
        for (AgendaEntry row : entries) {
            if (Objects.equals(row.getParentId(), parentId)) {
                placed.add(row);
                if (row.getMinutes() != null) {
                    result.add(new AgendaActivity(row.getId(), row.getTitle(), row.getDescription(), row.getMinutes()));
                } else {
                    List<AgendaNode> children = childrenOf(row.getId(), entries, placed);
                    result.add(new AgendaGroup(row.getId(), row.getTitle(), row.getDescription(), children));
                }
            }
        }
        return result;
    }
}