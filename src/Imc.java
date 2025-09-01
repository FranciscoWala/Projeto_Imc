import java.util.Scanner;

static int peso;
static double altura;
static String nomePaciente;
static double imc;


    public class Imc {}

    public static void main(String[] args){

    Scanner myobjt = new Scanner(System.in);
    receberDadosImc();

    }


    public static void receberDadosImc(){

    Scanner myobjt = new Scanner(System.in);
    System.out.println( "Digite seu nome, por favor: ");
        String nomePaciente = myobjt.nextLine();
    System.out.println("Obrigado," + nomePaciente);


    System.out.println( "Digite seu peso, por favor:(Apenas números) ");
        int peso = myobjt.nextInt();

    System.out.println("Perfeito!!!, " + nomePaciente + " preciso também da sua altura: ");
        double altura = myobjt.nextDouble();

    exibirResultados();

    }

public static void exibirResultados (){

    System.out.println("Exibindo dados...");
    System.out.println("NOME DO PACIENTE: " + nomePaciente);
    System.out.println("PESO DO PACIENTE..." + peso + "Kg");
    System.out.println("ALTURA DO PACIENTE" + altura + "m");

    calcularImc();

    System.out.println("IMC DO PACIENTE" + imc);
}

public static void calcularImc(){

    System.out.println("Calculando dados: ");

    double imc = peso / (altura * altura);
}

