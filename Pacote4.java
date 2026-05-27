public class Pacote4 extends PacoteDecorator {
    public Pacote4(Assinatura assinatura) { super(assinatura); }
    public String getDescricao() { return super.getDescricao() + " + Cartao Platinum"; }
    public double getPreco()     { return super.getPreco() + 49.99; }
}
