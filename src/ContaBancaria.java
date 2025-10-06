public class ContaBancaria {
    public float getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(float saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    private float saldoInicial;
    private float saldo;
    ContaBancaria(float saldoInicial){
        this.saldo = saldoInicial;
    }
    public void deposito(float valor){
        if(valor <= 0) {
            throw new IllegalArgumentException("Valor do depósito inválido");
        }
        this.saldo = this.saldo + valor;
    }
    public void saque(float valor){
        if(valor <= 0){
            throw new IllegalArgumentException("Valor não válido para saque");
        }
        if(valor > getSaldo()){
            throw new IllegalArgumentException("Valor acima do Saque");
        }
        this.saldo = this.saldo - valor;
    }
}
