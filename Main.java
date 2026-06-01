package todo;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManagement manager = new TaskManagement();

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        int choice = -1;
        do {
            showMenu();
            try {
                System.out.print("Mời bạn chọn chức năng (1-7): ");
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    throw new IllegalArgumentException("Lựa chọn không được để trống!");
                }
                choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        handleAddTask();
                        break;
                    case 2:
                        manager.listTasks();
                        break;
                    case 3:
                        handleUpdateStatus();
                        break;
                    case 4:
                        handleDeleteTask();
                        break;
                    case 5:
                        handleSearchTask();
                        break;
                    case 6:
                        manager.taskStatistics();
                        break;
                    case 7:
                        System.out.println("Tạm biệt! Hẹn gặp lại.");
                        break;
                    default:
                        System.out.println("Vui lòng chỉ chọn từ 1 đến 7.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Sai kiểu dữ liệu! Vui lòng nhập vào một số nguyên hợp lệ.");
            } catch (IllegalArgumentException e) {
                System.err.println(e.getMessage());
            } catch (Exception e) {
                System.err.println("Đã có lỗi xảy ra: " + e.getMessage());
            }
            System.out.println();
        } while (choice != 7);
    }

    private static void showMenu() {
        System.out.println("===== ỨNG DỤNG QUẢN LÝ TO-DO LIST =====");
        System.out.println("1. Thêm công việc");
        System.out.println("2. Liệt kê danh sách công việc");
        System.out.println("3. Cập nhật trạng thái công việc");
        System.out.println("4. Xóa công việc");
        System.out.println("5. Tìm kiếm công việc theo tên");
        System.out.println("6. Thống kê công việc");
        System.out.println("7. Thoát");
    }

    private static void handleAddTask() {
        System.out.print("Nhập tên công việc: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.err.println("Tên công việc không được để trống!");
            return;
        }

        System.out.println("Chọn trạng thái công việc:");
        System.out.println("1. chưa hoàn thành");
        System.out.println("2. đã hoàn thành");
        System.out.print("Lựa chọn của bạn (1 hoặc 2): ");
        String statusChoice = scanner.nextLine().trim();

        String status;
        if ("1".equals(statusChoice)) {
            status = "chưa hoàn thành";
        } else if ("2".equals(statusChoice)) {
            status = "đã hoàn thành";
        } else {
            System.err.println("Lựa chọn trạng thái không hợp lệ! Mặc định gán: 'chưa hoàn thành'");
            status = "chưa hoàn thành";
        }

        manager.addTask(name, status);
    }

    private static void handleUpdateStatus() {
        try {
            System.out.print("Nhập ID công việc cần cập nhật: ");
            String idInput = scanner.nextLine().trim();
            if (idInput.isEmpty()) throw new IllegalArgumentException("ID không được để trống!");
            int id = Integer.parseInt(idInput);

            System.out.println("Chọn trạng thái mới:");
            System.out.println("1. chưa hoàn thành");
            System.out.println("2. đã hoàn thành");
            System.out.print("Lựa chọn của bạn (1 hoặc 2): ");
            String statusChoice = scanner.nextLine().trim();

            String status;
            if ("1".equals(statusChoice)) {
                status = "chưa hoàn thành";
            } else if ("2".equals(statusChoice)) {
                status = "đã hoàn thành";
            } else {
                System.err.println("Lựa chọn sai. Hủy cập nhật.");
                return;
            }

            manager.updateTaskStatus(id, status);
        } catch (NumberFormatException e) {
            System.err.println("Sai kiểu dữ liệu! ID phải là một số nguyên.");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void handleDeleteTask() {
        try {
            System.out.print("Nhập ID công việc cần xóa: ");
            String idInput = scanner.nextLine().trim();
            if (idInput.isEmpty()) throw new IllegalArgumentException("ID không được để trống!");
            int id = Integer.parseInt(idInput);

            manager.deleteTask(id);
        } catch (NumberFormatException e) {
            System.err.println("Sai kiểu dữ liệu! ID phải là một số nguyên.");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static void handleSearchTask() {
        System.out.print("Nhập tên (hoặc một phần tên) công việc cần tìm: ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.err.println("Từ khóa tìm kiếm không được để trống!");
            return;
        }
        manager.searchTaskByName(keyword);
    }
}