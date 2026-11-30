package com.fengjialin.locker.service;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerRoom;
import com.fengjialin.locker.model.LockerSize;
import com.fengjialin.locker.storage.LockerRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/** 存取件的核心业务：存件、取件、查询，以及“输错 3 次锁 10 秒”的规则。 */
public class LockerService {

    private static final int MAX_FAILURES = 3;
    private static final long LOCK_MILLIS = 10_000L;
    private static final int CODE_LENGTH = 6;
    private static final String CODE_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";


    private final LockerRoom room = new LockerRoom();
    private final LockerRepository repository;
    private final Map<String, LockInfo> locks = new HashMap<>();
    private final Random random = new Random();

    public LockerService(LockerRepository repository) {
        this.repository = repository;
    }

    /** 存件：找空闲柜、生成取件码、占用并保存；该规格满了返回 null。 */
    public Locker store(String phone, LockerSize size) {
        if (phone == null || !phone.matches("\\d{11}")) {
            throw new IllegalArgumentException("手机号必须是 11 位数字");
        }

        if (size == null) {
            throw new IllegalArgumentException("柜体规格不能为空");
        }

        if (isLocked(phone)) {
            throw new IllegalStateException("该手机号已锁定，请 "
                    + remainingLockSeconds(phone) + " 秒后再试");
        }

        Locker locker = room.findFreeLocker(size);
        if (locker == null) {
            return null;
        }

        String pickupCode = generatePickupCode();
        locker.occupy(phone,pickupCode,System.currentTimeMillis());
        repository.save(room);
        return locker;
    }

    /** 取件：手机号和取件码都对上才算成功，错了就计一次失败。 */
    public boolean pickup(String phone, String pickupCode) {
        if (isLocked(phone)) {
            return false;
        }
        Locker target = findLocker(phone,pickupCode);
        if (target != null) {
            target.release();
            locks.remove(phone);
            repository.save(room);
            return true;
        }
        recordFailure(phone);
        return false;
    }

    /** 查这个手机号名下没取的件。 */
    public List<Locker> queryByPhone(String phone) {
        return room.findByPhone(phone);
    }

    /** 这个手机号是不是还在锁定中。 */
    public boolean isLocked(String phone) {
        LockInfo info = locks.get(phone);
        return info != null && info.lockedUntil > System.currentTimeMillis();
    }

    /** 锁定还剩几秒，向上取整。 */
    public long remainingLockSeconds(String phone) {
        LockInfo info = locks.get(phone);
        if (info == null) {
            return 0;
        }
        long remaining = info.lockedUntil - System.currentTimeMillis();
        if (remaining <= 0) {
            return 0;
        }
        return (remaining + 999)/1000;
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

    /** 找这个手机号名下、取件码匹配的柜子。 */
    private Locker findLocker(String phone, String pickupCode) {
        if (phone == null || pickupCode == null) {
            return null;
        }

        for (Locker locker : room.getLockers()) {
            if (!locker.isFree()
                    && phone.equals(locker.getPhone())
                    && pickupCode.equalsIgnoreCase(locker.getPickupCode())) {
                return locker;
            }
        }
        return null;
    }

    /** 失败计数加一，满 3 次就锁 10 秒，计数归零。 */
    private void recordFailure(String phone) {
        LockInfo info = locks.computeIfAbsent(phone,key -> new LockInfo());
        info.failures++;

        if (info.failures >= MAX_FAILURES) {
            info.lockedUntil = System.currentTimeMillis() + LOCK_MILLIS;
            info.failures = 0;
        }
    }

    /** 生成 6 位取件码，和现用的重复就重新生成。 */
    private String generatePickupCode() {
        while (true) {
            StringBuilder builder = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                builder.append(CODE_CHARS.charAt(random.nextInt(CODE_CHARS.length())));
            }
            String code = builder.toString();
            if (!room.existsPickupCode(code)) {
                return code;
            }
        }
    }

    /** 某个手机号的失败次数和锁定截止时间。 */
    private static final class LockInfo {
        private int failures;
        private long lockedUntil;
    }
}
