package com.campushub.patterns.structural.composite;

import java.util.List;

public record AgendaActivity(long id, String title, String description, int durationMinutes)
        implements AgendaNode {

    @Override
    public boolean group() { return false; }

    @Override
    public int activityCount() { return 1; }

    @Override
    public List<AgendaNode> children() { return List.of(); }

    @Override
    public String describe() { return title + " (" + durationMinutes + " min)"; }
}