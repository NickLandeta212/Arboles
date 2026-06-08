import javax.swing.*;

public class ventana {
    private JTextArea txtListado;
    private JPanel panel;
    Arbol agencia = new Arbol();

    public ventana() {
        agencia.predefinir();
        txtListado.setText(agencia.inOrden());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("ventana");
        frame.setContentPane(new ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
