public class Screen {
 	Seat seat;
	int rows;
 	private  String screenName;
        private static double price_recliner =1500;
	private   static double price_vip=1200;
	private   static double  price_reg=800;
	private   static double price_premium= 1000;
	
	Seat seats [][]  = new Seat [6][];
	
	Screen () {

	}

       Screen ( String screenName ){
	this.screenName = screenName;
		initializeSeats();
}
		            

  public String getScreen () { 

		return screenName;

}
	public Seat[][] getSeats(){
			return seats;
}

   public void initializeSeats() {
    int[] rowsLength = {10, 11, 12, 13, 14,15};
    seats = new Seat[rowsLength.length][];   
    for (int i = 1; i < rowsLength.length; i++) {
        seats[i] = new Seat[rowsLength[i]];  

		SeatType seat;
		  double price; 

        if (i < 2) {
                seat = SeatType.REGULAR; price = price_reg;
            } else if (i < 3) {
                seat = SeatType.PREMIUM; price = price_premium;
            } else if (i < rowsLength.length - 1) {
                seat = SeatType.VIP; price = price_vip;
            } else {
                seat = SeatType.RECLINER; price = price_recliner;
            }
        for (int j = 0; j < seats[i].length; j++) {
                        seats[i][j] = new Seat(i, j, seat, price, true);
        }
    }
}


 public  int getrowLength (int row) {
 
        return row;
}

 public int getRowCount(){
	
          return seats.length;
 	
}

      	public Seat getSeat(String seatID ) {

	 for ( int i = 1 ; i<seats.length;i++)
	for ( int j = 0; j<seats[i].length;j++)
	if (seats[i][j].getID().equals(seatID)){

		return seats[i][j];
}
     
		return null;

}

 public Seat getSeat(int row,int col){

	if (row>=0 && row <seats.length && col>=0 && col<seats.length)
{
	return seats[row][col];
 }

  return null;

}

 public int getTotalSeats(){

	int totalseats=0;
	for(int i =0;i<seats.length;i++)
	for (int j=0;j<seats[i].length;j++)
		totalseats+=seats[i].length;

        return totalseats;
}

	public int getTotalSeats(SeatType seat){

	int totalseats=0;
	for(int i =1;i<seats.length;i++)
	for (int j=0;j<seats[i].length;j++)
	if (seats[i][j].getSeat()==seat)
		totalseats+=seats[i].length;

        return totalseats;
}

 
  public int getAvailableSeatCount(){
	
	 int count = 0;
		for (int i=1;i<seats.length;i++)
		for (int j =0;j<seats[i].length;j++)
	
		if (seats[i][j].getAvailability())
		count++;
	return count;



} 
 
 public int getAvailableSeatCount(SeatType seat){
        	int seatcount=0;
	 for ( int i = 1 ; i<seats.length;i++)
	for ( int j = 0; j<seats[i].length;j++)
		if (seats[i][j].getSeat() == seat && seats[i][j].getAvailability())
		seatcount+=seats[i].length;

		return seatcount;
}

  public void setRowType(int row,SeatType seat ,double price){

		if (row>=0&&row<seats.length){
		for (int i = 1 ; i<seats[row].length;i++){
		Seat s = seats[row][i];

			s.setType(seat);
			s.setPrice(price);

	System.out.println ( " Row # " + (row+1) + "updated to " + seat + " At PKR " + price ) ;
} 

 }

}
				
 
 public boolean bookSeat(String seatID){
	 for ( int i = 1 ; i<seats.length;i++){
	for ( int j = 0; j<seats[i].length;j++){

	if (seats[i][j].getID().equals(seatID)){
		if (seats[i][j].getAvailability()){

		seats[i][j].book();
		return true ;
     } 
      	else {
		return false;
   }
  
         } 
 }
  
    } 
		System.out.println( " Seat is already booked ! " ) ;
   			return false; 

     }

    public boolean bookSeat(int row,int col) {
		
	       if ( seats[row][col].getAvailability()){
		   seats[row][col].book();
			return true;
          }
		else {
     			System.out.println( " Seat is already booked ! " ) ;
   			return false; 
		}
		
	}
	
  public boolean cancelSeat (String seatID){
		for ( int i = 1; i<seats.length;i++){
	for ( int j = 0; j<seats[i].length;j++){

	if (seats[i][j].getID().equals(seatID)){
		if (seats[i][j].isBooked()){

		seats[i][j].cancel();
		return true ;
 }
		else { 
		 
			return false;
		}
	}
	
	}
}

		System.out.println( " Seat is not booked yet ! " ) ;
   			return false; 

     }

   
      public boolean cancelSeat(int row,int col){
	
			 if ( seats[row][col].isBooked()){
		   seats[row][col].cancel();
			return true;
          }
		else {
     			System.out.println( " Seat is not booked yet ! " ) ;
   			return false; 
		}

   }

   public void checkBound ( int row,int col) { 
		
       
    if ( row< 0 || row> seats.length){ 
	  System.out.println  ( " Invalid row position" ) ;
}

     if ( col< 0 || col> seats[row].length){ 
	  System.out.println  ( " Invalid column position" ) ;
}

}
 
   public void checkRow(int row) { 
		 
              if ( row > 0 && row< seats.length) { 
		System.out.println  ( "Row " + row + "found." ) ;
}
   else { 
		System.out.println  ( " No such row found." ) ;
}

 }

public void displayLayout() {
    for (int i = 1; i < seats.length; i++) {
        System.out.print("Row " + (i + 1) + ": ");

        for (int j = 0; j < seats[i].length; j++) {
            SeatType type = seats[i][j].getSeat();

            if (type == SeatType.REGULAR) {
                System.out.print("[REGULAR]");
            } 
            else if (type == SeatType.PREMIUM) {
                System.out.print("[PREMIUM]");
            } 
            else if (type == SeatType.VIP) {
                System.out.print("[VIP]");
            } 
            else {
                System.out.print("[RECLINER]");
            }
        }

        System.out.println();     }
}

   public void displayDetailed() {
 		System.out.println ( " ---------------------------Detailed printing of seats ----------------------------\n\n\n");
 		for (int i = 1 ; i <seats.length;i++){
		for ( int j=0;j<seats[i].length;j++){
			System.out.println ( seats[i][j]);
} 
 
      }

 }

  }