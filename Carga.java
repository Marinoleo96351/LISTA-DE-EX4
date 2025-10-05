//Nome: Leonardo Marino Scarparo Silva - RA: 2707012

public final class Carga extends Veiculo implements Calc {

    private int tara;
    private int cargaMax;

    public Carga() {
        super();
        this.tara = 0;
        this.cargaMax = 0;
    }

    public final int getTara() {
        return tara;
    }

    public final int getCargaMax() {
        return cargaMax;
    }

    public final void setTara(int tara) {
        this.tara = tara;
    }

    public final void setCargaMax(int cargaMax) {
        this.cargaMax = cargaMax;
    }

    @Override
    public final int calcVel() {
        return getVelocMax() * 100000;
    }

    @Override
    public final int calcular() {
        int somaNumeros = 0;
        somaNumeros += getQtdRodas();
        somaNumeros += getVelocMax();
        somaNumeros += getMotor().getQtdPistoes();
        somaNumeros += getMotor().getPotencia();
        somaNumeros += getTara();
        somaNumeros += getCargaMax();
        return somaNumeros;
    }
}
