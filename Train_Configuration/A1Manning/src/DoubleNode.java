

/**
 * This class uses generics that's being used in a doubly linked list
 * It should store the TrainCar's data along with references to
 * the next and previous nodes in the linked list
 * @param <T> the type or element of the data that's stored in the node
 */
public class DoubleNode<T> {

	
	private DoubleNode<T> next; // Refers to the next node in the list
	private DoubleNode<T> prev; // Refers to the previous node in the list
	private T data; // data stored in the node in this case should be the TrainCar data
	
	/**
	 * This method should be the constructor method for the DoubleNode class 
	 * with its appropriate variables
	 * @param data
	 */
	public DoubleNode(T data) {
	  this.data = data;
	  this.next = null;
	  this.prev = null;
	}
	
	/**
	 * getter method for T
	 * @return data 
	 */
	public T getData() {
		return data;
	}
	
	/**
	 * setter method for T
	 * @param data
	 */
	public void setData(T data) {
		this.data = data;
	}

	/**
	 * Getter method for the next node in the list
	 * @return next node
	 */
	public DoubleNode<T> getNext() {
		return next;
	}
	
	/**
	 * Setter method for the next node in the list 
	 * @param next node
	 */
	public void setNext(DoubleNode<T> next) {
		this.next = next;
	}
	
	/**
	 * Getter method for the previous node in the list
	 * @return previous node
	 */
	public DoubleNode<T> getPrev() {
		return prev;
	}
	
	/**
	 * Setter method for the previous node in the list
	 * @param prev
	 */
	public void setPrev(DoubleNode<T> prev) {
		this.prev = prev;
	}
	
	/**
	 * A to string method that returns a representation of the node's data in single quotes
	 */
	public String toString() {
		return ("'" + data + "'");
	}
}
