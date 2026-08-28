
public class Veterinarian {

	private String name;

	public Veterinarian(String name) {
		super();
		this.name = name;
	}

	public void treatment(Animal animal) {
		
		if(animal instanceof Cat) {
			Cat cat = (Cat) animal;
			System.out.println("Ветеринар "+this.name+" лечит кошку по кличке "+cat.getName());
		}else if(animal instanceof Dog){
			Dog dog = (Dog) animal;
			System.out.println("Ветеринар "+this.name+" лечит собаку по кличке "+dog.getName());
		}else {
			System.out.println("Ветеринар "+this.name+" лечит неизвестное животное");
		}
		
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	
	@Override
	public String toString() {
		return "Veterinarian [name=" + name + "]";
	}
	
	
	
	
	
}
