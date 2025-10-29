package cesar;

import java.util.Scanner;

public class Criptografar {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Texto original:");
		String textoOriginal = sc.next();
		
		textoOriginal = textoOriginal.toUpperCase();
		
		// vetor dos caracteres do alfabeto
		String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
		// sorteia uma chave de 1 a 26
		int chave = (int) (Math.random() * 25 + 1);
		
		// criptografa o texto usando a chave
		String textoCifrado = "";
		
		for(int i = 0; i < textoOriginal.length(); i++) {
			
			// recupera posicao inicial do caractere do texto original no alfabeto 
			char caractereOriginal = textoOriginal.charAt(i);
			int posCaractereOriginalAlfabeto = alfabeto.indexOf(caractereOriginal);
			
			// se caracter nao estiver no alfabeto, ignora codificacao
			if(posCaractereOriginalAlfabeto == -1) {
				textoCifrado += caractereOriginal;
				continue;
			}
			
			// criptografa o caractere usando a chave de criptografia
			int posCaractereCifrado = (posCaractereOriginalAlfabeto + chave) % 26;
			char caractereCifrado = alfabeto.charAt(posCaractereCifrado);
			textoCifrado += caractereCifrado;
		}
		
		// texto criptografado
		System.out.println("Texto cifrado: " + textoCifrado);
		
        sc.close();
	}
}
