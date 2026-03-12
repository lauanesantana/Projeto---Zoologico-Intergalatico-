package entities;

public class Visitante {
	
	public String especie; 
	public int idade; 


	public Visitante (String especie, int idade) { 
		this.especie = especie;
		this.idade = idade; 
	}
	
	public void visita() { 
		if (especie.equals("Netuniano")) { 
			System.out.printf ("O visitante 👽 " + especie + " nadou com os animais do habitat aquático! 🛟 \n");
		} else if (especie.equals("Marciano")) { 
			System.out.printf ("O visitante 👽 " + especie + " entregou carvão! 🔥\n"); 
		} else if (especie.equals("Terrestre")) { 
			System.out.printf("O Rex se escondeu e assustou o 🧝‍♀️ visitante! 😱\n\n"); 
		}
	}
	
	public String toString() {
		return "Vistante: " + especie + ", Idade: " + idade;  
	}
}
