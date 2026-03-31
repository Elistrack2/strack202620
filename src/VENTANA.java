import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VENTANA {
    private JPanel panel;
    private JTextField txtUrl;
    private JButton btninsetar;
    private JButton butnEliminar;
    private JButton btnCima;
    private JButton btnMostrar;
    private JTextArea txtListar;
    private  Pila pila1=new Pila();

    public VENTANA() {
        btninsetar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String url=txtUrl.getText();
                Post obj=new Post(url);
                pila1.push(obj);
                txtListar.setText(pila1.showAll());
            }
        });
        butnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Post eliminar=pila1.pop();
                    txtListar.setText(pila1.showAll());
                    JOptionPane.showMessageDialog(null,"se elimino"+eliminar.toString());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
        btnCima.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Post cima=pila1.peek();
                    txtListar.setText("la cima es "+cima.toString());
                }catch (Exception ex) {
                    JOptionPane.showMessageDialog(null,ex.getMessage());
                }
            }
        });
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListar.setText((pila1.showAll()));
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("VENTANA");
        frame.setContentPane(new VENTANA().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
