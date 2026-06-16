import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private ArrayList<T> subjects = new ArrayList<>();

    public T findByCode(String code) {
        for (T subject : subjects) {
            if (subject.getCode().equalsIgnoreCase(code)) {
                return subject;
            }
        }
        return null;
    }

    public void addSubject(T subject) {
        subjects.add(subject);
        System.out.println("Thêm môn học thành công");
    }

    public void removeSubject(String code) {
        T subject = findByCode(code);
        if (subject != null) {
            subjects.remove(subject);
            System.out.println("Xóa thành công");
        } else {
            System.out.println("Không tìm thấy môn học");
        }
    }

    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống");
            return;
        }

        subjects.forEach(System.out::println);
    }

    public void searchByName(String keyword) {
        boolean found = false;
        for (T subject : subjects) {
            if (subject.getName()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học phù hợp");
        }
    }

    public void filterByCredits() {
        boolean found = false;
        for (T subject : subjects) {
            if (subject.getCredits() > 3) {
                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học nào có tín chỉ > 3");
        }
    }
}
