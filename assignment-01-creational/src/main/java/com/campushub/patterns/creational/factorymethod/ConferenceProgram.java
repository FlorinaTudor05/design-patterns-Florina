package com.campushub.patterns.creational.factorymethod;

final class ConferenceProgram implements EventProduct {
    @Override
    public String track() { return "Talks and panels"; }
}