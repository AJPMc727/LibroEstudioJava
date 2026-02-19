package EstructurasBasicasDeProgramacion;

import java.util.*;

public class EjercicioBucleWhile1 {

	//Escribir un programa que dado a un numero entero positivo n, calcule la suma de la siguiente serie: 1 + 1/2 + 1/3 + 1/4 + 1/n
	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		double sum=0, n=1, num=0;
		
		System.out.println("Escribe un numero entero positivo");
		num=entrada.nextDouble();
		
		while(n<=num) {
			
			sum=sum+(1/n);
			
			n++;
		}
		
		System.out.printf("La suma de los numeros divididos es: " + "%.2f", sum);
		entrada.close();
	}	
}
