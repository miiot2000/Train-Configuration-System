
/**
 * This class contains the data of a single car of a train
 * So it will include its attributes such as train number and color 
 * to identify it
 */
public class TrainCar {

	
	private int number; //stores the train number
	private String color; //stores the color of the train
	
	/**
	 * Constructor method for the TrainCar
	 * @param number
	 * @param color
	 */
	public TrainCar(int number, String color) {
		this.number = number;
		this.color = color;
	}
	
	/**
	 * Getter method for train's number
	 * @return int of train's number
	 */
	public int getNumber() {
		return number;
	}
	
	/**
	 * Setter method for train's number
	 * @param int number of train
	 */
	public void setNumber(int number) {
		this.number = number;
	}
	
	/**
	 * Getter method for train's color
	 * @return string of a train's color
	 */
	public String getColor() {
		return color;
	}
	
	/**
	 * Setter method for train's color
	 * @param color of train
	 */
	public void setColor(String color) {
		this.color = color;
	}
	
	/**
	 * A toString method that returns the format of how the program 
	 * prints the txt file's data using <> signs
	 */
	public String toString() {
		return "<" + color + ", " + number + ">";
	}
}
