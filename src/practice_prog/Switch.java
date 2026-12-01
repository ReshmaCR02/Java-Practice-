package practice_prog;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int day =1;
    switch(day) {
    case 1:
    System.out.println("Monday");
    break;
    case 2:
    System.out.println("Tuesday");
    break;
    case 3:
    System.out.println("Wednesday");
    break;
    default:
    System.out.println("out");
	}
	}
}

/*int day = 2;
String dayType = switch(day);
case 1,2,3 -> "Working day";
case 4,5 -> "Holiday";
default -> "Invalid";
}
System.out.println("dayType);
}*/