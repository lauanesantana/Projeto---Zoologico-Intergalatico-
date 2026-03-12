package entities;

public class Cuidador {

	public String nome;
	public int idade;
	public String turno;
	public int energia;
	
	public Cuidador(String nome, int idade, String turno) {
		this.nome = nome;
		this.idade = idade;
		this.turno = turno;
	}
	
	// chama a funcao alimentar do animal
	
	public void alimentarAnimal(Animal a1) {
		a1.alimentar();
	}
	
	// chama a funcao brincar com cuidador 
	
	public void brincarComAnimal(Animal a1) {
		energia -= 5; 
		a1.brincar();
	}
	
	public String toString() {
		return "Cuidador: " + nome + ", Idade: " + idade + ", Turno: " + turno;
	}
}
