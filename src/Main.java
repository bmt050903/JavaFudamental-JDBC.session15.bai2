import java.util.Scanner;

public class Main {
    static SubjectManager<Subject> manager = new SubjectManager<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            System.out.println("**** MENU ****");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm môn học theo tên");
            System.out.println("5. Lọc môn học tín chỉ > 3");
            System.out.println("0. Thoát");

            System.out.print("Lựa chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    manager.displaySubjects();
                    break;
                case 2:
                    addSubject();
                    break;
                case 3:
                    System.out.print("Nhập mã môn học cần xóa: ");
                    String code = sc.nextLine();

                    manager.removeSubject(code);
                    break;
                case 4:
                    System.out.print("Nhập tên môn học cần tìm: ");
                    String keyword = sc.nextLine();
                    
                    manager.searchByName(keyword);
                    break;
                case 5:
                    manager.filterByCredits();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (true);
    }

    public static void addSubject() {
        try {
            System.out.print("Mã môn học: ");
            String code = sc.nextLine();

            System.out.print("Tên môn học: ");
            String name = sc.nextLine();

            System.out.print("Số tín chỉ: ");
            int credits = Integer.parseInt(sc.nextLine());

            if (credits < 0 || credits > 10) {
                throw new IllegalArgumentException("Số tín chỉ phải từ 0 đến 10");
            }

            System.out.print("Ngày bắt đầu: ");
            String startDate = sc.nextLine();

            manager.addSubject(new Subject(code, name, credits, startDate));

        } catch (NumberFormatException e) {
            System.out.println("Số tín chỉ phải là số nguyên");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}