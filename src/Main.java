import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dsMSSV = new String[100];
        int count = 0;
        String regex = "^B\\d{7}$";

        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm mới MSSV");
            System.out.println("3. Cập nhật MSSV");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    // --- Chức năng Hiển thị ---
                    System.out.println("\n--- DANH SÁCH MSSV ---");
                    if (count == 0) {
                        System.out.println("Danh sách hiện đang rỗng!");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.printf("%d. %s\n", (i + 1), dsMSSV[i]);
                        }
                    }
                    break;

                case "2":
                    // --- Chức năng Thêm mới ---
                    if (count >= 100) {
                        System.out.println("Lỗi: Danh sách đã đầy (tối đa 100)!");
                    } else {
                        String newMSSV;
                        while (true) {
                            System.out.print("Nhập MSSV mới (Định dạng Bxxxxxxx): ");
                            newMSSV = sc.nextLine();
                            if (Pattern.matches(regex, newMSSV)) {
                                break;
                            }
                            System.out.println("Lỗi: MSSV phải bắt đầu bằng B và có đúng 7 chữ số!");
                        }
                        dsMSSV[count] = newMSSV;
                        count++;
                        System.out.println("Thêm mới thành công!");
                    }
                    break;

                case "3":
                    // --- Chức năng Cập nhật ---
                    System.out.print("Nhập vị trí cần sửa (từ 1 đến " + count + "): ");
                    try {
                        int indexSua = Integer.parseInt(sc.nextLine()) - 1;
                        if (indexSua >= 0 && indexSua < count) {
                            String updatedMSSV;
                            while (true) {
                                System.out.print("Nhập MSSV mới cho vị trí " + (indexSua + 1) + ": ");
                                updatedMSSV = sc.nextLine();
                                if (Pattern.matches(regex, updatedMSSV)) {
                                    break;
                                }
                                System.out.println("Lỗi: Định dạng không hợp lệ!");
                            }
                            dsMSSV[indexSua] = updatedMSSV;
                            System.out.println("Cập nhật thành công!");
                        } else {
                            System.out.println("Vị trí không tồn tại!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: Vui lòng nhập số nguyên!");
                    }
                    break;

                case "4":
                    // --- Chức năng Xóa (Dồn mảng) ---
                    System.out.print("Nhập MSSV cần xóa: ");
                    String mssvXoa = sc.nextLine();
                    int foundIndex = -1;

                    // Tìm vị trí
                    for (int i = 0; i < count; i++) {
                        if (dsMSSV[i].equalsIgnoreCase(mssvXoa)) {
                            foundIndex = i;
                            break;
                        }
                    }

                    if (foundIndex != -1) {
                        // Thực hiện dồn mảng
                        for (int i = foundIndex; i < count - 1; i++) {
                            dsMSSV[i] = dsMSSV[i + 1];
                        }
                        dsMSSV[count - 1] = null; // Xóa phần tử cuối
                        count--;
                        System.out.println("Đã xóa MSSV thành công!");
                    } else {
                        System.out.println("Không tìm thấy MSSV này trong hệ thống!");
                    }
                    break;

                case "5":
                    // --- Chức năng Tìm kiếm ---
                    System.out.print("Nhập chuỗi ký tự cần tìm: ");
                    String keyword = sc.nextLine().toLowerCase();
                    boolean checkFind = false;
                    System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
                    for (int i = 0; i < count; i++) {
                        if (dsMSSV[i].toLowerCase().contains(keyword)) {
                            System.out.println(dsMSSV[i]);
                            checkFind = true;
                        }
                    }
                    if (!checkFind) {
                        System.out.println("Không tìm thấy MSSV nào chứa chuỗi trên.");
                    }
                    break;

                case "6":
                    // --- Thoát ---
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        }
    }
}