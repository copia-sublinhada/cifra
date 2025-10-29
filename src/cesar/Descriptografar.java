package cesar;

import java.util.Scanner;

public class Descriptografar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Texto criptografado: ");
		String textoCifrado = sc.nextLine();
		
		System.out.println("Digite a chave: ");
		int chave = sc.nextInt();
		
		textoCifrado = textoCifrado.toUpperCase();
		
		String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; 
		
		String textoOriginal = "";
		
		for(int i = 0; i < textoCifrado.length(); i++) {
			char caractereCifrado = textoCifrado.charAt(i);
			int posCaractereCifradoAlfabeto = alfabeto.indexOf(caractereCifrado);
			
			if(posCaractereCifradoAlfabeto == -1) {
				textoOriginal += caractereCifrado;
				continue;
			}
			
			int posCaractereOriginal = (posCaractereCifradoAlfabeto - chave + 26) % 26;
			char caractereOriginal = alfabeto.charAt(posCaractereOriginal);
			textoOriginal += caractereOriginal;
		}
		
		System.out.println("Texto decifrado: " + textoOriginal);

        sc.close();
	}
}
