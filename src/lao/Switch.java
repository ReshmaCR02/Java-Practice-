package lao;

public class Switch {

	String animal = "Lion";
	public void animalOrNot() {
		switch(animal) {
		case "Tiger" :
			System.out.println("Animal1");
			break;
		case "Elephant" :
			System.out.println("Animal2");
			break;
		case "Lion" :
			System.out.println("Animal3");
			break;
			default:
				System.out.println(animal + " is not a Animal");
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Switch switch1 = new Switch();
    switch1.animalOrNot();
	}

}
