package Apoyo_Diciembre2026.Simulacro_FEIP_ChatGPT;

public abstract class Trabajador {

    private final double salarioBase;

    public Trabajador(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public abstract double calcularSalario();
}


class Supervisor extends Trabajador {

    public Supervisor(double salarioBase) {
        super(salarioBase);
    }

    @Override
    public double calcularSalario() {

        return getSalarioBase() + getSalarioBase() * 0.15;
    }
}


class Tecnico extends Trabajador {

    public Tecnico(double salarioBase) {
        super(salarioBase);
    }

    @Override
    public double calcularSalario() {

        return getSalarioBase() + getSalarioBase() * 0.10;
    }
}