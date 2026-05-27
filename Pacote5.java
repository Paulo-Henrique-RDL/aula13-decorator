public class Pacote5 extends PacoteDecorator {
    public Pacote5(Assinatura assinatura) { super(assinatura); }
    public String getDescricao() { return super.getDescricao() + " + Cash Back"; }
    public double getPreco()     { return super.getPreco() + 19.99; }
}
