import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MovieManager manager = new MovieManager();

        while (true) {
            System.out.println("\n--- HỆ THỐNG QUẢN LÝ PHIM ---");
            System.out.println("1. Thêm phim mới");
            System.out.println("2. Sửa phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating (>= 8.0)");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Nhập tên phim: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Nhập đạo diễn: ");
                        String director = scanner.nextLine().trim();
                        System.out.print("Nhập ngày phát hành: ");
                        String date = scanner.nextLine().trim();
                        System.out.print("Nhập rating: ");
                        double rating = Double.parseDouble(scanner.nextLine().trim());

                        manager.addMovie(new Movie(id, title, director, date, rating));
                        break;

                    case "2":
                        System.out.print("Nhập ID phim cần sửa: ");
                        int updateId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Nhập tên phim mới: ");
                        String newTitle = scanner.nextLine().trim();
                        System.out.print("Nhập đạo diễn mới: ");
                        String newDirector = scanner.nextLine().trim();
                        System.out.print("Nhập ngày phát hành mới: ");
                        String newDate = scanner.nextLine().trim();
                        System.out.print("Nhập rating mới: ");
                        double newRating = Double.parseDouble(scanner.nextLine().trim());

                        manager.updateMovie(updateId, newTitle, newDirector, newDate, newRating);
                        break;

                    case "3":
                        System.out.print("Nhập ID phim cần xóa: ");
                        int deleteId = Integer.parseInt(scanner.nextLine().trim());
                        manager.deleteMovie(deleteId);
                        break;

                    case "4":
                        System.out.println("--- DANH SÁCH PHIM ---");
                        manager.displayMovies();
                        break;

                    case "5":
                        System.out.print("Nhập tên phim cần tìm: ");
                        String searchTitle = scanner.nextLine().trim();
                        System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
                        try {
                            manager.searchByTitle(searchTitle);
                        } catch (MovieNotFoundException e) {
                            System.out.println("Lỗi: " + e.getMessage());
                        }
                        break;

                    case "6":
                        System.out.println("--- PHIM CÓ RATING >= 8.0 ---");
                        manager.filterByRating();
                        break;

                    case "7":
                        System.out.println("Thoát chương trình. Hẹn gặp lại!");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Lỗi: Chức năng không tồn tại. Vui lòng chọn lại!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi định dạng: Vui lòng nhập số hợp lệ cho ID và Rating!");
            } catch (Exception e) {
                System.out.println("Lỗi hệ thống: " + e.getMessage());
            }
        }
    }
}