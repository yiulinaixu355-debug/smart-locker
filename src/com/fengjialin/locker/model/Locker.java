package com.fengjialin.locker.model;

/**
 * 一个柜体。
 * 空闲时 phone、pickupCode、storedAt 都为空（0 或 null）。
 */
public class Locker {

    private final int id;
    private final LockerSize size;
    private LockerStatus status;
    private String phone;
    private String pickupCode;
    private long storedAt;

    public Locker(int id, LockerSize size) {
        this.id = id;
        this.size = size;
        this.status = LockerStatus.FREE;
    }

    public boolean isFree() {
        return status == LockerStatus.FREE;
    }

    /**
     * 存件：占用柜体并记录手机号、取件码、存件时间。
     */
    public void occupy(String phone, String pickupCode, long storedAt) {
        this.status = LockerStatus.OCCUPIED;
        this.phone = phone;
        this.pickupCode = pickupCode;
        this.storedAt = storedAt;
    }

    /**
     * 取件：清空关联信息，恢复空闲。
     */
    public void release() {
        this.status = LockerStatus.FREE;
        this.phone = null;
        this.pickupCode = null;
        this.storedAt = 0L;
    }

    public int getId() {
        return id;
    }

    public LockerSize getSize() {
        return size;
    }

    public LockerStatus getStatus() {
        return status;
    }

    public String getPhone() {
        return phone;
    }

    public String getPickupCode() {
        return pickupCode;
    }

    public long getStoredAt() {
        return storedAt;
    }

    public void setStatus(LockerStatus status) {
        this.status = status;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPickupCode(String pickupCode) {
        this.pickupCode = pickupCode;
    }

    public void setStoredAt(long storedAt) {
        this.storedAt = storedAt;
    }
}
