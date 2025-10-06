//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria(100);
        c1.saque(50);
        System.out.println(c1.getSaldo());
        c1.deposito(30);
        System.out.println(c1.getSaldo());
    }
}