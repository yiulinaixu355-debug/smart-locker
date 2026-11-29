package com.fengjialin.locker.model;

/**
 * 柜体规格：小、中、大。
 */
public enum LockerSize {

    LARGE("大"),
    MEDIUM("中"),
    SMALL("小");

    private final String label;

    LockerSize(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
