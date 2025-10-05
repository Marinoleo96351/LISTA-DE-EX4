//Nome: Leonardo Marino Scarparo Silva - RA: 2707012

public final class Passeio extends Veiculo implements Calc {

    private int qtdePassageiro;

    public Passeio() {
        super();
        this.qtdePassageiro = 0;
    }

    public final int getQtdePassageiro() {
        return qtdePassageiro;
    }

    public final void setQtdePassageiro(int qtdePassageiro) {
        this.qtdePassageiro = qtdePassageiro;
    }

    @Override
    public final int calcVel() {
        return getVelocMax() * 1000;
    }

    @Override
    public final int calcular() {
        int somaLetras = 0;
        somaLetras += getPlaca().length();
        somaLetras += getMarca().length();
        somaLetras += getModelo().length();
        somaLetras += getCor().length();
        somaLetras += getDataCadastro().length();
        return somaLetras;
    }
}
