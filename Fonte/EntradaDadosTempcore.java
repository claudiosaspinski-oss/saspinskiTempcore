package tempcoreportugues;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author jcbrc
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EntradaDadosTempcore extends javax.swing.JApplet implements ActionListener{

    private static Tempcore tempcore;
    private String output;
    private Integer numTubos, tipoDeSaida;
    private Double dBarra, dTubo, compTubo, vBarra, vazao, h, C, Mn, tInicial,tAmbiente;
    JLabel numTubosLabel, dBarraLabel, tipoDeSaidaLabel;
    JLabel MnLabel, vBarraLabel, vazaoLabel, tInicialLabel, tAmbienteLabel;
    JLabel dTuboLabel, compTuboLabel, CLabel, hLabel;

    JTextField numTubosField, dBarraField, tipoDeSaidaField;
    JTextField MnField, vBarraField, vazaoField, tInicialField,tAmbienteField;
    JTextField dTuboField, compTuboField, CField, hField;

    JButton button;
    JPanel panel;

    public EntradaDadosTempcore() {

        //Container container = getContentPane();
        JFrame container = new JFrame();
        container.setSize(800, 600);
        panel = new JPanel();
        panel.setLayout(new GridLayout( 12 , 2 ));

        tInicialLabel = new JLabel ("temperatura de laminação(C) = ");
        panel.add (tInicialLabel);

        tInicialField = new JTextField ( 5 );
        panel.add (tInicialField);

        tAmbienteLabel = new JLabel ("temperatura do fluido(C) = ");
        panel.add (tAmbienteLabel);

        tAmbienteField = new JTextField ( 5 );
        panel.add (tAmbienteField);


        dBarraLabel = new JLabel ("diâmetro nominal do vergalhão(mm) = ");
        panel.add (dBarraLabel);

        dBarraField = new JTextField ( 5 );
        panel.add (dBarraField);

        //dBarraField.addActionListener(this);

        dTuboLabel = new JLabel ("diâmetro interno dos tubos(mm) = ");
        panel.add (dTuboLabel);

        dTuboField = new JTextField ( 5 );
        panel.add (dTuboField);


        compTuboLabel = new JLabel ("comprimento dos tubos(mm) = ");
        panel.add (compTuboLabel);

        compTuboField = new JTextField ( 5 );
        panel.add (compTuboField);


        numTubosLabel = new JLabel ("número de tubos por veio = ");
        panel.add (numTubosLabel);

        numTubosField = new JTextField ( 5 );
        panel.add (numTubosField);


        vBarraLabel = new JLabel ("velocidade da barra(m/s) = ");
        panel.add (vBarraLabel);

        vBarraField = new JTextField ( 5 );
        panel.add (vBarraField);


        vazaoLabel = new JLabel ("vazão de água por veio(m3/h) = ");
        panel.add (vazaoLabel);

        vazaoField = new JTextField ( 5 );
        panel.add (vazaoField);


        hLabel = new JLabel ("coeficiente de convecção(tecle 0 p/ cálculo automático)(W/m2.K) = ");
        panel.add (hLabel);

        hField = new JTextField ( 5 );
        panel.add (hField);


        CLabel = new JLabel ("Teor de carbono(%) = ");
        panel.add (CLabel);

        CField = new JTextField ( 5 );
        panel.add (CField);

        MnLabel = new JLabel ("teor de Manganes(%) = ");
        panel.add (MnLabel);

        MnField = new JTextField ( 5 );
        panel.add (MnField);

        tipoDeSaidaLabel = new JLabel ("tipo de saída }(0=grafica, 1=texto)");
        panel.add (tipoDeSaidaLabel);

        tipoDeSaidaField = new JTextField ( 5 );
        panel.add (tipoDeSaidaField);

        container.setLayout ( new FlowLayout() );
        container.add ( panel );

        button = new JButton ( "OK" );
        container.add ( button );
        button.addActionListener(this);
        container.setVisible(true);

    }
    
    public static void main (String[] args){
        
        new EntradaDadosTempcore();
    }

    public void actionPerformed (ActionEvent e){


        try {

            tInicial = Double.parseDouble (tInicialField.getText());
            dBarra = Double.parseDouble (dBarraField.getText());
            dTubo = Double.parseDouble (dTuboField.getText());
            compTubo = Double.parseDouble (compTuboField.getText());
            numTubos = Integer.parseInt (numTubosField.getText());
            vBarra = Double.parseDouble (vBarraField.getText());
            vazao = Double.parseDouble (vazaoField.getText());
            h = Double.parseDouble (hField.getText());
            C = Double.parseDouble (CField.getText());
            Mn = Double.parseDouble (CField.getText());
            tAmbiente = Double.parseDouble (tAmbienteField.getText());
            tipoDeSaida = Integer.parseInt (tipoDeSaidaField.getText());



         if ( button == e.getSource()){

             tempcore = new Tempcore(dBarra, vazao, vBarra, tInicial, tAmbiente, dTubo, compTubo, numTubos, h, C, Mn);

             if (tipoDeSaida == 0){
            tempcore.refriamentoTempera();

            tempcore.resultados();
        }
        else{
            tempcore.refriamentoTempera();
            tempcore.refriamentoRevenido();
            resultado();
            JOptionPane.showMessageDialog(null,output,"resultados",JOptionPane.INFORMATION_MESSAGE);

        }
            }
          
            
         }        

         catch ( NumberFormatException numberFormatException ) {
            JOptionPane.showMessageDialog (null, " Use ponto como separador de decimal , confira outros erros na entrada de dados" ,
                    "Formatação inválida ", JOptionPane.ERROR_MESSAGE);}
         

    }

        public void resultado(){

            output = "temperatura de equalizacao (C) = " + arr2 (tempcore.getTemperaturaRevenido()) + "\n";
            output += "Espessura da camada totalmente temperada(mm) = " + arr3 (tempcore.getCamadaTotalmenteTemperada()) + "\n";
            output += "Espessura da camada parcialmente temperada(mm) = " + arr3 (tempcore.getCamadaParcialmenteTemperada()) + "\n";
            output += "Limite de escoamento (kg/mm2) = " + arr3 (tempcore.limiteEscoamento()) + "\n";
            //tempcore.refriamentoTempera();
            output += " Temperatura superficial da barra após têmpera(C) = " + arr2 (tempcore.getTemperaturaSuperficie()) + "\n";
            
            /*output += "largura do canal de friso a friso = " + arr2 (cilindro.larguraFrisoaFriso()) + "\n";
            output += "espessura na base do friso = " + arr2 (cilindro.espessuraFriso()) + "\n";
            output += "Espaçamento das nervuras = " + arr1 ((nervura.circunferencia() / nervura.getNumeroDeNervuras())) + "\n";
            output += "Numero de nervuras = " + nervura.getNumeroDeNervuras() + "\n";
            output += "Altura média das nervuras = " + arr1 (nervura.profundidadeMediaIntegral()) + "\n";
            output += "Largura da base da nervura = " + arr2 (nervura.larguraMaxBaseNervura()) + "\n";
            output += "ângulo das nervuras em relação ao eixo = " + arr1 (180.0 / Math.PI * nervura.inclinacaoNervura()) + "\n";
            output += "numero de entradas = " + nervura.getEntradas() + "\n";
            output += "Gap = " + arr1 (nervura.gap()) + "\n";
            output += "Peso linear = " + arr3 ( pesoLinear ) + "\n";
*/
        }

     private double arr3( double x ){

        return Math.floor( 1000 * x + 0.005) / 1000;
    }

     private double arr2( double x ){

        return Math.floor( 100 * x + 0.05) / 100;
    }

     private double arr1 ( double x ){

        return Math.floor( 10 * x + 0.5) / 10;
    }

     public static Tempcore getTempcore(){

         return tempcore;
     }
}
