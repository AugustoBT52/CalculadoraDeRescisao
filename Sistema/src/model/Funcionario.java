package model;

public class Funcionario {
    private String nome;
    private double salario;
    private int mesesTrabalhados;
    private boolean justaCausa;

    public Funcionario(String nome, double salario, int mesesTrabalhados, boolean justaCausa) {
        this.nome = nome;
        this.salario = salario;
        this.mesesTrabalhados = mesesTrabalhados;
        this.justaCausa = justaCausa;
    }

    public double getSalario() { return salario; }
    public int getMesesTrabalhados() { return mesesTrabalhados; }
    public boolean isJustaCausa() { return justaCausa; }
}