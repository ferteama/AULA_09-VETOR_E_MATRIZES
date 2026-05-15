import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int n = entrada.nextInt();
        entrada.nextLine();

        CadastroSala[] cadastros = new CadastroSala[n];


        for(int c=0;c<cadastros.length;c++){
            CadastroSala cadastro = new CadastroSala();

            System.out.print("Digite o nome do Aluno "+(c+1)+": ");
            cadastro.setAluno(entrada.nextLine());

            cadastros[c]=cadastro;

        }
        System.out.println("");

       int c = 0;

        for(CadastroSala cadastro : cadastros){
            c++;
            System.out.println("Nome do aluno "+c+": "+cadastro.getAluno());
        }
    }
}