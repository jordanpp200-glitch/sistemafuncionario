public class Designer extends Funcionario {
    public Designer(String nome, double salario){
        super(nome, salario);
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " está criando arte para o sistema java.");
    }
}
