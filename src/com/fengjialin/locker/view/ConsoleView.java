package com.fengjialin.locker.view;

import com.fengjialin.locker.model.Locker;

import java.util.List;

/** 控制台展示层：菜单、表格、提示，只负责输出，不判断业务。 */
public class ConsoleView {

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
        // TODO 19.13：打印取件码和柜号，locker 为 null 时提示规格已满
    }

    /** 取件结果：成功或取件码错误。 */
    public void showPickupResult(boolean success) {
        // TODO 19.14：提示取件成功或取件码错误
    }

    /** 个人记录：柜号、取件码、存件时间。 */
    public void showPhoneRecords(String phone, List<Locker> records) {
        // TODO 19.15：打印柜号、取件码、存件时间；没有记录时明确提示
    }

    /** 管理员表格：柜号、规格、状态、手机号、取件码、时间，空闲的显示 --。 */
    public void showLockerTable(List<Locker> lockers) {
        // TODO 19.16：管理员表格，列：柜号、规格、状态、手机号、取件码、存件时间
        // 空闲柜体的关联信息显示为 --
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
