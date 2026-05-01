package application;

import entities.Carga;
import entities.Motorista;
import entities.Veiculo;
import util.Taxas;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        // OBJETOS

        Scanner input = new Scanner(System.in);
        Carga carga = new Carga();
        Motorista motorista = new Motorista();
        Veiculo veiculo = new Veiculo();
        Veiculo veiculo2 = new Veiculo();

        System.out.println("-- MOTORISTA --\n");
        System.out.println("Digite o nome do motorista: ");
        motorista.nome = input.nextLine();

        System.out.println("Digite a idade do motorista:");
        motorista.idade = input.nextInt();
        input.nextLine();

        System.out.println("Digite o sexo do motorista: ");
        motorista.sexo = input.next().charAt(0);
        input.nextLine();

        System.out.println("Digite a cidade atual que o motorista reside: ");
        motorista.cidadeReside = input.nextLine();

        System.out.println("\n-- DISTANCIA --\n");
        System.out.println("Digite a distancia da corrida em KM: ");
        double distanciaEmKm = input.nextDouble();
        veiculo.calculoLitros(distanciaEmKm);

        System.out.println("\n-- CARGA --\n");
        System.out.println("Digite o peso da carga em KG: ");
        carga.pesoEmKg = input.nextDouble();
        input.nextLine();

        System.out.println("Digite o preço do KG da CARGA: ");
        carga.precoPorKg = input.nextDouble();
        input.nextLine();

        double valorPorPeso = Taxas.calcularImposto(carga.valorPorPeso());

        System.out.println("\n-- VEICULO 1 --\n");
        System.out.println("Digite a marca do veiculo: ");
        veiculo.marca = input.nextLine();

        System.out.println("Digite a cor do veículo: ");
        veiculo.cor = input.nextLine();

        System.out.println("Digite o modelo do veiculo: ");
        veiculo.modelo = input.nextLine();

        System.out.println("Digite quantos KM o veiculo faz por LITRO: ");
        veiculo.consumoCombustivelL = input.nextDouble();
        input.nextLine();

        System.out.println("Digite qual o máximo de carga que cabe no veículo em KG: ");
        veiculo.capacidadeMaxCarga = input.nextDouble();
        input.nextLine();

        // SIMULAÇÂO 1

        System.out.println(veiculo);
        System.out.println(carga);
        System.out.println("Custo Operacional: "+Taxas.custoOperacional(distanciaEmKm));
        System.out.println("Valor Imposto: "+Taxas.calcularImposto(valorPorPeso));

        if (Taxas.verificarCapacidadeVeiculo(carga.pesoEmKg, veiculo.capacidadeMaxCarga) && Taxas.verificarValorViagem(distanciaEmKm,carga.valorPorPeso())) {
            System.out.println("Viagem AUTORIZADA");
        } else {
            System.out.println("VIAGEM NEGADA");
            if (!Taxas.verificarCapacidadeVeiculo(carga.pesoEmKg, veiculo.capacidadeMaxCarga)) {
                System.out.println("Motivo: Excesso de peso");
            } else if (!Taxas.verificarValorViagem(distanciaEmKm,carga.valorPorPeso())){
                System.out.println("Motivo: Prejuizo financeiro");
            }
        }



        System.out.println("\n-- VEICULO 2 --\n");
        System.out.println("Digite a marca do veiculo 2: ");
        veiculo2.marca = input.nextLine();

        System.out.println("Digite a cor do veículo 2: ");
        veiculo2.cor = input.nextLine();

        System.out.println("Digite o modelo do veiculo 2: ");
        veiculo2.modelo = input.nextLine();

        System.out.println("Digite quantos KM o veiculo 2 faz por LITRO: ");
        veiculo2.consumoCombustivelL = input.nextDouble();
        input.nextLine();

        System.out.println("Digite qual o máximo de carga que cabe no veículo 2 em KG: ");
        veiculo2.capacidadeMaxCarga = input.nextDouble();
        input.nextLine();

        // SIMULAÇÂO 2

        System.out.println(veiculo2);
        System.out.println(carga);
        System.out.println("Custo Operacional: "+Taxas.custoOperacional(distanciaEmKm));
        System.out.printf("Valor Imposto: "+Taxas.calcularImposto(valorPorPeso));

        if (Taxas.verificarCapacidadeVeiculo(carga.pesoEmKg, veiculo2.capacidadeMaxCarga) && Taxas.verificarValorViagem(distanciaEmKm,carga.valorPorPeso())) {
            System.out.println("Viagem AUTORIZADA");
        } else {
            System.out.println("VIAGEM NEGADA");
            if (!Taxas.verificarCapacidadeVeiculo(carga.pesoEmKg, veiculo2.capacidadeMaxCarga)) {
                System.out.println("Motivo: Excesso de peso");
            } else if (!Taxas.verificarValorViagem(distanciaEmKm,carga.valorPorPeso())){
                System.out.println("Motivo: Prejuizo financeiro");
            }
        }

        System.out.println(motorista);

        input.close();
    }
}
