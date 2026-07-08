package conta_bancaria.model;

import java.time.LocalDate;

public class ContaPoupanca extends Conta{

    private float aniversario, poupanca, rendimento; 

public ContaPoupanca(int numero, int agencia, int tipo, String titular, float saldo, float poupanca, int aniversario) {
    super(numero, agencia, tipo, titular, saldo);
    this.poupanca = poupanca;
    this.aniversario = aniversario;
}

public float getAniversario() {
    return aniversario;
}

public void setAniversario(float aniversario) {
    this.aniversario = aniversario;
}

public float getPoupanca() {
    return poupanca;
}

public void setPoupanca(float poupanca) {
    this.poupanca = poupanca;
}

public float getRendimento() {
    return rendimento;
}

public void setRendimento(float rendimento) {
    this.rendimento = rendimento;
}

@Override
public boolean sacar(float valor) {
     int diaAtual = LocalDate.now().getDayOfMonth();

        if (diaAtual != this.aniversario) {
            System.out.println("Saque permitido apenas no dia "
                               + this.aniversario);
            return false;
        }

    if ((this.getSaldo() + this.poupanca) < valor) {
    return false;
    }else this.setSaldo(this.getSaldo() - valor);
    return true;
}
    @Override
    public void visualizar() {
        super.visualizar();
          System.out.printf("Saldo da Conta Poupanca: %.2f%n", this.poupanca);
    }
}