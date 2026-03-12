package application;
import entities.Animal;
import entities.Cuidador;
import entities.Habitat;
import entities.Visitante;
import entities.Cientista;
import entities.Segurança;

public class Main {
	
	
	//instanciando animais 
	public static void main(String[] args) {
		Animal a1 = new Animal ("Luna", "Foca Marinha", 7, 90,0);
		Animal a2 = new Animal ("Rex", "Tiranossauro", 30, 300,0);
		Animal a3 = new Animal ("Prometeu", "Fênix", 0, 15,0); 
		Animal a4 = new Animal ("Epimeteu", "Vulcaré", 10, 50,0);
		Animal a5 = new Animal ("Jonas", "Baleia", 50, 900,0);
		Animal a6 = new Animal ("Fire", "Urso Polar", 300, 120,5);
		Animal a7 = new Animal ("Laika", "Cachorra", 68, 15,0);
		Animal a8 = new Animal ("Edwiges", "Coruja", 8, 12,0);
		Animal a9 = new Animal ("Darkness", "Morcego", 10, 8,0); 
		Animal a10 = new Animal ("Darknas", "Baleia-Morcego", 40, 540,0);
		Animal a11 = new Animal ("Promerex", "Fênixssauro", 0, 80,0); 
		Animal a12 = new Animal ("Lightness", "Pegasus", 10, 8,0); 
		Animal a13 = new Animal ("Speed", "Ursain Bolt", 300, 120,5); 
		
		//instanciando os cuidadores
		Cuidador c1 = new Cuidador ("Athena", 700, "Manhã"); 
		Cuidador c2 = new Cuidador ("Marcos", 25, "Tarde");
		Cuidador c3 = new Cuidador ("Apolo", 500, "Noite"); 
		
		//instanciando os habitats, respeitando a capacidade de 3 
		Habitat h1 = new Habitat ("Forno", "Vulcão", 2); 
		Habitat h2 = new Habitat ("Abismo de Netuno", "Aquático", 2);
		Habitat h3 = new Habitat ("Gaia", "Floresta", 1); 
		Habitat h4 = new Habitat ("Inferno de Ícaro", "Vulcão", 2); 
		Habitat h5 = new Habitat ("Eclipse de Cronos", "Cósmico", 2); 
		Habitat h6 = new Habitat ("Oceano de Noé", "Aquático Congelante", 3); 
		Habitat h7 = new Habitat ("Sala Precisa", "Mágico", 3); 
		
		//instanciando os visitantes
		Visitante v1 = new Visitante ("Netuniano", 95427); 
		Visitante v2 = new Visitante ("Marciano", 45827); 
		Visitante v3 = new Visitante ("Terrestre", 30); 
		
		//instanciando os cientistas 
		Cientista cie1 = new Cientista ("Pinky", 29, "Mutações");
		Cientista cie2 = new Cientista ("Cérebro", 35, "Reprodução"); 
		
		Segurança seg = new Segurança ("Cérbero", "Cão de três cabeças", 300); 
		
		//VendedorAmbulante ven1 = new VendedorAmbulante ("Carlos", "milho", 0.0); 
		//VendedorAmbulante ven2 = new VendedorAmbulante ("Elon Musk", "caneta 3D", 0.0); 
		
		System.out.println("====--- 🌠 Bem vindo ao Zoologico Intergalatico! 🌠 ---====");
		System.out.println("===-- Nos acompanhe e veja os animais mais ✨ exóticos ✨ do universo! --===\n");
		
		//dia a dia dos animais e remanejamento de habitats
		h1.adicionarAnimal(a4); 
		c1.brincarComAnimal(a1);
		c1.alimentarAnimal(a1);
		h5.removerAnimal(a12);
		h7.adicionarAnimal(a12);
		h2.animaisFixos(a3, a4, a13, a5, a7, a12, a11, a2, a10, a6, a8, a9); 
		h7.removerAnimal(a13);
		h7.adicionarAnimal(a9);
		
		//hora de brincar
		a2.brincar();
		a3.brincar();
		a5.brincar();
		a4.brincar();
		a8.brincar();
		
		//recebendo visitas
		v1.visita();
		
		//como na visita do marciano, ele alimentou os animais, chamamos a funcao alimentar
		v2.visita();
		a3.alimentar();
		a4.alimentar();
		
		v3.visita();
		System.out.println("---------------------------------------------"); 
		
		a3.envelhecer();
		
		System.out.println("---------------------------------------------"); 
		
		//os cientistas chegaram... 
		
		System.out.println("Os cientistas chegaram no laboratório!\n"); 
		System.out.println(cie1); 
		cie1.animalSofreMutacao(a13, a6);
		
		System.out.println(cie2); 
		cie2.reproducao(a5, a9, a10);
		
		//fuga no zoologico!
		
		System.out.println("---------------------------------------------"); 
		a8.passagemMeotoros();
		a12.passagemMeotoros();
		a11.passagemMeotoros();
		
		System.out.printf("---------------------------------------------\n"); 
		System.out.printf ("Alguns animais se aproveitaram da distração da chuva de meteoros e fugiram!"); 
		seg.fuga(a1, a2);
		System.out.println(seg); 
		
		System.out.println("---------------------------------------------"); 
		a7.chegadaNovoAnimal();

		//hora de dormir...
		System.out.println("---------------------------------------------"); 
		System.out.println ("A noite chegou...");
		a1.dormir();
		a2.dormir();
		a3.dormir();
		a4.dormir();
		a5.dormir();
		a9.dormir();
		a6.dormir();
		
		// resumo do dia
		System.out.println("\n\n===-- 🗓️ RESUMO DO DIA 🗓️ --===");
		
		System.out.println("\n==- ✅ ESTADO ANIMAIS ✅ -==");
		
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
		System.out.println(a5);
		System.out.println(a6);
		System.out.println(a7);
		System.out.println(a8);
		System.out.println(a9);
		System.out.println(a10);
		System.out.println(a11);
		System.out.println(a12);
		System.out.println(a13);
		
		
		System.out.println("\n==- ✅ 🧝‍♀️ ESTADO CUIDADORES 🧝‍♀️ ✅ -==");
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		
		System.out.println("\n==- ✅ 🌳 ESTADO HABITATS 🌳 ✅ -==");
		
		System.out.println(h1);
		System.out.println(h2);
		System.out.println(h3);
		System.out.println(h4);
		System.out.println(h5);
		System.out.println(h6);
		System.out.println(h7);
		
		System.out.println("\n==- ✅ 👽 ESTADO VISITAS 👽 ✅ -==");
		
		System.out.println(v1);
		System.out.println(v2);
		System.out.println(v3);
		
		System.out.println("\n==- 🤩 Espero que tenha gostado do tour! 🤩 -==");
 
		System.out.println("=- Volte sempre! Conte para todos o que viu aqui! -=");
		System.out.println("🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟⭐🌟");
	
	}
	
}