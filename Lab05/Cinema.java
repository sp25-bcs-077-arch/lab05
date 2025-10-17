public class Cinema  {
	
		Screen[] screens = new Screen[2];
		String screenName ;
			
		public Cinema ( String screenName,int n) {
	
			this.screenName = screenName;
			this.screens = new Screen[n];
			
			for ( int i =0;i<screens.length;i++)
				screens[i] = new Screen( "Screen#" + (i+1)) ;
    }
   
     public Screen findScreenbyName( String name) {

			for ( int i =0;i<screens.length;i++){
			if (screens[i].getScreen().equals(screenName)){
			return screens[i];
	}
			

}
    return null;
		}

      public String getCinemaName(){
		return screenName;
	}
		public Screen[] getScreen(){
			return screens;
}

      public Screen findScreenbyIndex ( int index) {
		
		if (index>=0){
		return screens[index];
	}
return null;

}

public boolean bookScreen(String screenName,int row,int col){ 
		 for ( int i = 0 ; i < screens.length;i++){
			if ( screens[i].getScreen().equals(screenName)){
				screens[i].bookSeat(row,col);
				return true;
}

 }
  return false;

}

 public boolean cancelScreen ( String screenName,int row,int col) { 
		for ( int i = 0 ; i < screens.length;i++){
			if ( screens[i].getScreen().equals(screenName)){
				screens[i].cancelSeat(row,col);
					return true;
	}
}
		return false;

	}

		public int totalSeats(){

			int total = 0;
			for ( int i = 0 ; i< screens.length;i++){

			total+= screens[i].getTotalSeats();
				
	}
		return total;
}	

		public int getAvailableSeats(){

			int availableSeats=0;
		  for ( int i = 0 ; i< screens.length;i++){

			availableSeats+= screens[i].getAvailableSeatCount();
			
		}
			return availableSeats;
}
		public int  totalSeats(SeatType seat ){

				int total=0;
			  for ( int i = 0 ; i< screens.length;i++){

			total+= screens[i].getTotalSeats(seat);
}

			return total;
	
		}

		public int getAvailableSeats(SeatType seat ) {


			int availableSeatsbyType=0;
				int availableSeats=0;
		  for ( int i = 0 ; i< screens.length;i++){

			availableSeats+= screens[i].getAvailableSeatCount(seat);
			
		}
			return availableSeatsbyType;

			}

	
			public void display(){
			for ( int i = 0 ; i< screens.length;i++){
				System.out.println ( " " + screens[i].getScreen());	
			      screens[i].displayLayout();
	}
}

			
				public void displayDetail(){
			for ( int i = 0 ; i< screens.length;i++){
				System.out.println ( " " + screens[i].getScreen());	
			      screens[i].displayDetailed();
	}

		

 }

		public String toString() {
			
   			return String.format( "Cinema : %s ----- Screens : %d ----- Total Seats : %d ----- Available Seats : %d ------" , screenName,screens.length,totalSeats(),getAvailableSeats() )		;
		}  

}