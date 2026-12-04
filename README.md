# 👽 Zoológico Intergaláctico — Programação Orientada a Objetos em Java

Simulação em console de um zoológico intergaláctico, criada para praticar **modelagem de classes e Programação Orientada a Objetos** em Java.

---

## 🧩 Modelagem

| Classe | Responsabilidade |
|---|---|
| `Animal` | Atributos como nome, espécie, idade, peso e energia, com comportamentos `alimentar()`, `brincar()` e `dormir()` |
| `Habitat` | Representa o habitat onde os animais vivem |
| `Cuidador` | Interage com os animais |
| `Cientista` | Personagem com ações próprias |
| `Segurança` | Personagem com ações próprias |
| `Visitante` | Personagem com ações próprias |
| `Main` | Orquestra a simulação: adiciona animais aos habitats, respeita a capacidade de cada um e lista os habitantes |

## 💡 Conceitos praticados

- Classes, objetos, atributos e construtores
- Métodos com **regras de negócio**: a energia do animal é limitada entre 0 e 100
- Comportamento específico por espécie (por exemplo, o morcego tem uma ação noturna diferente ao "dormir")
- Controle de capacidade do habitat, que não aceita animais acima do limite
- Organização em pacotes (`application` e `entities`)

## ▶️ Como executar

O `Main` fica no pacote `application` e as demais classes no pacote `entities`:

```bash
mkdir -p src/application src/entities
mv Main.java src/application/ && mv *.java src/entities/
javac -encoding UTF-8 -d out src/entities/*.java src/application/Main.java
java -cp out application.Main
```

Também dá para abrir direto no Eclipse ou no IntelliJ, criando os pacotes `application` e `entities`.

## 👩‍💻 Desenvolvido por

**Lauane Alves Santana** · ADS, IFSP Campus Araraquara
