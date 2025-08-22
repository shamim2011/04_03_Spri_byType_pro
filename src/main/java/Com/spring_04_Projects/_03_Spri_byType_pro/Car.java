package Com.spring_04_Projects._03_Spri_byType_pro;

public class Car {
	Engine eng;

	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Car(Engine eng) {
		super();
		this.eng = eng;
	}

	public Engine getEng() {
		return eng;
	}

	public void setEng(Engine eng) {
		this.eng = eng;
	}

	@Override
	public String toString() {
		return "Car [eng=" + eng + "]";
	}
	
	
	
//	Employee emp;
//
//	public Car() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public Car(Employee emp) {
//		super();
//		this.emp = emp;
//	}
//
//	public Employee getEmp() {
//		return emp;
//	}
//
//	public void setEmp(Employee emp) {
//		this.emp = emp;
//	}
//
//	@Override
//	public String toString() {
//		return "Car [emp=" + emp + "]";
//	}
	
}
