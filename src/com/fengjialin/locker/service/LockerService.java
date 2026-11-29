package com.fengjialin.locker.service;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerRoom;
import com.fengjialin.locker.model.LockerSize;
import com.fengjialin.locker.storage.LockerRepository;

import java.util.List;
import java.util.Map;

/**
 * 存取件的核心业务：
 * 存件、取件、个人查询，以及“同一手机号输错 3 次锁定 10 秒”的规则。
 */
public class LockerService {

    private static final int MAX_FAILURES = 3;
    private static final long LOCK_MILLIS = 10_000L;

    private final LockerRoom room = new LockerRoom();
    private final LockerRepository repository;

    /** key 是手机号，记录输错次数和锁定截止时间。 */
    private final Map<String, LockInfo> locks;

    public LockerService(LockerRepository repository) {
        this.repository = repository;
        this.locks = new java.util.HashMap<>();
    }

    /**
     * 存件：校验手机号、选择规格、分配柜体、生成取件码。
     * 对应规格已满时返回 null。
     */
    public Locker store(String phone, LockerSize size) {
        // TODO 19.8：
        // 1. 手机号必须是 11 位纯数字
        // 2. 找该规格第一个空闲柜体，找不到返回 null
        // 3. 生成 6 位数字 + 大写字母的取件码，且不能与现有记录重复
        // 4. 占用柜体，保存文件
        return null;
    }

    /**
     * 取件：先校验该手机号是否被锁定，再按取件码忽略大小写匹配。
     */
    public boolean pickup(String phone, String pickupCode) {
        // TODO 19.9：
        // 1. 锁定期间直接拒绝，提示剩余秒数
        // 2. 找到该手机号名下、取件码匹配（忽略大小写）的记录
        // 3. 成功：释放柜体、清除失败计数、保存文件
        // 4. 失败：失败次数 +1，达到 3 次锁定 10 秒
        return false;
    }

    public List<Locker> queryByPhone(String phone) {
        // TODO 19.10：返回该手机号所有未取件记录
        return List.of();
    }

    public boolean isLocked(String phone) {
        // TODO 19.11：当前时间是否早于锁定截止时间
        return false;
    }

    public long remainingLockSeconds(String phone) {
        // TODO 19.12：返回剩余秒数，向上取整
        return 0;
    }

    public LockerRoom getRoom() {
        return room;
    }

    public void load() {
        repository.load(room);
    }

    public void save() {
        repository.save(room);
    }

    /** 某个手机号的失败计数与锁定时间。 */
    private static final class LockInfo {
        private int failures;
        private long lockedUntil;
    }
}
