package br.com.banco;

import java.math.BigDecimal;
import java.util.Locale;

public class Conta {

    private String numero;
    private Cliente titular;
    private BigDecimal saldo = BigDecimal.ZERO;

    public Conta() {
        this.saldo = BigDecimal.ZERO;
    }

    public boolean depositar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0 || valor.scale() > 2) {
            return false;
        }
        this.saldo = this.saldo.add(valor);
        return true;
    }

    public boolean sacar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0 || valor.scale() > 2) {
            return false;
        }
        if (valor.compareTo(this.saldo) > 0) {
            return false;
        }
        this.saldo = this.saldo.subtract(valor);
        return true;
    }

    public BigDecimal consultarSaldo() {
        return this.saldo;
    }

    public String descrever() {
        String saldoFormatado = String.format(Locale.forLanguageTag("pt-BR"), "R$ %,.2f", this.saldo);
        String nomeTitular = (this.titular != null) ? this.titular.getNome() : "Sem titular";
        return "Conta: " + this.numero + " | Titular: " + nomeTitular + " | Saldo: " + saldoFormatado;
    }
}