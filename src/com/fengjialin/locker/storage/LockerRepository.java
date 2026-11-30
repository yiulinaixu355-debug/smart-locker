package com.fengjialin.locker.storage;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerRoom;

import java.nio.file.Path;

/**
 * 柜体数据持久化。
 * 文件里一行一条：柜号,手机号,取件码,存件时间戳。
 * 文件坏了就提示一下，用全新的柜子继续跑，不能崩。
 */
public class LockerRepository {

    private final Path file;

    public LockerRepository(String fileName) {
        this.file = Path.of(fileName);
    }

    /** 启动时读文件，把占用状态恢复回来；文件不存在或坏了就保持初始状态。 */
    public void load(LockerRoom room) {
        // TODO 19.6：
        // 1. 文件不存在直接返回
        // 2. 逐行解析，柜号非法、字段不足、时间戳不是数字都算损坏
        // 3. 损坏时打印提示，并让 room 回到初始状态
        // 4. IO 异常也要捕获，不能往外抛
    }

    /** 每次存件或取件后调一次，把当前状态写回文件。 */
    public void save(LockerRoom room) {
        // TODO 19.7：
        // 只保存占用状态的柜体，格式 柜号,手机号,取件码,时间戳
        // 用 BufferedWriter + UTF-8，try-with-resources
    }

    public Path getFile() {
        return file;
    }
}
