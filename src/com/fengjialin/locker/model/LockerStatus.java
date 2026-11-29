package com.fengjialin.locker.model;

/**
 * 柜体状态：空闲、占用。
 */
public enum LockerStatus {

    FREE("空闲"),
    OCCUPIED("占用");

    private final String label;

    LockerStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
