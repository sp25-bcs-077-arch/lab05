public class CityCinema { 
	
	String cityname;
	Cinema [] cinemas;
	int size;
	
		public CityCinema ( String cityname,int n ) { 
				int size = 0;
			this.cityname = cityname;
			cinemas = new Cinema[4];
				for ( int i = 0 ; i< cinemas.length;i++){
				   cinemas[i] = new Cinema ( "Cinema # " + (i+1) , 3 );
					size++;
	}		
	
	}
	
	

		public Cinema  findCinema ( String screenName){

			for ( int i = 0 ; i < cinemas.length;i++) { 

				if ( cinemas[i]. getCinemaName().equals(cityname)){
					return cinemas[i];
		}

	}
 		return null;

} 
 
          public boolean bookCinemaSeat(String cityname,int row,int col){
			for ( int i = 0 ; i<cinemas.length;i++){

				if (cinemas[i].getCinemaName().equals(cityname)){

				 cinemas[i].bookScreen( cityname,row, col);
					return true;

	}

	}
		return false;

}


		
          public boolean CancelCinemaSeat(String cityname,int row,int col){
			for ( int i = 0 ; i<cinemas.length;i++){

				if (cinemas[i].getCinemaName().equals(cityname)){

				 cinemas[i].cancelScreen( cityname,row, col);
					return true;
		}

			}
				return false;
	
		}

   		public String findFirstVip (  ) {

			for ( int i =0;i<cinemas.length;i++){
				Cinema c = cinemas[i];
				Screen [] screens = c.getScreen();
				for (int j = 0;j<c.screens.length;j++){
						Screen s= screens[j];
				Seat[][] seats   = s.getSeats();			
			for (int r = 0 ; r<seats.length;r++){
				for ( int k=0;k<seats[r].length;k++){
				Seat seat= seats[r][k];
				
				if (seat.getSeat()==SeatType.VIP && seat.getAvailability()){
				return  String.format ( " %s --- %s--- Seat %d-%03d (%s,%.2f PKR) " , c.getCinemaName(),c.getScreen(),seat.getSeat(),seat.getPrice());
			}
	}
		}

	}
		}
			return String.format( " No Such Seat Available!");

		}

			public void printSummary () { 

				System.out.println ( " City " + cityname);
				System.out.println  ( "Cinema name :" + cinemas[3].getCinemaName());
				System.out.println  ( " Screen name :" + cinemas[3].getScreen());
				System.out.println  ( " Total Seats :" + cinemas[3]. totalSeats());
				System.out.println  ( " Available Seats:"  + cinemas[3].getAvailableSeats());
				System.out.println ( " Available Seats by Type :"+ cinemas[4].getAvailableSeats(SeatType.VIP));
	
				 	System.out.println ( "\n\n--------------------- Cinema Details--------------------\n\n");
				for (int i = 0 ; i < cinemas.length;i++){
					System.out.println ( cinemas[i]);

		}

		}
  
			

}