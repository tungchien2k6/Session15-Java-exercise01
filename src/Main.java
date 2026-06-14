import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MovieManager manager = new MovieManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = getValidChoice(sc);

            switch (choice) {
                case 1: addMovieMenu(manager, sc); break;
                case 2: deleteMovieMenu(manager, sc); break;
                case 3: updateMovieMenu(manager, sc); break;
                case 4: manager.displayMovies(); break;
                case 5: searchMovieMenu(manager, sc); break;
                case 6: filterRatingMenu(manager, sc); break;
                case 7:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    sc.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n************** MENU QUẢN LÝ PHIM **************");
        System.out.println("1. Thêm phim");
        System.out.println("2. Xóa phim");
        System.out.println("3. Sửa phim");
        System.out.println("4. Hiển thị phim");
        System.out.println("5. Tìm kiếm phim theo tên");
        System.out.println("6. Lọc phim theo rating");
        System.out.println("7. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    private static int getValidChoice(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Vui lòng nhập số hợp lệ: ");
            }
        }
    }

    private static void addMovieMenu(MovieManager manager, Scanner sc) {
        System.out.print("Nhập tiêu đề phim: ");
        String title = sc.nextLine();
        System.out.print("Nhập đạo diễn: ");
        String director = sc.nextLine();
        System.out.print("Nhập ngày phát hành (dd-MM-yyyy): ");
        LocalDate date = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.print("Nhập rating: ");
        double rating = Double.parseDouble(sc.nextLine());

        manager.addMovie(title, director, date, rating);
    }

    private static void deleteMovieMenu(MovieManager manager, Scanner sc) {
        System.out.print("Nhập ID phim cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        manager.deleteMovie(id);
    }

    private static void updateMovieMenu(MovieManager manager, Scanner sc) {
        System.out.print("Nhập ID phim muốn sửa: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập tiêu đề phim: ");
        String title = sc.nextLine();
        System.out.print("Nhập đạo diễn: ");
        String director = sc.nextLine();
        System.out.print("Nhập ngày phát hành (dd-MM-yyyy): ");
        LocalDate date = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.print("Nhập rating: ");
        double rating = Double.parseDouble(sc.nextLine());

        manager.updateMovie(id, title, director, date, rating);
    }

    private static void searchMovieMenu(MovieManager manager, Scanner sc) {
        System.out.print("Nhập tiêu đề phim để tìm kiếm: ");
        String keyword = sc.nextLine();
        manager.searchByTitle(keyword);
    }

    private static void filterRatingMenu(MovieManager manager, Scanner sc) {
        System.out.print("Nhập rating tối thiểu để lọc: ");
        double minRating = Double.parseDouble(sc.nextLine());
        manager.searchByRating(minRating);
    }
}