package ofuscado;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class Cilindro implements Comparable<Cilindro>  {

	double volumen;
	static double radio;
	static double altura;
	
	
	public double getRadio() {
		return radio;
	}


	public void setRadio(double radio) {
		this.radio = radio;
	}


	public double getAltura() {
		return altura;
	}


	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	public double calcularArea() {
		double arealateral = (radio*2)*altura;
		double areabase = radio*radio;
        return arealateral + areabase;
    }
	
	public double calcularVolumen(double volumen) {
		volumen = (radio*radio)*altura;
		return volumen;
	}
	
	public static void solicitarValores() {
		Scanner tec = new Scanner(System.in);
		System.out.println("Introduce el radio del cilindro:");
		try {
			radio = tec.nextDouble();
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Introduce la altura del cilindro:");
		try {
			altura = tec.nextDouble();
		} catch (Exception e) {
			e.printStackTrace();
		}
      
    }
	
	public void imprimirVolumen() {
        System.out.println("El volumen del cilindro es: " + volumen);
    }
	
	public void imprimirArea() {
        System.out.println("El area del cilindro es: " + calcularArea());
    }



	@Override
	public int compareTo(Cilindro o) {
		return compare(this.volumen, o.volumen);
	}


	private int compare(double volumen, double volumen2) {
		return 0;
	}

}
