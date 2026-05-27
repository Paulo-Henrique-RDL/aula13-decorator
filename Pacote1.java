public class Pacote1 extends PacoteDecorator {
    public Pacote1(Assinatura assinatura) { super(assinatura); }
    public String getDescricao() { return super.getDescricao() + " + Varios Dispositivos"; }
    public double getPreco()     { return super.getPreco() + 19.99; }
}
