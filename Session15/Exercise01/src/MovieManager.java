import java.util.ArrayList;
import java.util.List;

public class MovieManager {
    private List<Movie> movies;

    public MovieManager() {
        this.movies = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
        System.out.println("Thêm phim mới thành công!");
    }

    public void updateMovie(int id, String title, String director, String releaseDate, double rating) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                movie.setTitle(title);
                movie.setDirector(director);
                movie.setReleaseDate(releaseDate);
                movie.setRating(rating);
                System.out.println("Cập nhật thông tin phim thành công!");
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy phim với ID " + id);
    }

    public void deleteMovie(int id) {
        boolean removed = movies.removeIf(movie -> movie.getId() == id);
        if (removed) {
            System.out.println("Xóa phim thành công!");
        } else {
            System.out.println("Lỗi: Không tìm thấy phim với ID " + id);
        }
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim đang trống.");
        } else {
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        }
    }

    public void searchByTitle(String title) throws MovieNotFoundException {
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            throw new MovieNotFoundException("Không tìm thấy phim");
        }
    }

    public void filterByRating() {
        boolean found = false;
        for (Movie movie : movies) {
            if (movie.getRating() >= 8.0) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có phim nào đạt rating >= 8.0.");
        }
    }
}