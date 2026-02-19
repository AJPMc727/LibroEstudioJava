package EstructurasBasicasDeProgramacion;

import java.util.*;

public class EjercicioBucleWhile2 {

	//Escribe un programa que calcule los primeros n numeros de Fibonacci. Los numeros de Fibonacci comienzan entre 0 y 1,  y cada
	//termino siguiente es la suma de los anteriores: 0, 1, 2, 3, 5, 8, 13, 21,...
	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		int siguiente=0, n=0,  n1=0, n2=1, lim;
		
		System.out.println("Escribe el limite de la serie de");
		lim=entrada.nextInt();
		
		while(n<lim) {
			
			System.out.print(n1 + (n < lim-1 ? ", " : ""));
			
			siguiente=n1+n2;
			n1=n2;
			n2=siguiente ;
			
			n++;
		}
		
		entrada.close();
	}
}
