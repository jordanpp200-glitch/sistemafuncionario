public class Densenvonvedor extends Funcionario {

    public Densenvonvedor(String nome, double salario) {
        super(nome, salario);

    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " está programando em Java.");
    }
}
