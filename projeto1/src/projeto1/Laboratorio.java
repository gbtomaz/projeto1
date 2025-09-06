package projeto1;

public class Laboratorio {

	public static void main(String[] args) {
		
		/*
		 * int idade = 31; int ano = 2025;
		 * 
		 * while(idade < 80) {
		 * 
		 * System.out.println("Em " + ano + " você terá " + idade + " anos de idade.");
		 * 
		 * ++idade; ++ano; }
		 */
		
/*		for(int i = 0; i <= 10; ++i) {
			System.out.println(i);
			
		} */ 
		
	/*	int a = 20;
		int b = a++;
		
		System.out.println(b);*/
		
/*		for(int i = 1; i <= 100; i++) {
			System.out.println(i);
			if(i % 19 == 0) {
				System.out.println("O número divisível por 19 é: " + i);
				break;
			} 
		}*/
		
		/* for(int i = 0; i < 100; i++ ) {
			if(i > 50 && i < 60) {
				continue;
			}
			System.out.println(i); 
		} */
		String coordenadas = "";
		
		for(int i = 1; i <= 8; i++) {
		//	coordenadas += 1;
			System.out.print(i);
			for(int j = 1; j <= 8; j++) {
				System.out.print(j);
				
			}
			System.out.println("");
		}
	}

}
