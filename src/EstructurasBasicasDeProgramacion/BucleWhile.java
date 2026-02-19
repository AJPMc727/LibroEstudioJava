package EstructurasBasicasDeProgramacion;

import java.util.*;

public class BucleWhile {

	public static void main(String[] args) {
		
		Scanner entrada=new Scanner(System.in);
		
		int num, com, pot=0, sum=0;
		
		System.out.println("Introduce un numero");
		num=entrada.nextInt();
		
		com=num;
		
		/*while(num!=0) {
			
			num=num/10;
			pot++;
		}
		
		num=com;
		*/
		
		pot=(int)Math.log10(num)+1;
		
		while(num!=0) {
			
			sum=sum + (int)Math.pow((num%10), pot);
			num=num/10;
		}

		if(sum==com || sum==0) System.out.println("El numero ingresado es un numero Amstrong");
		else System.out.println("El numero ingresado no es un numero Amstrong");
		
		entrada.close();
	}
}
