package org.example.courseregistraion.domain;

public enum DayOfWeekEnum {
    MON("월"),
    TUE("화"),
    WED("수"),
    THU("목"),
    FRI("금");

    private final String korean;

    DayOfWeekEnum(String korean) {
        this.korean = korean;
    }

    public String getKorean() {
        return korean;
    }
}
