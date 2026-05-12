package juego;

import entorno.Entorno;
import juego.Pelotita;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Flecha {
	private double x;
	private double y;
	private static double angulo;
	private double escala;
	private Image imagen;
	
	public Flecha(double ang){
		x = Pelotita.getX();
		y = Pelotita.getY();
		angulo= ang;
		escala=0.5;
		imagen = new ImageIcon(this.getClass().getResource("flecha.png")).getImage();
	}
	public void dibujarse(Entorno entorno){
		entorno.dibujarImagen(this.imagen, this.x, this.y, angulo, this.escala);	
	}
	public void Desaparecer(){
		this.escala=0;
	}
	public static double getAngulo(){
		return angulo;
	}
	public static void setAngulo(double b) {
		angulo=b;
	}
}
