package com.feelog.Constant;

public enum Emotion {
    행복("행복"),
    기쁨("기쁨"),
    슬픔("슬픔"),
    분노("분노"),
    우울("우울"),
    좌절("좌절"),
    설렘("설렘"),
    위로("위로"),
    공포("공포"),
    외로움("외로움"),
    그리움("그리움"),
    감사("감사");

    private final String label;

    Emotion(String label) {

        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
