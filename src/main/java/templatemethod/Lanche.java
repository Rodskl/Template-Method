package templatemethod;

public abstract class Lanche {
    private String nome;
    protected float precoBase;

    public Lanche(String nome, float precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public String getNome() {
        return nome;
    }

  
    public final String preparar() {
        return "Lanche: " + this.nome + "\n" +
               "Pão: " + this.escolherPao() + "\n" +
               "Recheio: " + this.prepararRecheio() + "\n" +
               "Preço Final: R$ " + this.calcularPrecoFinal();
    }


    public abstract String escolherPao();
    public abstract String prepararRecheio();
    public abstract float calcularPrecoFinal();
}