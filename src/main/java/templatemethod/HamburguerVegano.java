package templatemethod;

public class HamburguerVegano extends Lanche {
    private boolean comQueijoVegano;

    public HamburguerVegano(String nome, float precoBase, boolean comQueijoVegano) {
        super(nome, precoBase);
        this.comQueijoVegano = comQueijoVegano;
    }

    @Override
    public String escolherPao() {
        return "Pão Australiano Vegano";
    }

    @Override
    public String prepararRecheio() {
        return "Hambúrguer de Grão de Bico" + (comQueijoVegano ? " + Queijo de Castanha" : "");
    }

    @Override
    public float calcularPrecoFinal() {
        return this.precoBase + (this.comQueijoVegano ? 4.50f : 0.0f);
    }
}