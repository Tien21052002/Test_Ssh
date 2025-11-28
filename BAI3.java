package BAI01;

import java.util.Scanner;

public class BAI3 {
	public static void main(String[] args) {
		Scanner Bai03 = new Scanner(System.in);
		System.out.println("Cạnh của khối lập phương bằng:");
		int canhkh = Bai03.nextInt();

		System.out.println("Thể tích của khối bằng :" + Math.pow(canhkh, 3));

		Bai03.close();
	}
}
