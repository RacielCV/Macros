import java.util.Scanner;
class macros {
public static void main(String[] args)
	{
		double BMR;
		double caltot;
		Scanner sc=new Scanner(System.in);
		System.out.println("1g de proteína = 4 calorías");	
		System.out.println("1g de carbohidratos = 4 calorías");	
		System.out.println("1g de grasas = 9 calorías");
		System.out.println();

		System.out.println("¿Que edad tienes? (años)");
		int edad=sc.nextInt();

		System.out.println("¿Eres hombre o mujer? (h/m)");
		String genero=sc.next();
		
		System.out.println("¿Cuanto mides?(cm)");
		int altura=sc.nextInt();
		
		System.out.println("¿Cuanto pesas?(kg)");
		int peso=sc.nextInt();
		
		System.out.println("Ser activo se considera hacer actividad 5 veces por semana");
		System.out.println("¿Eres activo o sedentario?(a/s)");
		String actividad=sc.next();
		

		System.out.println("¿Quieres bajar, subir o mantenerte en tu peso?");
		String kindof=sc.next();


		if(genero.equals("h"))
		{
			BMR=(10*peso)+(6.25*altura)-(5*edad)+5;
			if(actividad.equals("a"))
			{
				if(kindof.equals("b")) 
				{	
					caltot=(BMR*1.6)-300;
				}
				else if(kindof.equals("s"))
				{
					caltot=BMR*1.6+300;
				}
				else
				{
					caltot=BMR*1.6;
				}
			}
			else
			{
				caltot=BMR*1.3;	
			}

			System.out.println("Necesitas: "+caltot+"cal diarias");
			System.out.println();
			System.out.println("Lo cual se distribuye en:");
			System.out.println();


			System.out.println("Necesitas: "+(1.2*peso)+"g de proteína al día");
			System.out.println("Lo cual son: "+(1.2*peso)*(4)+"cal");
			System.out.println();

			double raciel=(caltot*(0.25));
			System.out.println("Necesitas: "+(raciel/9)+"g de grasa al día");
			System.out.println("Lo cual son: "+raciel+"cal");
			System.out.println();

			double raciel2=caltot-(raciel+(1.2*peso*4));
			System.out.println("Necesitas: "+(raciel2/4)+"g de carbohidratos al día");
			System.out.println("Lo cual son: "+raciel2+"cal");
			System.out.println();

		}
		else
		{
			
			BMR=(10*peso)+(6.25*altura)-(5*edad)-161;
			if(actividad.equals("a"))
			{
				if(kindof.equals("b")) 
				{	
					caltot=(BMR*1.6)-300;
				}
				else if(kindof.equals("s"))
				{
					caltot=BMR*1.6+300;
				}
				else
				{
					caltot=BMR*1.6;
				}
			}
			else
			{
				caltot=BMR*1.3;	
			}

			System.out.println("Necesitas: "+caltot+"cal diarias");
			System.out.println();
			System.out.println("Lo cual se distribuye en:");
			System.out.println();


			System.out.println("Necesitas: "+(1.2*peso)+"g de proteína al día");
			System.out.println("Lo cual son: "+(1.2*peso)*(4)+"cal");
			System.out.println();

			double raciel=(caltot*(0.25));
			System.out.println("Necesitas: "+(raciel/9)+"g de grasa al día");
			System.out.println("Lo cual son: "+raciel+"cal");
			System.out.println();

			double raciel2=caltot-(raciel+(1.2*peso*4));
			System.out.println("Necesitas: "+(raciel2/4)+"g de carbohidratos al día");
			System.out.println("Lo cual son: "+raciel2+"cal");
			System.out.println();



		}
	}
}

