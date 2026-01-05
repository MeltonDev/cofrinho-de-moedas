package Cofrinho;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		// Lista de Moedas:
		ArrayList<Moeda> lista = new ArrayList<Moeda>();
		
		
		// Scanner para leitura dos dados inseridos pelo usuário:
		Scanner teclado = new Scanner(System.in);
		
		
		int op;
		int tipo;
		boolean loop;
		
		loop = true;
		
		
		// Loop de funcionamento do programa:
		while (loop == true) {
			
			
			// Seletor de operação que o usuário deseja realizar:
			System.out.println("Bem vindo ao Cofrinho!");
			System.out.println("-------------------------------------");
			System.out.println("Selecione uma operação: ");
			System.out.println();
			System.out.println("1 - Adicionar Moeda");
			System.out.println("2 - Remover Moeda");
			System.out.println("3 - Listar Moedas");
			System.out.println("4 - Exibir a Cotação Comercial das Moedas");
			System.out.println("5 - Calcular o valor total das Moedas convertido para Real");
			System.out.println("0 - Encerrar");
			op = teclado.nextInt();
			System.out.println();
			System.out.println("-------------------------------------");
			System.out.println();
			
			
			// Seletor do tipo de Moeda que o usuário deseja manipular:
			if (op == 1) {
				System.out.println("Escolha a moeda: ");
				System.out.println("1 - Dolar: ");
				System.out.println("2 - Euro: ");
				System.out.println("3 - Real: ");
				tipo = teclado.nextInt();
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
				
				
				// Estrutura de adição de Moeda ao Cofrinho:
				if (tipo == 1) {
					System.out.println("Você selecionou a moeda Dolar!");
					System.out.println("Digite o valor da moeda: ");
					lista.add(new Dolar(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda adicionada com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
				
				
				// Estrutura de adição de Moeda ao Cofrinho:
				else if (tipo == 2) {
					System.out.println("Você selecionou a moeda Euro!");
					System.out.println("Digite o valor da moeda: ");
					lista.add(new Euro(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda adicionada com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
				
				
				// Estrutura de adição de Moeda ao Cofrinho:
				else if (tipo == 3) {
					System.out.println("Você selecionou a moeda Real!");
					System.out.println("Digite o valor da moeda: ");
					lista.add(new Real(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda adicionada com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
			}
			
			
			// Seletor do tipo de Moeda que o usuário deseja manipular:
			else if (op == 2) {
				System.out.println("Escolha a moeda: ");
				System.out.println("1 - Dolar: ");
				System.out.println("2 - Euro: ");
				System.out.println("3 - Real: ");
				tipo = teclado.nextInt();
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
				
				
				// Estrutura de remoção de Moeda do Cofrinho:
				if (tipo == 1) {
					System.out.println("Você selecionou a moeda Dolar!");
					System.out.println("Digite o valor da moeda: ");
					lista.remove(new Dolar(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda removida com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
				
				
				// Estrutura de remoção de Moeda do Cofrinho:
				else if (tipo == 2) {
					System.out.println("Você selecionou a moeda Euro!");
					System.out.println("Digite o valor da moeda: ");
					lista.remove(new Euro(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda removida com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
				
				
				// Estrutura de remoção de Moeda do Cofrinho:
				else if (tipo == 3) {
					System.out.println("Você selecionou a moeda Real!");
					System.out.println("Digite o valor da moeda: ");
					lista.remove(new Real(teclado.nextDouble()));
					System.out.println();
					System.out.println("Moeda removida com sucesso!");
					System.out.println();
					System.out.println("-------------------------------------");
					System.out.println();
				}
			}
			
			
			// Estrutura de listagem de Moedas presentes no Cofrinho:
			else if (op == 3) {
				System.out.println("O Cofrinho possui as seguintes moedas: ");
				System.out.println();
				for (Moeda m : lista) {
					m.info();
				}
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
			}
			
			
			// Estrutura de informação da Cotação Comercial das Moedas:
			else if (op == 4) {
				System.out.println("Cotação Comercial das Moedas: ");
				System.out.println();
				System.out.println("Dólar: US$ 1 = R$ 5");
				System.out.println();
				System.out.println("Euro: € 1 = R$ 6");
				System.out.println();
				System.out.println("Real: R$ 1 = R$ 1");
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
			}
			
			
			// Estrutura de conversão e exibição do valor das Moedas em Real (R$):
			else if (op == 5) {
				double totalConvertido = 0;
				for (Moeda m : lista) {
					totalConvertido += m.converter();
				}
				System.out.println("O valor total das Moedas, convertido para Real, é de: R$ " + totalConvertido);
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
			}
			
			// Estrutura de encerramento do programa:
			else if (op == 0) {
				System.out.println("Encerrando...");
				loop = false;
			}
			
			
			// Verificação de opção inválida selecionada:
			else {
				System.out.println("Opção inválida, por gentileza, tente novamente!");
				System.out.println();
				System.out.println("-------------------------------------");
				System.out.println();
			}
		}
		
		
		
		

		

	}

}
