
public class BusCalc {
	void PrintBusFare(int age,double distance) {
		double fare = distance * 100;
		
		if(age < 6) {
			fare = 0;
		}else if (age < 12) {
			fare /= 2;
		}else if (age >65) {
			fare -= 150;
			
		if(fare < 0) {
			fare= 0;
		}
	}
		System.out.println("運賃は" + (int) fare + "円です。");
	}

}
