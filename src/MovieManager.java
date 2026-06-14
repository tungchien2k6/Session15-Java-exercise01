import java.time.LocalDate;
import java.util.ArrayList;

public class MovieManager {
    private ArrayList<Movie> movies = new ArrayList<>();
    private int nextId = 1;

    public void addMovie(String title, String director, LocalDate releaseDate, double rating) {
        Movie m = new Movie(nextId++, title, director, releaseDate, rating);
        movies.add(m);
        System.out.println("Phim đã được thêm thành công.");
    }

    public void updateMovie(int id, String title, String director, LocalDate releaseDate, double rating) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                m.setTitle(title);
                m.setDirector(director);
                m.setReleaseDate(releaseDate);
                m.setRating(rating);
                System.out.println("Cập nhật phim thành công !");
                return;
            }
        }
        System.out.println("Không tìm thấy phim có ID " + id);
    }

    public void deleteMovie(int id) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == id) {
                System.out.println("Phim đã được xóa thành công.");
                movies.remove(i);
                return;
            }
        }
        System.out.println("Không tìm thấy phim muốn xóa !");
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Không có phim nào trong danh sách.");
            return;
        }
        System.out.println("Danh sách phim:");
        for (Movie m : movies) {
            System.out.println(m);
        }
    }

    public void searchByTitle(String keyword) {
        boolean found = false;
        for (Movie m : movies) {
            if (m.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("Phim tìm thấy: " + m);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim có tên chứa từ khóa: " + keyword);
        }
    }

    public void searchByRating(double minRating) {
        boolean found = false;
        System.out.println("Danh sách các phim có rating lớn hơn " + minRating + ":");
        for (Movie m : movies) {
            if (m.getRating() >= minRating) {
                System.out.println(m);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim nào có rating lớn hơn " + minRating);
        }
    }
}