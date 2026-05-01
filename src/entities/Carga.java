package entities;

public class Carga {
    public double precoPorKg, pesoEmKg;

    public double valorPorPeso() { // valor total
        return this.precoPorKg * this.pesoEmKg;
    }

    @Override
    public String toString() {
        return "Preço da carga por KG: "+precoPorKg
                +", Peso em KG da carga: "+pesoEmKg;
    }
}
