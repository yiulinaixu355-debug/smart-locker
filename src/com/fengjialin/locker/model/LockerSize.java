package com.fengjialin.locker.model;

/** 柜体规格：大、中、小。 */
public enum LockerSize {

    LARGE("大"),
    MEDIUM("中"),
    SMALL("小");

    private final String label;

    LockerSize(String label) {
        this.label = label;
    }

    /** 中文名称，用于控制台显示。 */
    public String getLabel() {
        return label;
    }
}
