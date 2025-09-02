import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Usuário e Equipamento 1 – criado com valores fixos
        Usuario usuario1 = new Usuario("Ana Silva", "Desenvolvimento");
        Equipamento equipamento1 = new Equipamento(1001, "Notebook Dell", usuario1);

        // Dados lidos do teclado para usuário 2 e equipamento 2
        System.out.print("Digite o nome do usuário: ");
        String nomeUsuario2 = scanner.nextLine();

        System.out.print("Digite o setor do usuário: ");
        String setorUsuario2 = scanner.nextLine();

        Usuario usuario2 = new Usuario(nomeUsuario2, setorUsuario2);

        System.out.print("Digite a descrição do equipamento: ");
        String descricaoEquip2 = scanner.nextLine();

        System.out.print("Digite o código do equipamento: ");
        int codigoEquip2 = scanner.nextInt();

        Equipamento equipamento2 = new Equipamento(codigoEquip2, descricaoEquip2, usuario2);

        scanner.close();

        // Exibição dos dados
        System.out.println();
        exibirEquipamento(equipamento1);
        System.out.println();
        exibirEquipamento(equipamento2);
    }

    public static void exibirEquipamento(Equipamento equipamento) {
        Usuario usuario = equipamento.getUsuario();
        System.out.println("Usuário: " + usuario.getNome() + "  alocado em " + usuario.getSetor());
        System.out.println("Equipamento: " + equipamento.getDescricao() + " (" + equipamento.getCodigo() + ")");
    }
}
