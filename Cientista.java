package entities;

public class Cientista {
	
	public String nome; 
	public int idade; 
	public String especialidade; 
	public int energia;
	public Animal animal1; 
	public Animal animal2; 
	public Animal animal3;
	public Animal animal4; 
	public Animal animal5; 
	
	public Cientista (String nome, int idade, String especialidade) { 
		this.nome = nome;
		this.idade = idade; 
		this.especialidade = especialidade; 
	}
	
	public void animalSofreMutacao (Animal a13, Animal a6) { 
		energia-= 10; 
		if (energia < 0) energia = 0;
		//animal1 = a13; 
		//animal2 = a6; 
		System.out.printf("O animal " + a6.nome +", da espécie " + a6.especie + " sofreu uma mutação...🧬"
				+ "Ele adquiriu a velocidade de até 300km/hora! "
				+ " \nO novo animal recebeu o nome de " + a13.nome + " da espécie " + a13.especie + "!\n"); 
	}
	
	public void reproducao (Animal a5, Animal a9, Animal a10) { 
		System.out.printf("O cientista 👨‍🔬 " + nome + " cruzou os genes 🧬 das especies " + a5.especie + " com " + a9.especie +
				" e agora temos uma... " + a10.especie + "!!!\n"); 
	}
	
	public String toString () { 
		return "O cientista 👨‍🔬 " + nome + ", com " + idade + " anos, especialista em " + especialidade + 
				" está a todo vapor! O que será que ele vai aprontar? ⚗️"; 
	}
}
