
package br.edu.ifpi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LojaServiceTest {

    private final LojaService loja = new LojaService();

    // QUESTAO 01 - CALCULO DE DESCONTO

    @Test
    void deveNaoDarDescontoAbaixoDe100() {
        // Arrange
        double valor = 99.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void deveDarDescontoDe5PorCentoEm100() {
        // Arrange
        double valor = 100.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.0, resultado, 0.0001);
    }

    @Test
    void deveDarDescontoDe5PorCentoAcimaDe100() {
        // Arrange
        double valor = 100.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(5.0005, resultado, 0.0001);
    }

    @Test
    void deveDarDescontoDe5PorCentoEm199e99() {
        // Arrange
        double valor = 199.99;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(9.9995, resultado, 0.0001);
    }

    @Test
    void deveDarDescontoDe10PorCentoEm200() {
        // Arrange
        double valor = 200.00;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.0, resultado, 0.0001);
    }

    @Test
    void deveDarDescontoDe10PorCentoAcimaDe200() {
        // Arrange
        double valor = 200.01;

        // Act
        double resultado = loja.calcularDesconto(valor);

        // Assert
        assertEquals(20.001, resultado, 0.0001);
    }

    // QUESTAO 02 - CALCULO DE FRETE

    @Test
    void deveCobrar10ReaisDeClientePremium() {
        // Arrange
        double valor = 299.99;
        boolean premium = true;

        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(10.0, resultado, 0.0001);
    }

    @Test
    void deveCobrar20ReaisDeClienteComum() {
        // Arrange
        double valor = 299.99;
        boolean premium = false;

        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(20.0, resultado, 0.0001);
    }

    @Test
    void deveDarFreteGratisParaPremiumEm300() {
        // Arrange
        double valor = 300.00;
        boolean premium = true;

        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void deveDarFreteGratisParaClienteComumEm300() {
        // Arrange
        double valor = 300.00;
        boolean premium = false;

        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void deveDarFreteGratisAcimaDe300() {
        // Arrange
        double valor = 300.01;
        boolean premium = false;

        // Act
        double resultado = loja.calcularFrete(valor, premium);

        // Assert
        assertEquals(0.0, resultado, 0.0001);
    }

    // QUESTAO 03 - VALIDACAO DE CUPOM

    @Test
    void deveAceitarCupomValido() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 100.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void deveRejeitarCodigoIncorreto() {
        // Arrange
        String codigo = "ERRADO";
        double valor = 100.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveRejeitarCodigoComLetrasMinusculas() {
        // Arrange
        String codigo = "promo10";
        double valor = 100.00;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveRejeitarCompraAbaixoDe100() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 99.99;
        boolean expirado = false;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveRejeitarCupomExpirado() {
        // Arrange
        String codigo = "PROMO10";
        double valor = 100.00;
        boolean expirado = true;

        // Act
        boolean resultado = loja.validarCupom(codigo, valor, expirado);

        // Assert
        assertFalse(resultado);
    }

    // QUESTAO 04 - AUTORIZACAO DE COMPRA

    @Test
    void deveAutorizarCompraComTodasCondicoesVerdadeiras() {
        // Arrange
        boolean autenticado = true;
        boolean estoque = true;
        boolean pagamento = true;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void deveNegarCompraSemPagamentoAprovado() {
        // Arrange
        boolean autenticado = true;
        boolean estoque = true;
        boolean pagamento = false;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraSemEstoque() {
        // Arrange
        boolean autenticado = true;
        boolean estoque = false;
        boolean pagamento = true;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraSemEstoqueEPagamento() {
        // Arrange
        boolean autenticado = true;
        boolean estoque = false;
        boolean pagamento = false;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraSemAutenticacao() {
        // Arrange
        boolean autenticado = false;
        boolean estoque = true;
        boolean pagamento = true;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraSemAutenticacaoEEstoque() {
        // Arrange
        boolean autenticado = false;
        boolean estoque = false;
        boolean pagamento = true;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraSemAutenticacaoEPagamento() {
        // Arrange
        boolean autenticado = false;
        boolean estoque = true;
        boolean pagamento = false;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

    @Test
    void deveNegarCompraComTodasCondicoesFalsas() {
        // Arrange
        boolean autenticado = false;
        boolean estoque = false;
        boolean pagamento = false;

        // Act
        boolean resultado = loja.autorizarCompra(
                autenticado, estoque, pagamento);

        // Assert
        assertFalse(resultado);
    }

}
