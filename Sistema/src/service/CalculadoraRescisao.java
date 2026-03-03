package service;

import model.Funcionario;

public class CalculadoraRescisao {

    public double calcularDecimoTerceiro(Funcionario f) {
        return (f.getSalario() / 12) * f.getMesesTrabalhados();
    }

    public double calcularFerias(Funcionario f) {
        return ((f.getSalario() / 12) * f.getMesesTrabalhados()) * 1.33;
    }

    public double calcularAvisoPrevio(Funcionario f) {
        if (f.isJustaCausa()) return 0;
        return f.getSalario();
    }

    public double calcularMultaFGTS(Funcionario f) {
        if (f.isJustaCausa()) return 0;
        return f.getSalario() * 0.4;
    }

    public double calcularTotal(Funcionario f) {
        return calcularDecimoTerceiro(f)
                + calcularFerias(f)
                + calcularAvisoPrevio(f)
                + calcularMultaFGTS(f);
    }
}