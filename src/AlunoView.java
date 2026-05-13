import javax.swing.*; import java.awt.*;

public class AlunoView {
    JFrame janela = new JFrame("Projeto Swing");
    JPanel container = new JPanel();
    JLabel label = new JLabel("Projetinho");
    JLabel labelNome = new JLabel("Nome");
    JTextField inputNome = new JTextField();
    JLabel labelCurso = new JLabel("Curso");
    JTextField inputCurso = new JTextField();
    JLabel labelIdade = new JLabel("Idade");
    JTextField inputIdade = new JTextField();
    JButton btnCadastrar = new JButton("Cadastrar!");
    JTextArea areaResultado = new JTextArea();


    public AlunoView() {

        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

        inputNome.setMaximumSize(new Dimension(200, 30));
        inputCurso.setMaximumSize(new Dimension(200, 30));
        inputIdade.setMaximumSize(new Dimension(200, 30));

        inputNome.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputCurso.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputIdade.setAlignmentX(Component.CENTER_ALIGNMENT);
        areaResultado.setAlignmentX(Component.CENTER_ALIGNMENT);


        container.add(Box.createVerticalGlue());

        container.add(labelNome);
        container.add(inputNome);
        container.add(Box.createVerticalStrut(5));

        container.add(labelCurso);
        container.add(inputCurso);
        container.add(Box.createVerticalStrut(5));

        container.add(labelIdade);
        container.add(inputIdade);
        container.add(Box.createVerticalStrut(5));

        container.add(btnCadastrar);
        container.add(Box.createVerticalStrut(10));

        container.add(areaResultado);
        container.add(Box.createVerticalStrut(10));

        janela.setLayout(new BorderLayout());
        janela.add(container, BorderLayout.CENTER);
        janela.add(container);
        janela.setSize(400, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }

    public JButton getBtnCadastrar(){
        return btnCadastrar;
    }

    public String getNomeDigitado() {
        return inputNome.getText();
    }

    public String getCursoDigitado() {
        return inputCurso.getText();
    }

    public String getIdadeDigitada() {
        return inputIdade.getText();
    }

    public void setResultado(AlunoModel aluno) {
        areaResultado.setText(
                "Aluno: " + aluno.getNome() +
                "\nCurso: " + aluno.getCurso() +
                "\nIdade: " + aluno.getIdade()
        );
    }
}

