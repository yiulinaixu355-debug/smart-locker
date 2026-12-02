package com.fengjialin.locker.view;

import com.fengjialin.locker.model.Locker;

import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.time.format.DateTimeFormatter;

/** 控制台展示层：菜单、表格、提示，只负责输出，不判断业务。 */
public class ConsoleView {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public void showWelcome() {
        System.out.println("======================================");
        System.out.println("        智能快递柜存取系统");
        System.out.println("======================================");
        System.out.println("用户凭 11 位手机号存件、取件、查询；管理员密码 admin123。");
        System.out.println();
    }

    public void showMainMenu() {
        System.out.println("---------- 主菜单 ----------");
        System.out.println("1. 用户存件");
        System.out.println("2. 用户取件");
        System.out.println("3. 个人查询");
        System.out.println("4. 管理员登录");
        System.out.println("0. 退出");
    }

    /** 存件结果：柜号和取件码，locker 为 null 表示该规格满了。 */
    public void showStoreResult(Locker locker) {
        if (locker == null) {
            System.out.println("该规格的柜子已经满了，换个规格试试。");
        } else {
            System.out.println("存件成功：柜号 " + locker.getId() + "，取件码 " + locker.getPickupCode());
            System.out.println("取件时凭手机号和取件码，取件码不区分大小写。");
        }
    }

    /** 取件结果：成功或取件码错误。 */
    public void showPickupResult(boolean success) {
        if (success) {
            System.out.println("取件成功，柜门已打开，请取走快件。");
        } else {
            System.out.println("取件失败：手机号或取件码不正确。");
        }
    }

    /** 个人记录：柜号、取件码、存件时间。 */
    public void showPhoneRecords(String phone, List<Locker> records) {
        System.out.println("手机号 " + phone + " 的未取件记录：");

        if (records.isEmpty()) {
            System.out.println("  暂无未取件记录。");
            return;
        }

        System.out.printf("%-6s %-8s %-20s%n", "柜号", "取件码", "存件时间");
        for (Locker locker : records) {
            System.out.printf("%-6d %-8s %-20s%n",
                    locker.getId(),
                    locker.getPickupCode(),
                    formatTime(locker.getStoredAt()));
        }
    }

    /** 管理员表格：柜号、规格、状态、手机号、取件码、时间，空闲的显示 --。 */
    public void showLockerTable(List<Locker> lockers) {
        System.out.printf("%-6s %-6s %-6s %-13s %-8s %-20s%n",
                "柜号", "规格", "状态", "手机号", "取件码", "存件时间");

        for (Locker locker : lockers) {
            boolean free = locker.isFree();
            System.out.printf("%-6d %-6s %-6s %-13s %-8s %-20s%n",
                    locker.getId(),
                    locker.getSize().getLabel(),
                    locker.getStatus().getLabel(),
                    free ? "--" : locker.getPhone(),
                    free ? "--" : locker.getPickupCode(),
                    free ? "--" : formatTime(locker.getStoredAt()));
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    /** 把毫秒时间戳格式化成 yyyy-MM-dd HH:mm:ss，没有时间显示 --。 */
    private String formatTime(long millis) {
        if (millis <= 0) {
            return "--";
        }
        return Instant.ofEpochMilli(millis)
                .atZone(ZoneId.systemDefault())
                .format(TIME_FORMAT);
    }
}
