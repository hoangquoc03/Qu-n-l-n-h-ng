package org.example;

import service.OrderManager;
import model.Order;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderManager manager = new OrderManager();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    // ===== THÊM =====
                    case 1:
                        System.out.print("Nhập mã đơn: ");
                        String id = sc.nextLine();

                        System.out.print("Nhập tên khách hàng: ");
                        String name = sc.nextLine();

                        manager.add(new Order(id, name));
                        break;

                    // ===== SỬA =====
                    case 2:
                        manager.display();

                        System.out.print("Nhập vị trí cần sửa: ");
                        int u = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập mã mới: ");
                        String newId = sc.nextLine();

                        System.out.print("Nhập tên khách hàng mới: ");
                        String newName = sc.nextLine();

                        manager.update(u, new Order(newId, newName));
                        break;

                    // ===== XÓA =====
                    case 3:
                        manager.display();

                        System.out.print("Nhập vị trí cần xóa: ");
                        int d = Integer.parseInt(sc.nextLine());

                        manager.delete(d);
                        break;

                    // ===== HIỂN THỊ =====
                    case 4:
                        manager.display();
                        break;

                    case 0:
                        System.out.println("Thoát!");
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Nhập không phải số!");
            }
        }
    }
}