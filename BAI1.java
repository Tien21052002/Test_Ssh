package BAI01;

import java.util.Scanner;

public class BAI1 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Tên sinh viên :");
		String SV = scanner.nextLine();
		System.out.printf("Điểm :");
		double Diem = scanner.nextDouble();

		System.out.println(SV + " có điểm " + Diem);
		scanner.close();
	};
}
