public class Pacote2 extends PacoteDecorator {
    public Pacote2(Assinatura assinatura) { super(assinatura); }
    public String getDescricao() { return super.getDescricao() + " + Frete Gratis"; }
    public double getPreco()     { return super.getPreco() + 9.99; }
}
