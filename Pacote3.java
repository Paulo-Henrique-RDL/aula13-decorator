public class Pacote3 extends PacoteDecorator {
    public Pacote3(Assinatura assinatura) { super(assinatura); }
    public String getDescricao() { return super.getDescricao() + " + Caixa Surpresa Filmes/Series"; }
    public double getPreco()     { return super.getPreco() + 29.99; }
}
