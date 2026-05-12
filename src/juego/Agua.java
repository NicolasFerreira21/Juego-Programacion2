package juego;

import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;
import entorno.Entorno;

public class Agua {
	
		private double x;
		private double y;
		private double escala;
		private Image imagen;
		
		public Agua(){
			x=Math.random()*(250-500)+500;
			y=Math.random()*(0-600)+600;
			escala=(Math.random()*(0.7-1)+1);
			imagen = new ImageIcon(this.getClass().getResource("agua.png")).getImage();
		}
		public void dibujarse(Entorno entorno){
			entorno.dibujarImagen(imagen, x, y, 0, escala);
		}
		public double getX(){
			return x;
		}
		public double getY(){
			return y;
		}
		public Rectangle getBounds() {
				return new Rectangle ((int) (x-((250*escala)/2)), (int)(y-((180*escala)/2)),(int)(250*escala),(int)(180*escala));
		}

}
