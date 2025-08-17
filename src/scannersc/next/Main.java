package scannersc.next;

import java.util.Scanner;

public class Main {   
	
	
	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		int x;
		String s1, s2, s3;
		
		x = sc.nextInt();
		sc.nextLine();
		//Quando você usa um comando de leitura diferente do nextLine() edá alguma quebra de linha, essaquebra de linha fica "pendente"na entrada padrão.
		//Se você então fizer um nextLine(),aquela quebra de linha pendenteserá absorvida pelo nextLine().Solução:Faça um nextLine() extra antes defazer o nextLine() de seuinteresse.
		s1 = sc.nextLine();
		s2 = sc.nextLine();
		s3 = sc.nextLine();
		// ESSE COMANDO AJUDA COM QUE FAÇA O ENVIO DE MENSAGEMS COM PULO DE LINHA
		
		System.out.println("DADOS DIGITADOS:");
		
		System.out.println(x);
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		
		sc.close();
		
	}
}