package juego;
import java.awt.Rectangle;


public class Intercepta {
	
		    protected int x;
		    protected int y;


		    public Intercepta() {
		    	x = y = 0 ;
		       
		    }
		    
		    public static boolean chocan(Rectangle r1,Rectangle r2){
		    if(r1.intersects(r2)){
		    	return true;
		    	}
			return false;
		   }
}

