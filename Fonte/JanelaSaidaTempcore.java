package tempcoreportugues;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;


public class JanelaSaidaTempcore extends JFrame{
    
    Container container;   
    JanelaGraficaTempcore janela;
    
    /** Creates a new instance of JanelaSaida */
    public JanelaSaidaTempcore() {
        
        container = getContentPane();
        janela = new JanelaGraficaTempcore();
        container.add(janela);
        setSize(900,700);
        setVisible(true);
        
        
    }
    
}
