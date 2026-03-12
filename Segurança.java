package entities;

public class Segurança {
	
	public String nome; 
	public String especie; 
	public int idade; 
	public Animal animal4;
	public Animal animal5; 
	public int energia; 

	public Segurança (String nome, String especie, int idade) { 
		this.nome = nome; 
		this.especie = especie; 
		this.idade = idade; 
	}
	
	public void fuga(Animal a2, Animal a1) {
		a1.energia -= 20;
		a2.energia -= 20; 
		if (energia < 0) energia = 0;
		//animal4 = a8; 
		//animal5 = a14; 
		System.out.printf ("\n🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨🚨\n\n"
				+ "FECHANDO TODOS OS PORTÕES!!!!\n\n"
				+ "Os animais " + a1.nome + ", da espécie " + a1.especie + " e " + a2.nome + 
				", da espécie " + a2.especie + " planejaram uma fuga e escaparam do zoológico!\n");
	}
	
	public String toString () { 
		return "O segurança do zoológico, " + nome + ", sendo um ferroz " + especie + " com seus "
				+ idade + " anos, conseguiu capturar novamente os animais fugitivos!\n"; 
	}
}
