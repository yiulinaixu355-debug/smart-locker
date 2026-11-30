package com.fengjialin.locker;

import com.fengjialin.locker.service.LockerService;
import com.fengjialin.locker.storage.LockerRepository;
import com.fengjialin.locker.util.InputReader;
import com.fengjialin.locker.view.ConsoleView;

/** 程序入口：只负责组装对象和跑主菜单，业务逻辑都在别的类里。 */
public class Main {

    private static final String DATA_FILE = "locker_data.txt";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        InputReader input = new InputReader();
        ConsoleView view = new ConsoleView();
        LockerRepository repository = new LockerRepository(DATA_FILE);
        LockerService service = new LockerService(repository);

        service.load();
        view.showWelcome();

        try {
            while (true) {
                view.showMainMenu();
                int choice = input.readInt("请选择：", 0, 4);

                if (choice == 0) {
                    System.out.println("再见。");
                    return;
                }

                // TODO 19.17：根据 choice 进入对应功能
                // 1 存件：读手机号、选规格、调 service.store
                // 2 取件：读手机号、校验锁定、读取件码、调 service.pickup
                // 3 查询：读手机号、调 service.queryByPhone
                // 4 管理员：校验密码后展示表格、按柜号查询
                view.showMessage("功能开发中……");
            }
        } finally {
            input.close();
        }
    }
}
