package juego;

import java.awt.Image;
import javax.swing.ImageIcon;
import entorno.Entorno;

public class Fondo {
	public double x;
	public double y;
	private Image fondo;
	
	public Fondo(){
		x=400;
		y=302;
	    fondo=new ImageIcon(this.getClass().getResource("fondo.jpg")).getImage();
	}
	public void dibujar(Entorno entorno){
		
		entorno.dibujarImagen(fondo, x, y, 0, 1.1);
	}
}
