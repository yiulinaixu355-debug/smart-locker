package com.fengjialin.locker.model;

/** 柜体状态：空闲或占用。 */
public enum LockerStatus {

    FREE("空闲"),
    OCCUPIED("占用");

    private final String label;

    LockerStatus(String label) {
        this.label = label;
    }

    /** 中文名称，用于控制台显示。 */
    public String getLabel() {
        return label;
    }
}
