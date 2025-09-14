package view;

import controller.NPRController;
import Pilha_Matheus.Pilha;
import javax.swing.JOptionPane;

public class CalculadoraNPR_View {

	public static void main(String[] args) {
		
		Pilha p = new Pilha();
		NPRController n = new NPRController();
		
		int opcao = 0;
		while (opcao != 9){
			opcao = Integer.parseInt(JOptionPane.showInputDialog(null, "CALCULADORA NPR\n\nDigite uma opção:\n\n1- Inserir valor;\n2- Inserir operação\n9- Encerrar"));
			switch (opcao) {
				case 1: 
					int valor = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor a ser inserido: "));
					n.insereValor(p, valor);
					System.out.println(valor);
					break;
				case 2: 
					String op = JOptionPane.showInputDialog("Digite a opção desejada (+, -, *, /)");
					try {
						p.Push(n.npr(p, op));
						System.out.println(op);
						System.out.println("Resultado: " +p.Top());
					} catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 9: JOptionPane.showMessageDialog(null, "Encerrando...");
					break;
				default: JOptionPane.showMessageDialog(null, "Opção Inválida!");
					break;
			}
		}
		

			
		}

	}


