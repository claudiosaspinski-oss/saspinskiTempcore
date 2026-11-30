package tempcoreportugues;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
public class JanelaGraficaTempcore extends JPanel{
    
    int escala1, escala2, comparador;
    double size, luz, fatorNeutro;
    float linha;
    Font fonte;
    Color c;

    
    /** Creates a new instance of JanelaGrafica */
    public JanelaGraficaTempcore() {  
        
        size = 1;        
        escala1 = (int) ( 600.0 / size );
        escala2 = 3;
        linha = (float) (2.0 / 1.0);      
        fonte = new Font ("Monospaced",Font.PLAIN,20);
        
        
    }
    
    public void paintComponent (Graphics g){
         
         //try{    
            
        super.paintComponent ( g );  
        
        Graphics2D g2d = ( Graphics2D ) g; 
        
        g2d.translate ( 450 , 350 ); 
        
        g2d.setFont(fonte); 
              
        g2d.setStroke(new BasicStroke(linha));
        g2d.scale( escala2 , escala2 ); 
        
        for (int i = 1; i<=EntradaDadosTempcore.getTempcore().camadas();i++){
            
            c = new Color(EntradaDadosTempcore.getTempcore().vermelho()[i],EntradaDadosTempcore.getTempcore().verde()[i],EntradaDadosTempcore.getTempcore().azul()[i]);
            g2d.setColor(c);  
            g2d.drawOval( -EntradaDadosTempcore.getTempcore().raio()[i], -EntradaDadosTempcore.getTempcore().raio()[i], 2*EntradaDadosTempcore.getTempcore().raio()[i], 2*EntradaDadosTempcore.getTempcore().raio()[i]);
        }
        
             
        
        
        
        
       
        
       
        
      
        
        //g2d.draw(TesteColina.colina1); 
        //g2d.draw(TesteColina.marcas1); 
         
    
}    
}
