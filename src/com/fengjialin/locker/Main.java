package com.fengjialin.locker;

import com.fengjialin.locker.model.Locker;
import com.fengjialin.locker.model.LockerSize;
import com.fengjialin.locker.service.LockerService;
import com.fengjialin.locker.storage.LockerRepository;
import com.fengjialin.locker.util.InputReader;
import com.fengjialin.locker.view.ConsoleView;

import java.util.List;

/** 程序入口：只负责组装对象和跑主菜单，业务逻辑都在别的类里。 */
public class Main {

    private static final String DATA_FILE = "locker_data.txt";
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String[] SIZE_CHOICES = {"1", "2", "3"};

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

                if (choice == 1) {
                    store(service, view, input);
                } else if (choice == 2) {
                    pickup(service, view, input);
                } else if (choice == 3) {
                    query(service, view, input);
                } else {
                    admin(service, view, input);
                }
            }
        } finally {
            input.close();
        }
    }

    /** 存件：读手机号、选规格、调业务层分配柜子。 */
    private static void store(LockerService service, ConsoleView view, InputReader input) {
        String phone = input.readPhone("请输入手机号：");
        if (checkLocked(service, view, phone)) {
            return;
        }

        view.showMessage("请选择柜体规格：1 大柜  2 中柜  3 小柜");
        String choice = input.readCommand("请选择：", SIZE_CHOICES);
        LockerSize size = "1".equals(choice) ? LockerSize.LARGE
                : "2".equals(choice) ? LockerSize.MEDIUM
                : LockerSize.SMALL;

        Locker locker = service.store(phone, size);
        view.showStoreResult(locker);
    }

    /** 取件：读手机号、取件码，锁定期间直接拦截。 */
    private static void pickup(LockerService service, ConsoleView view, InputReader input) {
        String phone = input.readPhone("请输入手机号：");
        if (checkLocked(service, view, phone)) {
            return;
        }

        String pickupCode = input.readLine("请输入取件码：");
        boolean success = service.pickup(phone, pickupCode);
        view.showPickupResult(success);

        if (!success && service.isLocked(phone)) {
            view.showMessage("输错次数过多，该手机号已锁定，请 "
                    + service.remainingLockSeconds(phone) + " 秒后再试。");
        }
    }

    /** 个人查询：列出该手机号所有未取件记录。 */
    private static void query(LockerService service, ConsoleView view, InputReader input) {
        String phone = input.readPhone("请输入手机号：");
        if (checkLocked(service, view, phone)) {
            return;
        }

        view.showPhoneRecords(phone, service.queryByPhone(phone));
    }

    /** 管理员：验证密码后可查看全部柜体或按柜号查询。 */
    private static void admin(LockerService service, ConsoleView view, InputReader input) {
        String password = input.readLine("请输入管理员密码：");
        if (!ADMIN_PASSWORD.equals(password)) {
            view.showMessage("密码错误，返回主菜单。");
            return;
        }

        while (true) {
            view.showMessage("1 查看全部柜体    2 按柜号查询    0 返回");
            int choice = input.readInt("请选择：", 0, 2);

            if (choice == 0) {
                return;
            }

            if (choice == 1) {
                view.showLockerTable(service.getRoom().getLockers());
            } else {
                int id = input.readInt("请输入柜号（1-100）：", 1, 100);
                Locker locker = service.getRoom().findById(id);
                view.showLockerTable(List.of(locker));
            }
        }
    }

    /** 手机号处于锁定期时给出剩余秒数，并让调用方直接返回。 */
    private static boolean checkLocked(LockerService service, ConsoleView view, String phone) {
        if (service.isLocked(phone)) {
            view.showMessage("该手机号输错次数过多，请 "
                    + service.remainingLockSeconds(phone) + " 秒后再试。");
            return true;
        }
        return false;
    }
}