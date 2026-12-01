package lao;
//parameterized constructor
public class Constructor {

	int employeeId;
	String employeeRole;
	
	Constructor(int Id, String Role){
		employeeId=Id;
		employeeRole=Role;
	}
	public void A() {
		System.out.println("Employee ID : "+ employeeId + " and Employee Role : "+ employeeRole);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Constructor c = new Constructor(11, "Analyst");
    Constructor c1 = new Constructor(12, "Senior Analyst");
    c.A();
    c1.A();
    
	}

}
