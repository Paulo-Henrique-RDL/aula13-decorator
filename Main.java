public class Main {

    static boolean temPacote(Assinatura a, Class<?> tipo) {
        if (a.getClass() == tipo) return true;
        if (a instanceof PacoteDecorator)
            return temPacote(((PacoteDecorator) a).getAssinatura(), tipo);
        return false;
    }

    static Assinatura adicionar(Assinatura base, Class<?> tipo) {
        if (temPacote(base, tipo)) {
            System.out.println("  [aviso] Pacote ja adicionado: " + tipo.getSimpleName());
            return base;
        }
        try {
            return (Assinatura) tipo.getConstructor(Assinatura.class).newInstance(base);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void exibir(String usuario, Assinatura a) {
        System.out.println("========================================");
        System.out.println("  USUARIO : " + usuario);
        System.out.println("  Servicos: " + a.getDescricao());
        System.out.printf ("  TOTAL   : R$ %.2f/mes%n", a.getPreco());
        System.out.println("========================================");
    }

    public static void main(String[] args) {

        Assinatura u1 = new AssinaturaBase();
        exibir("Carlos (so basico)", u1);

        System.out.println();

        Assinatura u2 = new AssinaturaBase();
        u2 = adicionar(u2, Pacote1.class);
        u2 = adicionar(u2, Pacote3.class);
        exibir("Ana (basico + P1 + P3)", u2);

        System.out.println();

        Assinatura u3 = new AssinaturaBase();
        u3 = adicionar(u3, Pacote2.class);
        u3 = adicionar(u3, Pacote4.class);
        u3 = adicionar(u3, Pacote5.class);
        u3 = adicionar(u3, Pacote2.class);
        exibir("Joao (basico + P2 + P4 + P5, tentativa duplicata P2)", u3);

        System.out.println();

        Assinatura u4 = new AssinaturaBase();
        u4 = adicionar(u4, Pacote1.class);
        u4 = adicionar(u4, Pacote2.class);
        u4 = adicionar(u4, Pacote3.class);
        u4 = adicionar(u4, Pacote4.class);
        u4 = adicionar(u4, Pacote5.class);
        exibir("Maria (todos os pacotes)", u4);
    }
}
