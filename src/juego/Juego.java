package juego;

import java.awt.Color;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego{

	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
	// Variables y métodos propios de cada grupo
	private Fondo fondo;
	private Pelotita pelotita; 
	private Flecha flecha;
	private Hoyo hoyo;
	private Arena[] Arenas;
	private Agua[] Agua;
	private BarraDePotencia barra;
	private Green green;
	private double tiempo;
	private int count;
	private int interruptor1;
	private int interruptor2;
	private int fin;
	private double vel;
	private int golpes;
	private int golpesTot;
	private int nivel;
	private double px;
	private double py;
	private int hx;
	private int hy;
	AudioInputStream audioIn;
	Clip clip;
	
	Juego(){
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Prueba del entorno", 800, 590);
		
		// Inicializar lo que haga falta para el juego
		px=Math.random()*(20-80)+80;
		py=Math.random()*(20-580)+580;
		hx=(int)(Math.random()*(720-780)+780);
		hy=(int)(Math.random()*(20-580)+580);
		pelotita = new Pelotita(px, py);
		hoyo = new Hoyo(hx, hy);
		green = new Green();
		
		Agua = new Agua[2];
		for (int j=0; j<Agua.length; j++)
			Agua[j]=new Agua();
		
		Arenas= new Arena[(int)(Math.random()*(1-4)+4)];
		for (int i=0; i<Arenas.length; i++)
			Arenas[i]=new Arena(entorno);

		fondo = new Fondo();
		// Inicia el juego!
		this.entorno.iniciar();
		tiempo=0.00;
		vel=0;
		count=0;
		interruptor2=1;
		fin=501;
		golpes=0;
		golpesTot=0;
		nivel=1;
	}
	
	void moverFlecha(Entorno entorno) {
		double dx= 0.01;
		if (entorno.estaPresionada(entorno.TECLA_DERECHA)){
			if (Flecha.getAngulo()>=2*Math.PI){
				Flecha.setAngulo(0);
				}
			Flecha.setAngulo(Flecha.getAngulo() + dx);
			}
		else if (entorno.estaPresionada(entorno.TECLA_IZQUIERDA)){
			if (Flecha.getAngulo()<=0){
				Flecha.setAngulo(2*Math.PI);
				}
			Flecha.setAngulo(Flecha.getAngulo() - dx);
			}
	}
	void desacelerar(double a) {
		if (Pelotita.getAceleracionX()>0)
			Pelotita.setAceleracionX(a/2.3);
		if (Pelotita.getAceleracionY()>0)
			Pelotita.setAceleracionY(a/2.3);
		if (Pelotita.getAceleracionX()<0)
			Pelotita.setAceleracionX(a/-2.3);
		if (Pelotita.getAceleracionY()<0)
			Pelotita.setAceleracionY(a/-2.3);
	}
	void desacelerar2(double a) {
		if (Pelotita.getAceleracionX()>0)
			Pelotita.setAceleracionX(a/3);
		if (Pelotita.getAceleracionY()>0)
			Pelotita.setAceleracionY(a/3);
		if (Pelotita.getAceleracionX()<0)
			Pelotita.setAceleracionX(a/-3);
		if (Pelotita.getAceleracionY()<0)
			Pelotita.setAceleracionY(a/-3);
	}
	void desacelerarXarena(double a) {
		if (Pelotita.getAceleracionX()>0)
			Pelotita.setAceleracionX(a/2);
		if (Pelotita.getAceleracionY()>0)
			Pelotita.setAceleracionY(a/2);
		if (Pelotita.getAceleracionX()<0)
			Pelotita.setAceleracionX(a/(-2));
		if (Pelotita.getAceleracionY()<0)
			Pelotita.setAceleracionY(a/(-2));
	}
	void Reproducir(String f) {
		try {
			clip = AudioSystem.getClip();
			File b = new File(f);
			audioIn = AudioSystem.getAudioInputStream(b);
			clip.open(audioIn);
		}
		catch (Exception  e) {
			e.printStackTrace();
		} 
		clip.start();
	}
	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick(){
		// Procesamiento de un instante de tiempo
		// ...
		tiempo+=0.01;
		fondo.dibujar(this.entorno);
		green.dibujarse(this.entorno);

		for (int i=0; i<Arenas.length; i++){
			Arenas[i].dibujarse(entorno);
			if (Intercepta.chocan(pelotita.getBounds(),Arenas[i].getBounds())){
				desacelerarXarena(vel);
			}
		}
		for (int j=0; j<Agua.length; j++) {
			Agua[j].dibujarse(entorno);
			if (Intercepta.chocan(pelotita.getBounds(), Agua[j].getBounds())) {
				Reproducir("C:\\Users\\Nicol\\eclipse-workspace\\Juego\\Agua.wav");
				if (Pelotita.getX()<Agua[j].getX())
					px =Pelotita.getX()-20;
				else
					px= Pelotita.getX()+20;
				if (Pelotita.getY()<Agua[j].getY())
					py= Pelotita.getY()-20;
				else 
					py= Pelotita.getY()+20;
				pelotita= new Pelotita(px, py);

			golpes+=1;
			count=0;
			
			}
		}
		if (Intercepta.chocan(pelotita.getBounds(), hoyo.getBounds()) && Pelotita.getAceleracionX()<3 && Pelotita.getAceleracionX()>-3) {
			interruptor2-=1;
			Pelotita.setX(Hoyo.getX());
			Pelotita.setY(Hoyo.getY());
			pelotita.Reducir();
			fin-=1;
		}
		if (interruptor2==0){
			Reproducir("C:\\Users\\Nicol\\eclipse-workspace\\Juego\\Hoyo.wav");
		}
		if (entorno.estaPresionada(entorno.TECLA_ESPACIO) && count==-1){
			interruptor1=1;
			if (vel>-1 && vel<12)
				vel+=0.1;
			barra = new BarraDePotencia();
			barra.Dibujarse(this.entorno, vel);
		}
		if(interruptor1>0 && !entorno.estaPresionada(entorno.TECLA_ESPACIO)){
			Reproducir("C:\\Users\\Nicol\\eclipse-workspace\\Juego\\Golpe.wav");
			Pelotita.setAceleracionX(vel);
			Pelotita.setAceleracionY(vel);
			Pelotita.setAnguloTiro(Flecha.getAngulo());
			golpes+=1;
			count=120;
			interruptor1=0;
		}		
		if (count==0){
			vel=0;
			flecha= new Flecha(Flecha.getAngulo()); 
			count-=1;
		}
		if (count>60 && count<=120){
			flecha.Desaparecer();
			pelotita.Tiro(this.entorno);
			count-=1;
		}
		if (count>25 && count<=60){
			desacelerar(vel);
			pelotita.Tiro(this.entorno);
			count-=1;
		}
		if (count>0 && count<=25) {
			desacelerar2(vel);
			pelotita.Tiro(this.entorno);
			count-=1;
		}
		hoyo.dibujarse(this.entorno);
		flecha.dibujarse(this.entorno);
		pelotita.dibujarse(this.entorno);
		moverFlecha(this.entorno);
				
		entorno.cambiarFont("AR CENA", 20, Color.RED);
		entorno.escribirTexto("Tiempo: " + (int)tiempo, 30, 50 );
		entorno.escribirTexto("Golpes: "+ golpes, 30, 80);
		entorno.escribirTexto("Nivel: "+ nivel, 30, 110);
		
		if (fin>0 && fin<=500) {
			fondo.dibujar(this.entorno);
			entorno.cambiarFont("AR CENA", 80, Color.RED);
			entorno.escribirTexto("¡¡GANASTE!!", 220, 100);
			entorno.escribirTexto("GOLPES: "+ golpes, 250, 200);
			entorno.cambiarFont("AR CENA", 30, Color.RED);
			if (nivel>=2) {
			entorno.escribirTexto("GOLPES TOTALES: "+ (golpesTot+golpes), 250, 300);
			entorno.escribirTexto("NIVEL: "+ nivel, 250, 340);
			entorno.escribirTexto("PROMEDIO: "+ (golpesTot+golpes)/nivel +" Golpes por nivel", 250 , 380);	
			}
			entorno.escribirTexto("Para salir presiona Q", 260, 420);
			entorno.escribirTexto("El juego continuara en: " + (int)(fin/100), 260, 460) ;
			if (entorno.sePresiono('q')) 
				System.exit(0);
		}
		if (fin==0) {
			px=Math.random()*(20-80)+80;
			py=Math.random()*(20-580)+580;
			hx=(int)(Math.random()*(720-780)+780);
			hy=(int)(Math.random()*(20-580)+580);
			pelotita = new Pelotita(px, py);
			hoyo = new Hoyo(hx, hy);
			green = new Green();
			if (nivel>3)
				Agua = new Agua[(int)(Math.random()*(2-4)+4)];
			else 
				Agua = new Agua[1];
			for (int j=0; j<Agua.length; j++)
				Agua[j]=new Agua();
			
			Arenas= new Arena[(int)(Math.random()*(1-4)+4)];
				for (int i=0; i<Arenas.length; i++){
					Arenas[i]=new Arena(this.entorno);
			}
			golpesTot+=golpes;
			nivel+=1;
			tiempo=0.00;
			vel=0;
			count=0;
			interruptor2=1;
			fin=501;
			golpes=0;
		}
	}
	@SuppressWarnings("unused")
	public static void main(String[] args){
		Juego juego = new Juego();
	}
}
