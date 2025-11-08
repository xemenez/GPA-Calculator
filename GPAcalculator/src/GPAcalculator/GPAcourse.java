package GPAcalculator;

public class GPAcourse {
	String name = "";
	double grade = 0.0;
	int credit = 0;
	double percent = 0.0;
	
	
	public double getPercent() {
		return percent;
	}


	public void setPercent(double percent) {
		if(percent <= 100 && percent >= 0) {
			this.percent = percent;
		}
		else {
			System.out.println("percent error");
		}
	}


	public GPAcourse(String name, double grade, int credit, double percent){
		this.name = name;
		if(grade >= 0.0 && grade <= 4.0) {
			this.grade = grade;
		}
		else {
			System.out.println("grade error");
		}
		if(credit >= 0) {
			this.credit = credit;
		}
		else {
			System.out.println("credit error");
		}
		if(percent <= 100.0 && percent >= 0.0) {
			this.percent = percent;
		}
		else {
			System.out.println("percent error");
		}
	}
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getGrade() {
		return grade;
	}
	public void setGrade(char grade) {
		if(grade >= 0.0 && grade <= 4.0) {
			this.grade = grade;
		}
		else {
			System.out.println("grade error");
		}
		
	}
	public double getCredit() {
		return credit;
	}
	public void setCredit(int credit) {
		if(credit >= 0) {
			this.credit = credit;
		}
		else {
			System.out.println("credit error");
		}
	}
	
	
	
	
	
	
	
	
	
	
}
