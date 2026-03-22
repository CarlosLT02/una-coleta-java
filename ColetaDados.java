import java.util.Scanner;

public class ColetaDados {
public static void main(String[] args) {
    
Scanner leitor = new Scanner(System.in);

System.out.println("---SISTEMA DE SELEÇÃO INTERESTELAR---");
System.out.print("Por favor, insira os dadods do candidator. ");

System.out.println("Nome completo do aspirante:");
String nome = leitor.nextLine();
System.out.println("Idade terrestre:");
int idade = leitor.nextInt();

System.out.println("Altura (em metros):");
double altura = leitor.nextDouble();

System.out.println("Possui experiencia em pilotagem de drones? (true/false)");
boolean temExperiencia = leitor.nextBoolean();

System.out.println("\n---PROCESSANDO DADOS DA FIXA---");
System.out.printf("Canditato: %s %n,", nome);
System.out.printf("Idade: %d anos %n| Altura: %2f m %n",idade, altura);
System.out.printf("Qualificado para pilotagem?:"+ (temExperiencia ? "Sim" : "Não"));

System.out.println("\n--- PROCESSANDO DADOS DA FICHA ---");
System.out.printf("Candidato: %s %n", nome);
System.out.printf("Idade: %d anos | Altura: %.2f m %n", idade, altura);
System.out.println("Qualificado para pilotagem? " + (temExperiencia ? "Sim" : "Não"));

if (idade >= 18 && idade <= 45) {
    System.out.println("Status: Apto para os testes físicos.");
} else {
    System.out.println("Status: Idade fora dos parâmetros da missão.");
}
if (idade >= 18 && idade <= 45) {
    System.out.println("Status: Apto para os testes físicos.");
} else {
    System.out.println("Status: Idade fora dos parâmetros da missão.");
}

// 6. Importante: Fechar o recurso após o uso
leitor.close();
System.out.println("----------------------------------------");
}    
}