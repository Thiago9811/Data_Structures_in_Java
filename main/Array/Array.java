package main.Array;
import java.util.Scanner;

public class Array {
    private int[] vector;
	Scanner input = new Scanner(System.in);
	void insert_on_vector() {
		System.out.print("Entre com o tamanho do Vetor:"); int n = input.nextInt();
		vector = new int[n];
		for (int i = 0; i < vector.length; i++) {
			System.out.print("Insira na posição "+(i+1)+":"); vector[i] = input.nextInt();
		}	
	}
	
	void print_vector() {
		if(vector != null) {
			System.out.print("Conteúdo do Vetor = [");
			for (int i = 0; i < vector.length; i++) {
				if((i+1) == vector.length) {
					System.out.print(vector[i]);
				}
				else {
					System.out.print(vector[i]+", ");
				}
			}
			System.out.print("]\n");
		}
	}

	void change_Vector(){
		insert_on_vector();
		print_vector();
		boolean trigger = true;
		while (trigger == true){
			System.out.print("Qual posição gostaria de mudar?"); int number = input.nextInt();
			System.out.println("Posição a alterar: "+number);
			if (number > vector.length){System.out.println("A posição não deve passar de "+vector.length);}
			else {
				for (int i = 0; i< vector.length; i++){
					if (i == (number-1)){
						System.out.print("insira o número: "); vector[i] = input.nextInt();
					}
				}
				trigger = false;
			} 
		}	
	}

	void vector_Search(){
		insert_on_vector();
		boolean trigger = true;
		while(trigger == true) {
			System.out.print("Qual número gostaria de buscar no vetor? "); int number = input.nextInt();
			input.nextLine();
			String confirm;
			int counter = 0;
			for (int i = 0; i < vector.length; i++){
				if (vector[i] == number){
					System.out.print("O número buscado pertence a posição "+(i+1)+" do vetor! ");
					counter = counter + 1;
				}
			}
			if(counter == 0) {
				System.out.print("O número buscado não pertence ao vetor! "); 
			}
			System.out.print("Gostaria de buscar outro número[0] ou encerrar[1]? "); confirm = input.nextLine();
			if (confirm.equals("1")){
				trigger = false;	
			}
		}	
	}


}
