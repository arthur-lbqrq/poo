public class No {
    int valor;
    No proximo;

    public No(int valor) {
        this.valor = valor;
        this.proximo = null;
    }

    @Override
    public String toString() {
        return "No{" +
                "valor=" + valor +
                '}';
    }

    public static void main(String[] args) {
        No primeiro = new No(10);
        No segundo = new No(20);
        primeiro.proximo = segundo;

        System.out.println(primeiro);
        System.out.println(primeiro.proximo);
    }
}