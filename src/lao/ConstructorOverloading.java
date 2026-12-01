package lao;

public class ConstructorOverloading {

	String employeeRole;
	
	ConstructorOverloading(){
		System.out.println("Print Employee details");
	}
	
	ConstructorOverloading(String role){
		employeeRole = role;
		System.out.println("Employee Role : " + employeeRole);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    ConstructorOverloading c = new ConstructorOverloading();
    ConstructorOverloading c1 = new ConstructorOverloading("Manager");
    }

}
