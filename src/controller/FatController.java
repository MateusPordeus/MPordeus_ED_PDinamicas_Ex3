package controller;

import br.edu.fateczl.pilhaint.*;

public class FatController {

	public FatController() {
		super();
	}
	
	public int fatorial(int num) {
		Pilha pilha = new Pilha();//Iniciar pilha
		
		for(int i = 1; i <= num; i++) {//Preencher prilha
			
			try {
				pilha.push((pilha.top() * i));
			}catch(Exception e) {
				pilha.push(1);
			}
		}
		int retorno = 0;
		try {
			retorno = pilha.top();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retorno;
	}


}
