package abstraction;

public class Milkybar extends Chocolate{

			@Override
			public void flavour() {
				System.out.println("Vanilla");
			}
			
			@Override
			public void cost() {
				System.out.println("Rs.20");
			}
		public static void main(String[] args) {
			Chocolate chocolate = new Milkybar();
			chocolate.flavour();
			chocolate.cost();
		}
    
	}
