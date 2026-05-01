package util;

public class Taxas {

    public static final double TAXA_IMPOSTO = 0.12; // 12%
    public static final double TAXA_KM_RODADO = 2.10;
    public static final double PORCENTAGEM_VERF_CARGA = 0.30;

    public static double calcularImposto(double valorPorPeso) {
        return valorPorPeso * TAXA_IMPOSTO;
    }

    public static double custoOperacional(double distanciaEmKm) {
        return distanciaEmKm * TAXA_KM_RODADO;
    }

    public static double calcularPorcentagemCustoTotalViagem(double valorPorPeso) {
        return valorPorPeso * PORCENTAGEM_VERF_CARGA;
    }

    // SEGURANCA

    public static boolean verificarCapacidadeVeiculo(double pesoEmKg, double capacidadeMaxCarga) {
        return pesoEmKg <= capacidadeMaxCarga;
    }

    public static boolean verificarValorViagem(double distanciaEmKm, double valorPorPeso) {
        return custoOperacional(distanciaEmKm) < calcularPorcentagemCustoTotalViagem(valorPorPeso);
    }
}
