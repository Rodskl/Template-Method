package templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LancheTest {

    @Test
    void deveRetornarPreparoHamburguerArtesanal() {
        HamburguerArtesanal artesanal = new HamburguerArtesanal("X-Bacon Duplo", 15.0f, 2);
        String esperado = "Lanche: X-Bacon Duplo\n" +
                          "Pão: Pão Brioche\n" +
                          "Recheio: 2x Carne Bovina 160g + Queijo Cheddar\n" +
                          "Preço Final: R$ 27.0";
        assertEquals(esperado, artesanal.preparar());
    }

    @Test
    void deveRetornarPreparoHamburguerVeganoComQueijo() {
        HamburguerVegano vegano = new HamburguerVegano("Veggie Master", 20.0f, true);
        String esperado = "Lanche: Veggie Master\n" +
                          "Pão: Pão Australiano Vegano\n" +
                          "Recheio: Hambúrguer de Grão de Bico + Queijo de Castanha\n" +
                          "Preço Final: R$ 24.5";
        assertEquals(esperado, vegano.preparar());
    }

    @Test
    void deveRetornarPreparoHamburguerVeganoSemQueijo() {
        HamburguerVegano vegano = new HamburguerVegano("Veggie Simples", 20.0f, false);
        String esperado = "Lanche: Veggie Simples\n" +
                          "Pão: Pão Australiano Vegano\n" +
                          "Recheio: Hambúrguer de Grão de Bico\n" +
                          "Preço Final: R$ 20.0";
        assertEquals(esperado, vegano.preparar());
    }
}