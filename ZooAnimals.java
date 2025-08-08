abstract class Animal{
	private String name;
	private int health;
	
	public Animal(String name) {
		this.name=name;
		this.health=100;
	}
	public String getName() {
		return name;
	}
	public int getHealth() {
		return health;
	}
	public void eat() {
		System.out.println(name+" can eats");
	}
	public void sleep() {
		System.out.println(name+" can sleep");
	}
	public void health(int number) {
		System.out.println(health-number + " is the health\n");
	}
	public abstract void makeSound();
}

class Lion extends Animal{
	public Lion(String name) {
		super(name);
	}
	public void makeSound() {
		System.out.println(getName()+" makes aggressive noise");
	}
}

class Monkey extends Animal{
	public Monkey(String name) {
		super(name);
	}
	public void makeSound() {
		System.out.println(getName()+" makes distrubaning noise");
	}
}

class Elephant extends Animal{
	public Elephant(String name) {
		super(name);
	}
	public void makeSound() {
		System.out.println(getName()+" makes louder noise");
	}
}

public class ZooAnimals {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal lion=new Lion("lion");
		Animal monkey=new Monkey("monkey");
		Animal elephant=new Elephant("elephant");
		
		Animal [] zoo= {lion,monkey,elephant};
		for(Animal i:zoo) {
			i.eat();
			i.sleep();
			i.makeSound();
			i.health(7);
		}
	}
}
