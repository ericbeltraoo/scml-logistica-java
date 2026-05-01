package entities;

public class Veiculo {
    public String marca, cor, modelo;
    public double consumoCombustivelL, capacidadeMaxCarga;
    // CONSUMO EM LITROS p KM

    public double calculoLitros(double distanciaEmKm) {
        return distanciaEmKm / consumoCombustivelL; // DEVOLVE LITROS
    }
    @Override
    public String toString() {
        return "Marca: "+marca
                +", Cor: "+cor
                +", Modelo: "+modelo
                +", Consumo Combustível: "+consumoCombustivelL
                +", Capacidade maxima Carga: "+capacidadeMaxCarga;
    }


}
