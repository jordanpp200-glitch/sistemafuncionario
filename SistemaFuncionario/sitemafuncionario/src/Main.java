public class Main {

    public static void main(String[] args) {

        Funcionario gerente = new Gerente("Carlos", 8000);

        Funcionario desenvolvedor = new Densenvonvedor("Ana", 5000);

        Funcionario Designer = new Designer("joao", 2000);

        System.out.println("===== GERENTE =====");
        gerente.exibirDados();
        gerente.trabalhar();

        System.out.println();

        System.out.println("===== DESENVOLVEDOR =====");
        desenvolvedor.exibirDados();
        desenvolvedor.trabalhar();

        System.out.println();

        System.out.println("===== Designer =====");
        Designer.exibirDados();
        Designer.trabalhar();
    }

}
