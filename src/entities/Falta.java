package entities;

import java.time.LocalDate;

public class Falta {

    private Funcionario funcionario;
    private LocalDate data;
    private String motivo;

    public Falta(Funcionario funcionario, LocalDate data, String motivo) {
        this.funcionario = funcionario;
        this.data = data;
        this.motivo = motivo;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public LocalDate getData() {
        return data;
    }

    public String getMotivo() {
        return motivo;
    }

    @Override
    public String toString() {
        return "Funcionário: " + funcionario.getNome() +
                "\nData: " + data +
                "\nMotivo: " + motivo;
    }
}
