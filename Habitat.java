package entities;

public class Habitat {

	public Animal animal1;
	public Animal animal2;
	public Animal animal3;
	
	public String nome;
	public String tipo;
	public int capacidade;
	
	public Habitat(String nome, String tipo, int capacidade){
		this.nome = nome;
		this.tipo = tipo;
		this.capacidade = capacidade;	
	}
	
	// Capacidade maximo do habitat ja esta sendo validada aqui
	
	public void adicionarAnimal(Animal a1) {
		if (capacidade < 3) {
		if (animal1 == null) {
			animal1 = a1;
			System.out.println("Animal " + a1.nome + " foi adicionado à habitat " + nome + "! 🏝️");
			capacidade++;
		} else if (animal2 == null) {
			animal2 = a1;
			System.out.println("Animal adicionado à habitat " + nome + "! 🏝️");
			capacidade++;
		} else if (animal3 == null) {
			animal3 = a1;
			System.out.println("Animal adicionado à habitat "  + nome + "! 🏝️");
			capacidade++;
		}
		} else {
			System.out.println("Os cuidadores tentaram remanejar um animal para o Habitat " + nome + ", mas ele "
					+ "já está cheio! 🏝️🫨");
			return;
		}
	}
	
	public void removerAnimal(Animal a1) {
		if (animal1 != null) animal1 = null;	
		capacidade--; 
	}
	
	public void animaisFixos (Animal a3, Animal a4, Animal a1, Animal a5, Animal a7, Animal a12, Animal a11, Animal a2, Animal a10, Animal a6,
			Animal a8, Animal a9) {
		if (nome.equals("Forno")) { 
			System.out.println ("Os animais que habitam o Forno são: " + a3.nome + " da espécie " + a3.especie + 
					" e " + a4.nome + " da espécie " + a4.especie);	
		} 
		else if (nome.equals("Abismo de Netuno")) { 
			System.out.println ("Os animais que habitam o Abismo de Netuno são: " + a1.nome + " da espécie " + a1.especie + 
					" e " + a5.nome + " da espécie " + a5.especie);	
		} 
		else if (nome.equals("Gaia")) { 
			System.out.println ("O animal que habita Gaia é: " + a7.nome + " da espécie " + a7.especie);
		}
		else if (nome.equals("Inferno de Ícaro")) { 
			System.out.println ("O animal que habita o Inferno de Ícaro é: " + a11.nome + " da espécie " + a11.especie);
		}
		else if (nome.equals("Eclipse de Cronos")) { 
			System.out.println ("Os animais que habitam o Eclipse de Cronos são: " + a12.nome + " da espécie " + a12.especie + 
					" e " + a2.nome + " da espécie " + a2.especie);	
		}
		else if (nome.equals("Oceano de Noé")) { 
			System.out.println ("Os animais que habitam o Oceano de Noé são: " + a6.nome + " da espécie " + a6.especie + 
					" e " + a10.nome + " da espécie " + a10.especie);	
		}
		else if (nome.equals("Sala Precisa")) { 
			System.out.println ("Os animais que habitam a Sala Precisa são: " + a8.nome + " da espécie " + a8.especie + 
					" e " + a9.nome + " da espécie " + a9.especie + "... Ela vai se adequando ao clima que eles necessitam!");	
		}
	}
	
	public String toString() {
		return "Nome: " + nome + ", Tipo: " + tipo + ", Capacidade: " + capacidade;
	}
}
