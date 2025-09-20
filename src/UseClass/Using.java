package UseClass;

import java.util.Scanner;
import BuildClass.QuanLy;

public class Using {

	public static void main(String[] args) {
		Scanner sc123 = new Scanner(System.in);

		QuanLy ql123 = new QuanLy();
		ql123.nhapDanhSach(sc123);

		System.out.println("Danh sach bien lai cua cac ho gia dinh la:");
		ql123.hienThiDanhSach();

		sc123.close();
	}

}
