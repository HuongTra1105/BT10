package BuildClass;

import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo123;
	protected int soNha123;
	protected String maCongTo123;

	public KhachHang() {

	}

	public KhachHang(String tenChuHo123, int soNha123, String maCongTo123) {
		this.tenChuHo123 = tenChuHo123;
		this.soNha123 = soNha123;
		this.maCongTo123 = maCongTo123;
	}

	public void nhapThongTin(Scanner sc123) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo123 = sc123.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha123 = sc123.nextInt();
		sc123.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo123 = sc123.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo123);
		System.out.println("\tSo nha: " + soNha123);
		System.out.println("\tMa cong to: " + maCongTo123);
	}
}
