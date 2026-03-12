package entities;

public class Animal {

	public String nome;
	public String especie;
	public int idade;
	public double peso;
	public int energia;
	
	public Animal(String nome, String especie, int idade, double peso, int energia) {
		this.nome = nome;
		this.especie = especie;
		this.idade = idade;
		this.peso = peso;
		this.energia = 50;
	}
	
	// garante que energia nao passa do limite
	public void alimentar() {
		energia += 25;
		if (energia > 100) energia = 100;
	}
	
	// garante que energia nao cai abaixo do limite
	public void brincar() {
		energia -= 15;
		if (energia < 0) energia = 0;
	}
	
	public void dormir() {
		//dormir reseta energia
		energia = 100;
		if (especie.equals("Morcego")) { 
			System.out.printf ("O morcego " + nome + " saiu para brincar no escuro!\n"); 
			} 
		else { 
			System.out.println(nome + " foi dormir!");
		}
	}
	
	public void envelhecer() {
		if (especie.equals("Fênix")) {
			System.out.printf("Prometeu fez aniversário! 🎂\n");
			System.out.println("Visitantes foram ver sua terceira 🔥 renascença! 🔥"); 
			idade++;
		}
		else {
			System.out.printf(nome + "fez aniversário! 🎂\n"); 
			System.out.printf("Visitantes cantaram parabéns para " + nome); 
			idade++;
		}
	}
	public void chegadaNovoAnimal() { 
		if (nome.equals("Laika")) { 
			System.out.printf("Espera... o que é isso no céu?\n "
					+ "A cachorrinha Laika, enviada ao espaço pelos soviéticos "
					+ "acabou de pousar em nosso zoológico! \n"
					+ "Vamos adotá-lá e cuidar muito bem dela!\n"); 
		}
	}
	//animais intergalaticos tambem recarregam suas energias com a chuva de meteoros
	public void passagemMeotoros() { 
		energia += 10; 
		if (energia > 100) energia = 100;
		System.out.printf("Está tendo uma chuva de meteoros e "+ nome + " da espécie " + especie + " parou "
				+ "para observar e absorver energia!\n"); 
		}
	
	public String toString() {
		return "Animal: " + nome + ", Espécie: " + especie + ", Idade: " + idade + ", Peso: " + peso + ", Energia: " + energia; 
	}
}
