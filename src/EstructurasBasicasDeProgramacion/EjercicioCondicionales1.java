package EstructurasBasicasDeProgramacion;

import java.util.*;

public class EjercicioCondicionales1 {

	//Hacer un programa que calcule las raices de una ecuacion cuadratica
	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		int a, b, c;
		double discriminante, x1, x2;
		
		System.out.println("Bienvenido al programa de calculo de raices cuadraticas");
		System.out.println("-----------------------------------------------------------------------");
		
		System.out.println("Intruzca el valor de a");
		a=entrada.nextInt();
		
		System.out.println("Introduzca el valor de b");
		b=entrada.nextInt();
		
		System.out.println("Introduzca el valor de c");
		c=entrada.nextInt();
		
		//Inicio de la logica del programa
		discriminante=Math.pow(b, 2)-(4*a*c);
		
		if(discriminante<0) System.out.println("Las raices de la ecuacion son complejas conjugadas");
		else {
			
			x1=(-b + Math.sqrt(discriminante))/(2*a);
			
			x2=(-b - Math.sqrt(discriminante))/(2*a);
			
			System.out.println("Las raices tienen como resultado");
			System.out.println("x1: " + x1);
			System.out.println("x2: " + x2);
		}
		
		entrada.close();
	}
}
