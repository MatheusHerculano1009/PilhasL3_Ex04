package controller;

import Pilha_Matheus.Pilha;

public class NPRController {

	public NPRController() {
		super();
	}
		
	public void insereValor(Pilha p, int valor) {
		p.Push(valor);
	}
	
	public int npr(Pilha p, String op) throws Exception {
		int resultado = 0;
		if (op.equals("+") || op.equals("-") || op.equals("*") || op.equals("/")) {
			if (p.Size() >= 2) {
				try {
					if (op.equals("+")) {
						resultado = p.Pop();
						resultado += p.Pop();
					}
					else if (op.equals("*")) {
						resultado = p.Pop();
						resultado *= p.Pop();
					}
					else if (op.equals("-")) {
						int aux = p.Pop();
						resultado = p.Pop() - aux;
					}
					else {
						int aux = p.Pop();
						resultado = p.Pop() / aux;
					}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		else {
			throw new Exception ("Pilha com valores insuficientes!");
		}
			
		}
		return resultado;
		
	}

}
