public class AlunoModel {
    private String nome;
    private String curso;
    private int idade;

    public AlunoModel(String nome, String curso, int idade) {
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public int getIdade() {
        return idade;
    }

    public void exibirDados(){
        System.out.println("Aluno: \n" + nome + " Idade: \n" + idade + " Curso: \n" + curso);
    }
}
