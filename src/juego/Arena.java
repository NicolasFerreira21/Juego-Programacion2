package juego;

import java.awt.Rectangle;
import javax.swing.ImageIcon;
import entorno.Entorno;
import java.awt.Image;

public class Arena {
	private double x;
	private double y;
	private double escala;
	private Image imagen;
	
	public Arena(Entorno entorno){
		x=(Math.random()*(entorno.ancho()-200));
		y=(Math.random()*(entorno.alto()));
		escala=(Math.random()*(1-1.5)+1.5);
		imagen = new ImageIcon(this.getClass().getResource("arena.png")).getImage();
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
	public Rectangle getBounds(){
		return new Rectangle ((int) (x-((115*escala)/2)), (int) (y-((195*escala)/2)), (int)(115*escala),(int)(195*escala));
	}

}
