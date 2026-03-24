package view;

import controller.FatController;
import javax.swing.JOptionPane;
public class Principal {

	public static void main(String[] args) {
		FatController fc = new FatController();
		
		int num = -1;
		do {
			num = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor entre 0 e 10: "));
			if(num < 0 || num > 10) {
				System.out.println("Insira um valor válido!");
			}
			
		}while(num < 0 || num > 10);
		
		int result = fc.fatorial(num);
		System.out.println("Fatorial: "+result);
	}

}
