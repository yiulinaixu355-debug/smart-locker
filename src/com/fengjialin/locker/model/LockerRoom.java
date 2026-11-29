package com.fengjialin.locker.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 快递柜整体：固定 100 个柜体，编号 1~100。
 * 规格分配：1~30 大柜，31~70 中柜，71~100 小柜。
 */
public class LockerRoom {

    private static final int TOTAL = 100;

    private final List<Locker> lockers = new ArrayList<>();

    public LockerRoom() {
        initLockers();
    }

    private void initLockers() {
        // TODO 19.1：清空后重新生成 100 个柜体
        // 1~30 用 LockerSize.LARGE，31~70 用 MEDIUM，71~100 用 SMALL
    }

    /**
     * 按柜号顺序找该规格的第一个空闲柜体，找不到返回 null。
     */
    public Locker findFreeLocker(LockerSize size) {
        // TODO 19.2
        return null;
    }

    public Locker findById(int id) {
        // TODO 19.3：按编号查找，非法编号返回 null
        return null;
    }

    /**
     * 查询某个手机号下所有未取件记录。
     */
    public List<Locker> findByPhone(String phone) {
        // TODO 19.4
        return new ArrayList<>();
    }

    /**
     * 判断取件码是否已经被占用（用于保证唯一）。
     */
    public boolean existsPickupCode(String pickupCode) {
        // TODO 19.5
        return false;
    }

    public List<Locker> getLockers() {
        return lockers;
    }

    public int total() {
        return TOTAL;
    }
}
