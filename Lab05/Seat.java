public class Seat {
		
	String  seatID;
	SeatType seat;
	boolean isAvailable,booked,cancel;
	double price;

  public Seat () {
	}

  public Seat ( int row , int col ,  SeatType seat , double price , boolean isAvailable) {
	seatID = String.format ( " Row %d- Seat %03d " , row,col);
	this.seat = seat;
	this.price = price;
	this.isAvailable = isAvailable    ;

}
 public String getID(){
	return seatID;
}
    
public String toString () {
	
	return String.format  ( "  Seat Number : %s \n  Seat Type :   %s \n  Seat Price :  %.2f \n   Seat Availablity :  %b \n " , seatID,seat,price,isAvailable);

}

 public SeatType getSeat () {
	return seat;
}
	
public void setType(SeatType seat){
	seat = seat;
}
	

public void setPrice(double price){
	price = price;
}
	 
 public void book(){ 
	booked = true;
}

public void cancel(){
	cancel = false;
}

 public double getPrice () {
	return price ;
}

 public boolean getAvailability () {
	return isAvailable;
}
 
 public boolean isBooked(){
	return true;
}

public boolean isCancelled(){
	return false;
}


}	