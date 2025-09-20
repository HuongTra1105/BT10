package BuildClass;
import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi123;
	private int chiSoCu123;
	private double tien123;
	public BienLai() {
	}
	public BienLai(int chiSoMoi123, int chiSoCu123, double tien123) {
		this.chiSoMoi123 = chiSoMoi123;
		this.chiSoCu123 = chiSoCu123;
		this.tien123 = tien123;
	}
	public BienLai(String tenChuHo123, int chiSoMoi123, int chiSoCu123, double tien123) {
		this.tenChuHo123 = tenChuHo123;
		this.chiSoMoi123 = chiSoMoi123;
		this.chiSoCu123 = chiSoCu123;
		this.tien123 = tien123;
	}
	public void nhapThongTin(Scanner sc123) {
		super.nhapThongTin(sc123);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi123 = sc123.nextInt();
		sc123.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu123 = sc123.nextInt();
		sc123.nextLine();
		tien123 = (chiSoMoi123 - chiSoCu123) * 750;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi123);
		System.out.println("\tChi so cu: " + chiSoCu123);
		System.out.println("\tTien: " + tien123);
	}
}
