package EstructurasBasicasDeProgramacion;

import java.util.*;

public class EjercicioCondicionales3 {

	//Hacer un programa que determine si un año es bisiesto o no
	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		int año;
		
		System.out.println("Ingrese el numero de cualquier año");
		año=entrada.nextInt();
		
		if((año%4==0 && año%100!=0) || año%400==0) System.out.println("El año: " + año + " es bisiesto");
		else System.out.println("El año: " + año + " no es bisiesto");
		
		entrada.close();
	}
}
