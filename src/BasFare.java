import java.util.Scanner;

public class BasFare {
	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		BusCalc busCalc = new BusCalc();
		
		
		System.out.println("年齢を入力してください");
		int inputAge = scanner.nextInt();
		System.out.println("移動距離を入力してください");
		double inputDistance= scanner.nextDouble();
		
		busCalc.PrintBusFare(inputAge,inputDistance);
		
		scanner.close();
		
	}

}
