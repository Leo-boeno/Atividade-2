package entities;

import Enum.Nivel;

public class Colaborador {
    private String nome;
    private Nivel nivel;
    private Double SalarioBase;

    public Colaborador(String nome, Nivel nivel, Double salarioBase) {
        this.nome = nome;
        this.nivel = nivel;
        SalarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public Double getSalarioBase() {
        return SalarioBase;
    }

    public void setSalarioBase(Double salarioBase) {
        SalarioBase = salarioBase;
    }


    @Override
    public String toString() {
        return "Colabotador{" +
                "Nome = " + nome +
                "Nivel = " + nivel +
                "Salario Base = " + SalarioBase;
    }


}
