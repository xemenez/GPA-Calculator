package GPAcalculator;

public class GPAmain {

	public static void main(String[] args) {
		GPAcalculator schedule1 = new GPAcalculator(4);
		schedule1.setCourse("math", 4.0, 3, 90, 1);
		schedule1.setCourse("eng", 2.0, 3, 75, 2);
		schedule1.getCourse(1);
		System.out.println(schedule1.calculateAverage());
		System.out.println(schedule1.calculateGPA());
		
	}

}
