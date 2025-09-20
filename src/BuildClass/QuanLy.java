package BuildClass;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<BienLai> ds123;

	public QuanLy() {
		ds123 = new ArrayList<BienLai>(10);
	}

	public void themBienLai(BienLai bienLai123) {
		ds123.add(bienLai123);
	}
	public void nhapDanhSach(Scanner sc123) {
		BienLai bienLai123;
		System.out.print("Nhap vao so luong bien lai: ");
		int n123 = sc123.nextInt();
		sc123.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i123 = 0; i123 < n123; i123++) {
			System.out.println("Bien lai thu " + (i123 + 1) + " la:");
			bienLai123 = new BienLai();
			bienLai123.nhapThongTin(sc123);

			themBienLai(bienLai123);
		}
	}
	public void hienThiDanhSach() {
		for (int i123 = 0; i123 < ds123.size(); i123++) {
			System.out.println("Bien lai thu " + (i123 + 1) + " la:");
			ds123.get(i123).hienThiThongTin();
			System.out.println();
		}
	}
}
