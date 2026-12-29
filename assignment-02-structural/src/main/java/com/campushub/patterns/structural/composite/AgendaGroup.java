package com.campushub.patterns.structural.composite;

import java.util.List;

public record AgendaGroup(long id, String title, String description, List<AgendaNode> children)
        implements AgendaNode {

    public AgendaGroup {
        children = List.copyOf(children);
    }

    @Override
    public boolean group() { return true; }

    @Override
    public int durationMinutes() {
        int sum = 0;
        for (AgendaNode child : children) {
            sum += child.durationMinutes();
        }
        return sum;
    }

    @Override
    public int activityCount() {
        int sum = 0;
        for (AgendaNode child : children) {
            sum += child.activityCount();
        }
        return sum;
    }

    @Override
    public String describe() {
        String text = title;
        for (AgendaNode child : children) {
            text += "\n" + child.describe();
        }
        return text;
    }
}