package templatemethod;

public class HamburguerArtesanal extends Lanche {
    private int qtdCarnes;

    public HamburguerArtesanal(String nome, float precoBase, int qtdCarnes) {
        super(nome, precoBase);
        this.qtdCarnes = qtdCarnes;
    }

    @Override
    public String escolherPao() {
        return "Pão Brioche";
    }

    @Override
    public String prepararRecheio() {
        return qtdCarnes + "x Carne Bovina 160g + Queijo Cheddar";
    }

    @Override
    public float calcularPrecoFinal() {
        return this.precoBase + (this.qtdCarnes * 6.0f);
    }
}