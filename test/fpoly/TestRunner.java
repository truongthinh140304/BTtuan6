package fpoly;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("BÁO CÁO KIỂM THỬ - ADD ORGANIZATION UNIT FORM");
        System.out.println("=".repeat(80));

        Result result = JUnitCore.runClasses(OrganizationUnitTest.class);

        System.out.println("\n--- TỔNG QUAN KẾT QUẢ ---");
        System.out.println("Tổng số test case: " + result.getRunCount());
        System.out.println("Số test thành công: " + (result.getRunCount() - result.getFailureCount()));
        System.out.println("Số test thất bại: " + result.getFailureCount());
        System.out.println("Thời gian chạy: " + result.getRunTime() + "ms");

        if (result.getFailureCount() > 0) {
            System.out.println("\n" + "=".repeat(80));
            System.out.println("BẢNG TÓM TẮT LỖI");
            System.out.println("=".repeat(80));
            int count = 1;
            for (Failure failure : result.getFailures()) {
                System.out.println("\n[LỖI #" + count + "]");
                System.out.println("Test Case: " + failure.getTestHeader());
                System.out.println("Mô tả lỗi: " + failure.getMessage());
                System.out.println("Chi tiết: " + failure.getTrace());
                System.out.println("-".repeat(80));
                count++;
            }
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("KẾT QUẢ CUỐI CÙNG: " + (result.wasSuccessful() ? "✓ PASS" : "✗ FAIL"));
        System.out.println("=".repeat(80));
    }
}
