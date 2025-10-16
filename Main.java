import java.util.*;

// ====== MÃ MÀU CHO CONSOLE ======
class Color {
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";
}

// ======= LỚP CHA =======
class Nguoi {
    protected String id;
    protected String hoTen;
    protected String email;
    protected String matKhau;
    protected String soDienThoai;

    public Nguoi() {}

    public Nguoi(String id, String hoTen, String email, String matKhau, String soDienThoai) {
        this.id = id;
        this.hoTen = hoTen;
        this.email = email;
        this.matKhau = matKhau;
        this.soDienThoai = soDienThoai;
    }

    public boolean dangNhap(String email, String mk) {
        return this.email.equals(email) && this.matKhau.equals(mk);
    }

    public void doiMatKhau(String mkMoi) {
        this.matKhau = mkMoi;
        System.out.println(Color.GREEN + "✅ Mật khẩu đã được đổi thành công!" + Color.RESET);
    }

    public void hienThiThongTin() {
        System.out.println("ID: " + id + " | Họ tên: " + hoTen + " | Email: " + email);
    }
    public String getHoTen() {
    return hoTen;
    }

    public String getId() {
    return id;
    }

}

// ======= LỚP USER =======
class User extends Nguoi {
    private List<String> lichSuHoatDong = new ArrayList<>();

    public User(String id, String hoTen, String email, String matKhau, String soDienThoai) {
        super(id, hoTen, email, matKhau, soDienThoai);
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(Color.CYAN + "👤 [User] " + hoTen + " (" + email + ")" + Color.RESET);
    }

    public void capNhatThongTin(String ten, String emailMoi) {
        this.hoTen = ten;
        this.email = emailMoi;
        System.out.println(Color.GREEN + "✅ Thông tin cá nhân đã được cập nhật!" + Color.RESET);
    }

    public void xemLichSuHoatDong() {
        System.out.println(Color.YELLOW + "📜 Lịch sử hoạt động của " + hoTen + ":" + Color.RESET);
        if (lichSuHoatDong.isEmpty()) {
            System.out.println("Chưa có hoạt động nào.");
        } else {
            for (String hd : lichSuHoatDong) {
                System.out.println("- " + hd);
            }
        }
    }

    public void themHoatDong(String hd) {
        lichSuHoatDong.add(hd);
    }
}

// ======= LỚP ADMIN =======
class Admin extends Nguoi {
    private String chucVu;
    private List<User> danhSachUser = new ArrayList<>();

    public Admin(String id, String hoTen, String email, String matKhau, String soDienThoai, String chucVu) {
        super(id, hoTen, email, matKhau, soDienThoai);
        this.chucVu = chucVu;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println(Color.PURPLE + "🧑‍💼 [Admin] " + hoTen + " - " + chucVu + Color.RESET);
    }
    public void themUser(User u) {
        danhSachUser.add(u);
        System.out.println(Color.GREEN + "✅ Đã thêm user: " + u.getHoTen() + Color.RESET);
    }

    public void xoaUser(String id) {
        for (User u : danhSachUser) {
            if (u.getId().equals(id)) {
                danhSachUser.remove(u);
                System.out.println(Color.RED + "❌ Đã xóa user có ID: " + id + Color.RESET);
                return;
            }
        }
        System.out.println(Color.YELLOW + "⚠️ Không tìm thấy user có ID: " + id + Color.RESET);
    }

    public void xemDanhSachUser() {
        if (danhSachUser.isEmpty()) {
            System.out.println(Color.YELLOW + "📭 Chưa có người dùng nào trong hệ thống." + Color.RESET);
            return;
        }
        System.out.println(Color.BLUE + "\n📋 Danh sách người dùng:" + Color.RESET);
        for (Nguoi u : danhSachUser) {
            u.hienThiThongTin();
        }
    }

    public List<User> getDanhSachUser() {
        return danhSachUser;
    }
}

// ======= CHƯƠNG TRÌNH CHÍNH =======
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin("AD01", "Nguyễn Văn A", "admin@gmail.com", "123", "0909123456", "Quản lý ký túc xá");
        User u1 = new User("U01", "Trần Văn B", "b@gmail.com", "111", "0909888777");
        User u2 = new User("U02", "Lê Thị C", "c@gmail.com", "222", "0911222333");

        admin.themUser(u1);
        admin.themUser(u2);

        int chon;
        do {
            System.out.println(Color.BOLD + Color.BLUE + "\n===== MENU CHÍNH =====" + Color.RESET);
            System.out.println(Color.CYAN + "1. Đăng nhập Admin" + Color.RESET);
            System.out.println(Color.GREEN + "2. Đăng nhập User" + Color.RESET);
            System.out.println(Color.RED + "0. Thoát" + Color.RESET);
            System.out.print(Color.YELLOW + "Chọn: " + Color.RESET);
            chon = sc.nextInt();
            sc.nextLine();

            if (chon == 1) {
                System.out.print("Nhập email: ");
                String email = sc.nextLine();
                System.out.print("Nhập mật khẩu: ");
                String mk = sc.nextLine();

                if (admin.dangNhap(email, mk)) {
                    admin.hienThiThongTin();

                    int chon2;
                    do {
                        System.out.println(Color.BOLD + Color.PURPLE + "\n----- MENU ADMIN -----" + Color.RESET);
                        System.out.println("1. Xem danh sách user");
                        System.out.println("2. Thêm user");
                        System.out.println("3. Xóa user");
                        System.out.println("0. Đăng xuất");
                        System.out.print("Chọn: ");
                        chon2 = sc.nextInt();
                        sc.nextLine();

                        switch (chon2) {
                            case 1 -> admin.xemDanhSachUser();
                            case 2 -> {
                                System.out.print("Nhập ID user: ");
                                String id = sc.nextLine();
                                System.out.print("Nhập họ tên: ");
                                String ten = sc.nextLine();
                                System.out.print("Nhập email: ");
                                String mail = sc.nextLine();
                                System.out.print("Nhập mật khẩu: ");
                                String pass = sc.nextLine();
                                System.out.print("Nhập số điện thoại: ");
                                String sdt = sc.nextLine();
                                admin.themUser(new User(id, ten, mail, pass, sdt));
                            }
                            case 3 -> {
                                System.out.print("Nhập ID user muốn xóa: ");
                                String idxoa = sc.nextLine();
                                admin.xoaUser(idxoa);
                            }
                            case 0 -> System.out.println(Color.YELLOW + "⬅️ Quay lại menu chính..." + Color.RESET);
                            default -> System.out.println(Color.RED + "❌ Lựa chọn không hợp lệ!" + Color.RESET);
                        }
                    } while (chon2 != 0);

                } else {
                    System.out.println(Color.RED + "❌ Sai tài khoản hoặc mật khẩu!" + Color.RESET);
                }

            } else if (chon == 2) {
                System.out.print("Nhập email: ");
                String email = sc.nextLine();
                System.out.print("Nhập mật khẩu: ");
                String mk = sc.nextLine();

                boolean found = false;
                for (User u : admin.getDanhSachUser()) {
                    if (u.dangNhap(email, mk)) {
                        u.hienThiThongTin();
                        u.themHoatDong("Đăng nhập hệ thống");
                        u.xemLichSuHoatDong();
                        found = true;
                        break;
                    }
                }
                if (!found)
                    System.out.println(Color.RED + "❌ Sai thông tin đăng nhập!" + Color.RESET);
            }

        } while (chon != 0);

        System.out.println(Color.CYAN + "👋 Tạm biệt!" + Color.RESET);
        sc.close();
    }
}
