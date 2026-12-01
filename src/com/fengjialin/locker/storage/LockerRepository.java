package com.fengjialin.locker.storage;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerRoom;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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
        if (!Files.exists(file)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                if (!restoreLine(room,line)) {
                    System.out.println("数据文件第 " + lineNo + " 行格式错误，已重置为空柜状态。");
                    reset(room);
                    return;
                }
            }
        } catch (IOException e) {
            System.out.println("读取数据文件失败：" + e.getMessage());
            reset(room);
        }

    }

    /** 解析一行，成功占用柜子返回 true，格式不对返回 false。 */
    private boolean restoreLine(LockerRoom room,String line) {
        String[] parts = line.split(",",-1);
        if (parts.length != 4) {
            return false;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            long storedAt = Long.parseLong(parts[3].trim());

            Locker locker = room.findById(id);
            if (locker == null) {
                return false;
            }

            locker.occupy(parts[1],parts[2],storedAt);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** 把传进来的柜子全部恢复空闲，用于数据损坏时的回退。 */
    private void reset(LockerRoom room) {
        for (Locker locker : room.getLockers()) {
            locker.release();
        }
    }

    /** 每次存件或取件后调一次，把当前状态写回文件。 */
    public void save(LockerRoom room) {
        try (BufferedWriter writer = Files.newBufferedWriter(file,StandardCharsets.UTF_8)) {
            for (Locker locker : room.getLockers()) {
                if (locker.isFree()) {
                    continue;
                }

                writer.write(locker.getId() + "," + locker.getPhone() + ","
                        + locker.getPickupCode() + "," + locker.getStoredAt());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("保存数据文件失败：" + e.getMessage());
        }
    }

    public Path getFile() {
        return file;
    }
}
