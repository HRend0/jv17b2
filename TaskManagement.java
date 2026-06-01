package todo;

import java.sql.*;

public class TaskManagement {

    public void addTask(String taskName, String status) {
        String sql = "{call add_task(?, ?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, taskName);
            cstmt.setString(2, status);
            cstmt.execute();
            System.out.println("Thêm công việc thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    public void listTasks() {
        String sql = "{call list_tasks()}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            System.out.println("\n--- DANH SÁCH CÔNG VIỆC ---");
            System.out.printf("%-5s | %-30s | %-20s\n", "ID", "Tên công việc", "Trạng thái");
            System.out.println("---------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-5d | %-30s | %-20s\n",
                        rs.getInt("id"),
                        rs.getString("task_name"),
                        rs.getString("status"));
            }
            if (!hasData) {
                System.out.println("Trống. Hiện tại không có công việc nào.");
            }

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    public void updateTaskStatus(int taskId, String status) {
        String sql = "{call update_task_status(?, ?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, taskId);
            cstmt.setString(2, status);
            int rowsAffected = cstmt.executeUpdate(); // Hoặc cstmt.execute() tùy phiên bản driver
            System.out.println("Cập nhật trạng thái thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    public void deleteTask(int taskId) {
        String sql = "{call delete_task(?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, taskId);
            cstmt.execute();
            System.out.println("Xóa công việc thành công!");

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    public void searchTaskByName(String taskName) {
        String sql = "{call search_task_by_name(?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, taskName);
            try (ResultSet rs = cstmt.executeQuery()) {
                System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
                System.out.printf("%-5s | %-30s | %-20s\n", "ID", "Tên công việc", "Trạng thái");
                System.out.println("---------------------------------------------------------");

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("%-5d | %-30s | %-20s\n",
                            rs.getInt("id"),
                            rs.getString("task_name"),
                            rs.getString("status"));
                }
                if (!found) {
                    System.out.println("Không tìm thấy công việc nào khớp với từ khóa.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }

    public void taskStatistics() {
        String sql = "{call task_statistics()}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cstmt = conn.prepareCall(sql);
             ResultSet rs = cstmt.executeQuery()) {

            System.out.println("\n--- THỐNG KÊ CÔNG VIỆC ---");
            if (rs.next()) {
                System.out.println("Chưa hoàn thành: " + rs.getInt("chua_hoan_thanh"));
                System.out.println("Đã hoàn thành: " + rs.getInt("da_hoan_thanh"));
            }

        } catch (SQLException e) {
            System.err.println("Lỗi cơ sở dữ liệu: " + e.getMessage());
        }
    }
}