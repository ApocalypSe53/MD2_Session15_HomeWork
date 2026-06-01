import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();

        while (true) {
            System.out.println("\n--- HỆ THỐNG QUẢN LÝ MÔN HỌC ---");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học theo tín chỉ (> 3)");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("--- DANH SÁCH MÔN HỌC ---");
                    manager.displaySubjects();
                    break;

                case "2":
                    System.out.print("Nhập mã môn học: ");
                    String code = scanner.nextLine().trim();
                    System.out.print("Nhập tên môn học: ");
                    String name = scanner.nextLine().trim();

                    int credits = 0;
                    while (true) {
                        System.out.print("Nhập số tín chỉ: ");
                        try {
                            credits = Integer.parseInt(scanner.nextLine().trim());
                            if (credits < 0 || credits > 10) {
                                throw new InvalidCreditException("Số tín chỉ không hợp lệ (phải từ 0 đến 10).");
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Lỗi: Vui lòng nhập một số nguyên!");
                        } catch (InvalidCreditException e) {
                            System.out.println("Lỗi: " + e.getMessage() + " Yêu cầu nhập lại.");
                        }
                    }

                    System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
                    String startDate = scanner.nextLine().trim();

                    manager.addSubject(new Subject(code, name, credits, startDate));
                    break;

                case "3":
                    System.out.print("Nhập mã môn học cần xóa: ");
                    String removeCode = scanner.nextLine().trim();
                    manager.removeSubject(removeCode);
                    break;

                case "4":
                    System.out.print("Nhập tên môn học cần tìm: ");
                    String searchName = scanner.nextLine().trim();
                    System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
                    manager.searchByName(searchName);
                    break;

                case "5":
                    System.out.println("--- CÁC MÔN HỌC CÓ TÍN CHỈ > 3 ---");
                    manager.filterByCredits();
                    break;

                case "6":
                    System.out.println("Thoát chương trình. Hẹn gặp lại!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Lỗi: Lựa chọn không hợp lệ. Vui lòng chọn lại!");
            }
        }
    }
}