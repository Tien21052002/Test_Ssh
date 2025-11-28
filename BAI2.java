package BAI01;

import java.util.Scanner;

public class BAI2 {
	public static void main(String[] args) {
		Scanner Bai2 = new Scanner(System.in);
		System.out.println("Chieu dai:");

		int chdai = Bai2.nextInt();
		System.out.println("Chieu rộng :");
		int chrong = Bai2.nextInt();

		System.out.println("Chuvi = " + Math.addExact(chdai, chrong) * 2);
		System.out.println("Dien tich = " + Math.multiplyExact(chdai, chrong));
		System.out.println("Max la :" + Math.min(chdai, chrong));

		Bai2.close();
	}
}
