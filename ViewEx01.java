package view;

import controller.ControllerEx01;

public class ViewEx01 {

	public static void main(String[] args) {
		
		ControllerEx01 c = new ControllerEx01();
		
		int vetor[] = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -6};
		c.Empilhar(vetor);
	}

}
