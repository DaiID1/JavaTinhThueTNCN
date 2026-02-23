import java.util.Scanner;

public class XuLy {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Nhập thông tin
		System.out.print("Nhập tên người nộp thuế: ");
		String name = sc.nextLine();

		System.out.print("Nhập vào tổng thu nhập trong năm đơn vị triệu đồng\n");
		float income = sc.nextFloat();

		System.out.print("Nhập vào số người phụ thuộc: \n");
		int dependents = sc.nextInt();

		// Tính thu nhập chịu thuế
		float taxableIncome = income - 4 - dependents * 1.6f;

		// Tính thuế lũy tiến
		float tax = 0;

		if (taxableIncome <= 0) {
			tax = 0;
		} else if (taxableIncome <= 60) {
			tax = taxableIncome * 0.05f;
		} else if (taxableIncome <= 120) {
			tax = 60 * 0.05f + (taxableIncome - 60) * 0.10f;
		} else if (taxableIncome <= 210) {
			tax = 60 * 0.05f + 60 * 0.10f + (taxableIncome - 120) * 0.15f;
		} else if (taxableIncome <= 384) {
			tax = 60 * 0.05f + 60 * 0.10f + 90 * 0.15f + (taxableIncome - 210) * 0.20f;
		} else if (taxableIncome <= 624) {
			tax = 60 * 0.05f + 60 * 0.10f + 90 * 0.15f + 174 * 0.20f + (taxableIncome - 384) * 0.25f;
		} else if (taxableIncome <= 960) {
			tax = 60 * 0.05f + 60 * 0.10f + 90 * 0.15f + 174 * 0.20f + 240 * 0.25f + (taxableIncome - 624) * 0.30f;
		} else {
			tax = 60 * 0.05f + 60 * 0.10f + 90 * 0.15f + 174 * 0.20f + 240 * 0.25f + 336 * 0.30f
					+ (taxableIncome - 960) * 0.35f;
		}

		// In kết quả
		float tax1 = Math.min(taxableIncome, 60) * 0.05f;
		System.out.println(tax1);
		System.out.println("Số thuế " + name + " phải nộp là " + tax + "triệu đồng");

		sc.close();
	}
}
