public class DemoTest  {

          public static void main ( String args[]){ 
	
		Seat s1 = new Seat ( 3,4,SeatType.PREMIUM, 550 ,true);
 		Screen ss = new Screen (" Screen number 1 " );
		Cinema c = new Cinema ( " Cinepax " , 4);
			
			//System.out.println(c.toString());
			//c.display();
			//c.displayDetail();
		CityCinema cinema  = new CityCinema("Lahore" , 2 ) ;
			//cinema.printSummary();
			c.displayDetail();
	 
}				
 }