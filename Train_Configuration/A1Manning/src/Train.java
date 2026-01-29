/**
 * This class shows a train as a doubly linked list of train cars
 * So it should print out sets of 2 train car data
 * Those two train cars are the locomotive and caboose cars
 */
public class Train {
	
	// Student code goes here.
	private DoubleNode<TrainCar> locomotive; //1st car data
	private DoubleNode<TrainCar> caboose; //2nd car data
	
	/**
	 * Constructor method for Train
	 */
	public Train() {
		this.locomotive = null;
		this.caboose = null;
	}
	/**
	 * this boolean method is going to add a TrainCar to a Train following
	 * a specific set of rules imposed on it
	 * @param newCar
	 * @return
	 */
	public boolean addCar(DoubleNode<TrainCar> newCar) {
		
		TrainCar newTrainCar = newCar.getData(); // Calling on the TrainCar class and its rules
		
		if(locomotive == null) { // an if statement use to set the cars as locomotive and caboose if the train is empty
			locomotive = newCar;
			caboose = newCar;
			return true;
		}
		
		TrainCar oldCaboose = caboose.getData(); // calling on the getData from DoubleNode class
		
		if(newTrainCar.getColor().equals(oldCaboose.getColor()) || 
				newTrainCar.getNumber() == oldCaboose.getNumber()) { // if statement to check for matching color and number of a caboose  
			
			caboose.setNext(newCar);
			newCar.setPrev(caboose);
			caboose = newCar;
			
			return true;
		}
		
		DoubleNode<TrainCar> current = caboose; // This will make the caboose car the starting point to find an insertion point
		
		while(current.getPrev() != null) { //
			DoubleNode<TrainCar> prev = current.getPrev();
			DoubleNode<TrainCar> next = current;
			
			TrainCar prevCar = prev.getData();
			TrainCar nextCar = next.getData();
			
			if ((newTrainCar.getColor().equals(prevCar.getColor()) ||
		             newTrainCar.getNumber() == prevCar.getNumber()) &&
		            (newTrainCar.getColor().equals(nextCar.getColor()) ||
		             newTrainCar.getNumber() == nextCar.getNumber())) { // if statement to check if the new car can fit between the previous and next nodes based on the car's color and number
				
				prev.setNext(newCar); //Link the previous car to the new car
				newCar.setPrev(prev); //Link the new car back to the previous car
				newCar.setNext(next); //Link the next car to the next car
				next.setPrev(newCar); //Link the new car back to the next car
				return true;
			}
			
				current = prev;
			}
		
			return false; // this will only happen if the if and while loops do not return true
		}
		
	
	/**
	 * This method prints out the contents of the Train in more detail.
	 */
	public void printDetailedTrain() {
		
		DoubleNode<TrainCar> current = locomotive;
		
		System.out.println("*******************************");
		System.out.println("Locomotive: " + locomotive.getData());
		System.out.println("Caboose: " + caboose.getData());
		System.out.println("*=*=*=*=*=*=*=*=*");
		
		// Traverse through the Train, e.g. traverse through the doubly linked list
		while (current != null) {
		
			
			String str;
			
			// Print previous element if it exists.
			if (current.getPrev() != null) {
				
				str = current.getPrev() + " >> ";
				
			} //end if
			
			// Print something informative if it does not exist
			else {
				
				str = "N/A >> ";
				
			} //end else			
			
			// Print actual element value.
			str += "'" + current.getData() + "' >> ";
			
			// Print next element if it exists.
			if (current.getNext() != null) {
				
				str += current.getNext();
				
			} //end if 
			
			// Print something informative if it does not exist
			else {
				
				str += "N/A";
				
			} //end else
		
			System.out.println(str);
			current = current.getNext();
			
		} //end while
		
		System.out.println("*******************************");
		
	} //end printDetailedTrain
	
	/**
	 * This method prints out the contents of the Train.
	 */
	public void printTrain() {
		
		DoubleNode<TrainCar> current = locomotive;

		String mainStr = "";
		int count = 0;
		
		// Traverse through the Train, e.g. traverse through the doubly linked list
		while (current != null) {

			if (count > 0) {
				
				mainStr += ",  ";
				
			} //end if
			
			mainStr += current.toString();
			current = current.getNext();
			count++;
			
		} //end while		
		
		System.out.println("Main train cars:");
		System.out.println("======================");
		System.out.println(mainStr);
		
		
	} //end printTrain
	
} //end Train (class)