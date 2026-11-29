package com.fengjialin.locker.storage;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerRoom;

import java.nio.file.Path;

/**
 * 柜体数据持久化。
 * 文件格式：柜号,手机号,取件码,存件时间戳（毫秒），一行一条。
 * 文件损坏或格式错误时提示并启用全新初始状态，程序不能崩溃。
 */
public class LockerRepository {

    private final Path file;

    public LockerRepository(String fileName) {
        this.file = Path.of(fileName);
    }

    /**
     * 启动时读取历史数据，恢复占用状态。
     * 文件不存在或损坏时，保持柜体初始状态。
     */
    public void load(LockerRoom room) {
        // TODO 19.6：
        // 1. 文件不存在直接返回
        // 2. 逐行解析，柜号非法、字段不足、时间戳不是数字都算损坏
        // 3. 损坏时打印提示，并让 room 回到初始状态
        // 4. IO 异常也要捕获，不能往外抛
    }

    /**
     * 每次存件、取件后立即保存。
     */
    public void save(LockerRoom room) {
        // TODO 19.7：
        // 只保存占用状态的柜体，格式 柜号,手机号,取件码,时间戳
        // 用 BufferedWriter + UTF-8，try-with-resources
    }

    public Path getFile() {
        return file;
    }
}
