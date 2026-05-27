public abstract class PacoteDecorator implements Assinatura {
    private Assinatura assinatura;

    public PacoteDecorator(Assinatura assinatura) {
        this.assinatura = assinatura;
    }

    public Assinatura getAssinatura() { return assinatura; }

    public String getDescricao() { return assinatura.getDescricao(); }
    public double getPreco()     { return assinatura.getPreco(); }
}
