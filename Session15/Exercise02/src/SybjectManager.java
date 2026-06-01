import java.util.ArrayList;
import java.util.List;

class SubjectManager<T extends Subject> {
    private List<T> subjects;

    public SubjectManager() {
        this.subjects = new ArrayList<>();
    }

    public void addSubject(T subject) {
        subjects.add(subject);
        System.out.println("Thêm môn học thành công!");
    }

    public void removeSubject(String code) {
        boolean found = false;
        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).getCode().equals(code)) {
                subjects.remove(i);
                System.out.println("Xóa môn học thành công!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Lỗi: Không tìm thấy môn học với mã " + code);
        }
    }

    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học đang trống.");
        } else {
            for (T subject : subjects) {
                System.out.println(subject.toString());
            }
        }
    }

    public void searchByName(String name) {
        boolean found = false;
        for (T subject : subjects) {
            if (subject.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(subject.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có môn học phù hợp.");
        }
    }

    public void filterByCredits() {
        boolean found = false;
        for (T subject : subjects) {
            if (subject.getCredits() > 3) {
                System.out.println(subject.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có môn học nào có số tín chỉ lớn hơn 3.");
        }
    }
}