package entities;

public class Motorista {
    public String nome, cidadeReside;
    public char sexo;
    public int idade;

    @Override
    public String toString() {
        return "Nome: "+nome
                +", Idade: "+idade
                +", Sexo: "+sexo
                +", Cidade: "+cidadeReside;
    }
}
