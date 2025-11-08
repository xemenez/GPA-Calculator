package GPAcalculator;



public class GPAcalculator {
	GPAcourse[] schedule;
	double average;
	double avgTimes;
	double GP;
	double credits;
	
	
	public GPAcalculator(int amount) {
		schedule = new GPAcourse[amount];
	}
	
	public void getCourse(int number) {
		System.out.println(schedule[number - 1].getName());
		System.out.println(schedule[number - 1].getGrade());
		System.out.println(schedule[number - 1].getCredit());
		System.out.println(schedule[number - 1].getPercent());
	}
	
	public void setCourse(String name, double grade, int credit, double percent, int place) {
		schedule[place - 1] = new GPAcourse(name, grade, credit, percent);
	}
	
	public double calculateAverage() {
		for(int i = 0; i < (schedule.length - 2); i++) {
			average = average + schedule[i].getPercent();
			avgTimes = avgTimes + 1.0;
			
		}
		return average / avgTimes;
	}
	
	
	public double calculateGPA() {
		for(int i = 0; i < (schedule.length - 2); i++) {
			GP = GP + schedule[i].getGrade() * schedule[i].getCredit();
			credits = credits + schedule[i].getCredit();
			
			
		}
		
		return GP / credits;
	}
}
