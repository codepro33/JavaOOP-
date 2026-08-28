
public class Animal {

	private String ration;
	private String color;
	private int weight;
	
	
	
	public Animal(String ration, String color, int weight) {
		super();
		this.ration = ration;
		this.color = color;
		this.weight = weight;
	}
	
	public String getRation() {
		return ration;
	}
	public void setRation(String ration) {
		this.ration = ration;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	
	public void getVoice() {
		// TODO Auto-generated method stub
		System.out.println("Voice of animal");
	}
	
	@Override
	public String toString() {
		return " [ration=" + ration + ", color=" + color + ", weight=" + weight + "]";
	}
	
	
   public void eat() {  
	   System.out.println("eating " + ration + " ....");
   }
   
   public void sleep() {  
	   System.out.println("zzz...");
   }

}
