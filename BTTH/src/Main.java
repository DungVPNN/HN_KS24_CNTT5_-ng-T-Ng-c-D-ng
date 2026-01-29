import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String[] mssvList = new String[100];
    static int count = 0;
    static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========= QUẢN LÝ MSSV =========");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV mới");
            System.out.println("3. Cập nhật MSSV theo index");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("0. Thoát");
            System.out.println("================================");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: displayMSSV();
                break;
                case 2: addMSSV();
                break;
                case 3: updateMSSV();
                break;
                case 4: deleteMSSV();
                break;
                case 5: searchMSSV();
                break;
                case 0: System.out.println("Thoát chương trình. Tạm biệt!");
                break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }

    static void displayMSSV() {
        if (count == 0) {
            System.out.println("Danh sách MSSV đang rỗng.");
            return;
        }
        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    static void addMSSV() {
        if (count == 100) {
            System.out.println("Danh sách đã đầy, không thể thêm!");
            return;
        }
        String newMSSV;
        while (true){
            System.out.print("Nhập MSSV mới B + 7 chữ số: ");
            newMSSV = sc.nextLine();
            if (newMSSV.matches(MSSV_REGEX)) break;
            System.out.println("MSSV không hợp lệ! Vui lòng nhập lại.");
        }

        mssvList[count] = newMSSV;
        count++;
        System.out.println("Thêm MSSV thành công!");
    }

    static void updateMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng, không thể cập nhật.");
            return;
        }
        System.out.print("Nhập vị trí cần sửa (1 - " + count + "): ");
        int index = Integer.parseInt(sc.nextLine()) - 1;
        if (index < 0 || index >= count) {
            System.out.println("Index không hợp lệ!");
            return;
        }
        String newMSSV;
        do {
            System.out.print("Nhập MSSV mới: ");
            newMSSV = sc.nextLine();
        } while (!newMSSV.matches(MSSV_REGEX));

        mssvList[index] = newMSSV;
        System.out.println("Cập nhật MSSV thành công!");
    }

    static void deleteMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng, không thể xóa.");
            return;
        }
        System.out.print("Nhập MSSV cần xóa: ");
        String deleteMSSV = sc.nextLine();
        int deleteIndex = -1;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].equals(deleteMSSV)) {
                deleteIndex = i;
                break;
            }
        }
        if (deleteIndex == -1) {
            System.out.println("Không tìm thấy MSSV cần xóa.");
            return;
        }
        for (int i = deleteIndex; i < count - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }
        mssvList[count - 1] = null;
        count--;
        System.out.println("Xóa MSSV thành công!");
    }

    static void searchMSSV() {
        if (count == 0) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        System.out.print("Nhập chuỗi cần tìm: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + mssvList[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy MSSV phù hợp.");
        }
    }
}
