
public class Dog extends Animal {

	private String name;
	
	public Dog(String name,String ration, String color, int weight) {
		super(ration, color, weight);
		this.name = name;
		// TODO Auto-generated constructor stub
	}


	
	
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	@Override
	public void getVoice() {
		// TODO Auto-generated method stub
		System.out.println("Woof Woof");

	}

	@Override
	public void eat() {
		// TODO Auto-generated method stub
		super.eat();
	}

	@Override
	public void sleep() {
		// TODO Auto-generated method stub
		super.sleep();
	}




	@Override
	public String toString() {
		return "Dog name = " + name  + super.toString();
	}




	
	
	
	
	
	

}
