package com.fengjialin.locker.util;

import java.util.Arrays;
import java.util.Scanner;

/**
 * 控制台输入：所有读取都带校验，非法输入提示后重来，不把异常抛给调用方。
 */
public class InputReader {

    private static final String[] YES_NO = {"Y", "N"};

    private final Scanner scanner = new Scanner(System.in);

    public int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("输入不能为空，请重新输入。");
                continue;
            }

            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("请输入 " + min + " 到 " + max + " 之间的整数。");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("“" + line + "”不是有效的整数，请重新输入。");
            }
        }
    }

    public String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("输入不能为空，请重新输入。");
        }
    }

    /**
     * 读取 11 位纯数字手机号。
     */
    public String readPhone(String prompt) {
        while (true) {
            String phone = readLine(prompt);
            if (phone.matches("\\d{11}")) {
                return phone;
            }
            System.out.println("手机号必须是 11 位数字，请重新输入。");
        }
    }

    public String readCommand(String prompt, String[] allowed) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toUpperCase();

            if (line.isEmpty()) {
                System.out.println("输入不能为空，请重新输入。");
                continue;
            }

            for (String command : allowed) {
                if (command.equals(line)) {
                    return line;
                }
            }

            System.out.println("无效的指令，请输入 " + Arrays.toString(allowed) + "。");
        }
    }

    public boolean readYesNo(String prompt) {
        return "Y".equals(readCommand(prompt + "（Y/N）：", YES_NO));
    }

    public void close() {
        scanner.close();
    }
}
