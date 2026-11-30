package com.fengjialin.locker.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 快递柜整体：固定 100 个柜体，编号 1~100。
 * 规格分配：1~30 大柜，31~70 中柜，71~100 小柜。
 */
public class LockerRoom {

    private static final int TOTAL = 100;
    private static final int LARGE_END = 30;
    private static final int MEDIUM_END = 70;

    private final List<Locker> lockers = new ArrayList<>();

    public LockerRoom() {
        initLockers();
    }

    private void initLockers() {
        // 1~30 用 LockerSize.LARGE，31~70 用 MEDIUM，71~100 用 SMALL
        lockers.clear();
        for ( int id = 1; id <= TOTAL; id++ ) {
            LockerSize size;
            if ( id <= LARGE_END ) {
                size = LockerSize.LARGE;
            } else if ( id <= MEDIUM_END ) {
                size = LockerSize.MEDIUM;
            } else {
                size = LockerSize.SMALL;
            }
            lockers.add(new Locker(id,size));
        }
    }

    /**
     * 按柜号顺序找该规格的第一个空闲柜体，找不到返回 null。
     */
    public Locker findFreeLocker(LockerSize size) {
        for (Locker locker : lockers) {
            if ( locker.getSize() == size && locker.isFree() ) {
                return locker;
            }
        }
        return null;
    }

    public Locker findById(int id) {
        if ( id < 1 || id > TOTAL ) {
            return null;
        }

        return lockers.get(id - 1);
    }

    /**
     * 查询某个手机号下所有未取件记录。
     */
    public List<Locker> findByPhone(String phone) {
        List<Locker> result = new ArrayList<>();
        if ( phone == null ) {
            return result;
        }
        phone = phone.trim();
        for ( Locker locker : lockers ) {
            if ( !locker.isFree() && phone.equals(locker.getPhone())) {
                result.add(locker);
            }
        }
        return result;
    }

    /**
     * 判断取件码是否已经被占用（用于保证唯一）。
     */
    public boolean existsPickupCode(String pickupCode) {
        if ( pickupCode == null ) {
            return false;
        }

        for ( Locker locker : lockers ) {
            if ( !locker.isFree() && pickupCode.equalsIgnoreCase(locker.getPickupCode())) {
                return true;
            }
        }
        return false;
    }

    public List<Locker> getLockers() {
        return lockers;
    }

    public int total() {
        return TOTAL;
    }
}
