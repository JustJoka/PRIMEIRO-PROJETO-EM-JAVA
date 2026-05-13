import javax.swing.*;
import java.awt.*;

public class AlunoController {
    private AlunoView view;

    public AlunoController(AlunoView view) {
        this.view = view;
        configurarEventos();
    }

    private void configurarEventos() {
        view.getBtnCadastrar().addActionListener(e -> cadastrarAluno());
    }

    private void cadastrarAluno() {
        String nome = view.getNomeDigitado();
        String curso = view.getCursoDigitado();
        int idade = Integer.parseInt(view.getIdadeDigitada());

        AlunoModel aluno = new AlunoModel(nome, curso, idade);

        view.setResultado(aluno);
    }
}
