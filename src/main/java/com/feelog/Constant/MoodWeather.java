package com.feelog.Constant;

public enum MoodWeather {
    맑음("맑음"),
    흐림("흐림"),
    비("비"),
    눈("눈"),
    바람("바람");

    private final String label;

    MoodWeather(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
