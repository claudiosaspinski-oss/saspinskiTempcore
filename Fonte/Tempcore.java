package tempcoreportugues;

/*
 * Tempcore.java
 *
 * Created on 8 de Mar�o de 2008, 16:44
 */

/**
 *
 * @author jcbrc
 */
import javax.swing.*;
public class Tempcore {

    private boolean [] austenita;
    private int numeroCamadas, numeroCanhoes;
    private double diametroBarra, diametroInterno, h, k, ms, pesoEspecifico, tAmbiente,
                   velocidadeBarra, vazaoAgua, velocidadeAgua, temperaturaInicial, temperaturaRevenido,
                   comprimentoLinha, areaCoroa, deltaVelocidade, deltaT, deltaX, calorTransformacao,
                   tempoTotal, massaTot, massaPerlita, massaMartensita, alfa2, comprimentoCanhao,
                   C, Mn, Ms, Mf, camadaTotTemp, camadaParcTemp, temperaturaSuperficie;
    private double [] temperatura, areaLateral, diametroCamada, areaCamada, massa, tTransf;
    private JanelaSaidaTempcore janela;
    
    /** Creates a new instance of Tempcore */
    public Tempcore(Double diaB, Double vAgua, Double vBarra, Double tInit, Double tAmb, Double dTubo, Double compTubo, Integer nTubos, Double h, Double C, Double Mn ) {
        
        setDiametroBarra(diaB);
        setComprimentoTubos(compTubo);               
        setVelocidadeBarra(vBarra);
        setDiametroInterno(dTubo);
        setNumeroCanhoes(nTubos);
        setComprimentoLinha();
        setVazaoAgua(vAgua);
        setTInicial(tInit);
        setCarbono(C);
        setManganes(Mn);
        setH(h);
        setMs();
        setAmbiente(tAmb);

        temperatura = new double [100];
        areaLateral = new double [100];
        diametroCamada = new double [100];
        areaCamada = new double [100];        
        massa = new double[100];
        austenita = new boolean [100];
        tTransf = new double [100];
        setCondicoesIniciais();
        
        
    }
    
    public void setCondicoesIniciais(){
        
        pesoEspecifico = 7850;        
        numeroCamadas = 80;
        diametroCamada[0] = 0;
        deltaX = diametroBarra / 2 / numeroCamadas;
        massaTot = pesoEspecifico * Math.PI*diametroBarra*diametroBarra/4;
        for (int i = 1; i<=numeroCamadas; i++){
            temperatura[i] = temperaturaInicial;
            diametroCamada[i] = diametroBarra*i/(numeroCamadas);
            areaLateral[i] = Math.PI*diametroCamada[i];
            areaCamada[i] = Math.PI*(diametroCamada[i]*diametroCamada[i]-diametroCamada[i-1]*diametroCamada[i-1])/4;            
            massa[i] = pesoEspecifico * areaCamada[i];
            austenita[i] = true;
            tTransf[i] = 999;
        }
        
        
        areaCoroa = Math.PI*(diametroInterno*diametroInterno - diametroBarra*diametroBarra)/4;
        velocidadeAgua = vazaoAgua / areaCoroa;
        deltaVelocidade = velocidadeAgua - velocidadeBarra;

        if (h==0)
        h=20000 + 2500 * deltaVelocidade;

        //h=30000;
        tempoTotal = comprimentoLinha/velocidadeBarra;
        System.out.println(tempoTotal);  
        
    }
    
    public void refriamentoTempera(){
        
        deltaT = 0.0001;
        double deltaT1 = deltaT;
        double soma=0, media=0;
        for (double tempo = deltaT; tempo<tempoTotal; tempo+=deltaT){
            
            double condutibilidade = condutibilidade( temperatura[numeroCamadas]);
            double calorEspecifico = calorEspecifico(temperatura[numeroCamadas],numeroCamadas);
            double deltaTeta = temperatura[numeroCamadas-1]-temperatura[numeroCamadas];
            double deltaTetaExt = temperatura[numeroCamadas] - tAmbiente;
            double q1 = h*areaLateral[numeroCamadas]*deltaTetaExt*deltaT1;
            double q2 = condutibilidade*areaLateral[numeroCamadas-1]*deltaTeta*deltaT1/deltaX;
            
            temperatura[numeroCamadas] += (q2 - q1) / (massa[numeroCamadas]*calorEspecifico);
            if(temperatura[numeroCamadas] < Ms )
                    austenita[numeroCamadas] = false;
            
            for (int i = numeroCamadas-1; i>1; i--){

                if(temperatura[i] < Ms )
                    austenita[i] = false;
                condutibilidade = condutibilidade( temperatura[i]);
                calorEspecifico = calorEspecifico(temperatura[i],i);
                //alfa2 = Math.pow(condutibilidade/(calorEspecifico * massa[i]) , 2);
                double deltaTeta1 = temperatura[i-1]-temperatura[i];
                double deltaTeta2 = temperatura[i]-temperatura[i+1];
                q1 = condutibilidade*areaLateral[i-1]*deltaTeta1*deltaT1/deltaX;
                q2 = condutibilidade*areaLateral[i]*deltaTeta2*deltaT1/deltaX;
                //temperatura[i] += (deltaTeta1 - deltaTeta2) / (deltaX*deltaX)*alfa2*deltaT1;
                temperatura[i] += (q1 - q2) / (massa[i]*calorEspecifico);
               
            }
            condutibilidade = condutibilidade( temperatura[1]);
            calorEspecifico = calorEspecifico(temperatura[1],1);
            deltaTeta = temperatura[1]-temperatura[2];
            q2 = condutibilidade*areaLateral[1]*deltaTeta*deltaT1/deltaX;
            temperatura[1] -= q2 / (massa[1]*calorEspecifico);
            
        }
        camadaParcTemp = 0;
        for (int i = numeroCamadas; i>=1; i--){

            if (austenita[i] == false)
                camadaParcTemp = camadaParcTemp + deltaX;
        }

        camadaTotTemp = 0;
        for (int i = numeroCamadas; i>=1; i--){

            if (temperatura[i] < Mf)
                camadaTotTemp = camadaTotTemp + deltaX;
        }

        temperaturaSuperficie = temperatura[numeroCamadas];
        
        for (int i = numeroCamadas; i>=1; i--){

            if (temperatura[i] < Ms)
                massaMartensita += massa[i];
            //else if (temperatura[i] >= Mf && temperatura[i] < Ms)
            //    massaBainitaInferior += massa[i];
            //else if (temperatura[i] >= Ms && temperatura[i] < 700 )
             //   massaBainitaSuperior += massa[i];
            else
                massaPerlita += massa[i];
        
    }
    }
    
    public void refriamentoRevenido(){
        
        calorTransformacao();System.out.println(calorTransformacao);
        double deltaT1 = deltaT;
        h = 100;
        double q0 = 0;
        for (double tempo = deltaT; tempo<5; tempo+=deltaT){

            double condutibilidade = condutibilidade( temperatura[numeroCamadas]);
            double calorEspecifico = calorEspecifico(temperatura[numeroCamadas],numeroCamadas);
            double deltaTeta = temperatura[numeroCamadas-1]-temperatura[numeroCamadas];
            double deltaTetaExt = temperatura[numeroCamadas] - 25;
            double q1 = h*areaLateral[numeroCamadas]*deltaTetaExt*deltaT1;
            double q2 = condutibilidade*areaLateral[numeroCamadas-1]*deltaTeta*deltaT1/deltaX;
            
            temperatura[numeroCamadas] += (q2 - q1) / (massa[numeroCamadas]*calorEspecifico);
            
            
            for (int i = numeroCamadas-1; i>1; i--){

                if (temperatura[i] < 700)
                    austenita[i] = false;

                if (austenita[i] == false && tTransf[i] == 999)
                    tTransf[i] = 0;

                if (tTransf[i] < 2){
                    tTransf[i] += deltaT1;
                    q0 = calorTransformacao / ( 2.0 / deltaT1 );
                }
                else
                    q0 = 0;


                condutibilidade = condutibilidade( temperatura[i]);
                calorEspecifico = calorEspecifico(temperatura[i],i);
                //alfa2 = Math.pow(condutibilidade/(calorEspecifico * massa[i]) , 2);
                double deltaTeta1 = temperatura[i-1]-temperatura[i];
                double deltaTeta2 = temperatura[i]-temperatura[i+1];
                q1 = condutibilidade*areaLateral[i-1]*deltaTeta1*deltaT1/deltaX;
                q2 = condutibilidade*areaLateral[i]*deltaTeta2*deltaT1/deltaX;
                temperatura[i] += q0 / calorEspecifico + (q1 - q2) / (massa[i]*calorEspecifico);
                //temperatura[i] += (deltaTeta2 - deltaTeta1) / (deltaX*deltaX)*alfa2*deltaT1;

            }

            if (temperatura[1] < 700)
                    austenita[1] = false;

                if (austenita[1] == false && tTransf[1] == 999)
                    tTransf[1] = 0;

                if (tTransf[1] < 2){
                    tTransf[1] += deltaT1;
                    q0 = calorTransformacao / ( 2.0 / deltaT1 );
                }
                else
                    q0 = 0;
            condutibilidade = condutibilidade( temperatura[1]);
            calorEspecifico = calorEspecifico(temperatura[1],1);
            deltaTeta = temperatura[1]-temperatura[2];
            q2 = condutibilidade*areaLateral[1]*deltaTeta*deltaT1/deltaX;
            temperatura[1] -= ( q2 /(massa[1]*calorEspecifico) - q0 / calorEspecifico) ;
            
            
        }

        temperaturaRevenido = 0;

       // for (int i = 1; i<= numeroCamadas; i++){
        //    soma += temperatura[i];
        //System.out.println(soma);
      //  }

        for (int i=1; i<=numeroCamadas; i++){

            temperaturaRevenido += temperatura[i]*massa[i];

        }
        temperaturaRevenido = temperaturaRevenido / massaTot;
        
        
    }
    
    public void resultados(){
           
        janela = new JanelaSaidaTempcore();
        //for (int i=1; i<=numeroCamadas; i++){
            
            //System.out.println(temperatura[numeroCamadas]);
      //}
    }
    
    
    public void setDiametroBarra(double diaB){
        
        if (diaB > 0){
        diametroBarra = diaB/1000;
        //return diametroBarra;
        }
        
        else {
            JOptionPane.showMessageDialog(null,"","valor inv�lido de di�metro da barra",JOptionPane.INFORMATION_MESSAGE);
            //return 0;
        }
    }
    
    public void setComprimentoTubos(Double compTubo){
        
        comprimentoCanhao = compTubo / 1000;
        
    }

    public void setComprimentoLinha(){
       
            comprimentoLinha=numeroCanhoes*comprimentoCanhao;
       
    }
    
        
    public void setVelocidadeBarra(double vBarra){
        
        if (vBarra > 0){
        velocidadeBarra = vBarra;
        //return velocidadeBarra;
        }
        
        else {
            JOptionPane.showMessageDialog(null,"","valor inv�lido de velocidade da barra",JOptionPane.INFORMATION_MESSAGE);
            //return 0;
        }
    }
    
    public void setDiametroInterno(double dTubos){
        
        diametroInterno = dTubos / 1000;
    }
    
    public void setNumeroCanhoes(Integer nTubos){
                       
        numeroCanhoes = nTubos;
            
    }
    
    public void setVazaoAgua(double vAgua){
        
        if (vAgua > 0){
        vazaoAgua = vAgua/3600/numeroCanhoes;
        //return vazaoAgua;
        }
        
        else {
            JOptionPane.showMessageDialog(null,"","valor inv�lido de vaz�o de �gua",JOptionPane.INFORMATION_MESSAGE);
            //return 0;
        }
    }

    public void setTInicial(Double tInit){

        temperaturaInicial = tInit;
    }

    public void setH(Double coef){

        h = coef;
    }

    public void setCarbono(Double carb){

        C = carb;
    }


    public void setManganes(Double Mang){

        Mn = Mang;
    }

    public void setMs(){

        Ms = 539 - 423 * C - 30.4 * Mn;
        Mf = Ms - 121;
    }

    public void setAmbiente(Double tAmb){

            tAmbiente = tAmb;

            }
    
     public double calorEspecifico( double t, int i ){

        /* double a;

         if ( C < 0.6)
           a = 1.58 * C;

         else
           a = 1;

        if ( t > (Ms+Mf)/2)
         return 600;

        else
            return Math.max((-948 + 1.923 * ( t + 273 )) * a , 500);
        */
         double cp=0;

         if(austenita[i])
             cp=600;
         else
             cp = ((878 - 450) / 950) * t + 450;

         return cp;
    }
    
    public double condutibilidade( double t ){
        
        if ( t > 800 )
            return 33;
        else
            return 59 - 0.04 * t ;
        
    }

    public void calorTransformacao(){

        double calorTransformacaoPerlita, calorTransformacaoFerrita;

        calorTransformacaoFerrita = 15000;
        //calorTransformacaoPerlita = (0.83-0.64)/(0.36-0.17)*(C-0.17)+0.64;
        //if (C < 0.36)
         //   calorTransformacaoPerlita = (83000-64000)/(0.36-0.17)*(C-0.17)+64000;
       // else
            calorTransformacaoPerlita = 85000;

       calorTransformacao = ( C * calorTransformacaoPerlita + (0.8-C)*calorTransformacaoFerrita ) / 0.8;
       // calorTransformacao = calorTransformacaoPerlita;
    }
    
    public int[] raio(){
        
        int raio[] = new int[100];
        
        for (int i = 1; i<numeroCamadas; i++){
            
            raio[i] = (int) ( 10000 * diametroCamada[i] / 2 );
        }
        return raio;
    }
    
    public int[] vermelho(){
        
        int red[] = new int[100];
        for (int i = 1; i<=numeroCamadas; i++){
            
           /* if (temperatura[i] < 500)
                red[i] = 0;
            else if (temperatura[i] < 755)
                red[i] = (int)( temperatura[i] - 500 );
            else 
                red[i] = 255;
            */

            if (austenita[i])
                red[i] = 255;
            else if (temperatura[i] < Mf)
                red[i] = 0;
            else
                red[i] = 100;
        }
        return red;
    }
    
    public int[] verde(){
        
        int green[] = new int[100];
        for (int i = 1; i<=numeroCamadas; i++){
            
          /*  if (temperatura[i] < 755)
                green[i] = 0;
            else if (temperatura[i] < 1010)
                green[i] = (int)( temperatura[i] - 755 );
            else
                green[i] = 255;
          */
            green[i] = 0;
        }
        return green;
    }
    
    public int[] azul(){
        
        int blue[] = new int[100];
        for (int i = 1; i<=numeroCamadas; i++){
            
          /*  if (temperatura[i] < 1010)
                blue[i] = 0;
            else if (temperatura[i] < 1265)
                blue[i] = (int)( temperatura[i] - 1010 );
            else
                blue[i] = 255;
            */

            blue[i] = 0;
        }
        return blue;
    }
    
    public int camadas(){
        
        return numeroCamadas;
    }

    public Double getTemperaturaSuperficie(){

        return temperaturaSuperficie;
    }

    public Double getCamadaParcialmenteTemperada(){

        //double soma = 0;
        //for (int i = numeroCamadas; i>=1; i--){

        //    if (austenita[i] == false)
         //       soma = soma + deltaX;

       
      //  }

        return camadaParcTemp * 1000;
    }

    public Double getCamadaTotalmenteTemperada(){

        //double soma = 0;
        //for (int i = numeroCamadas; i>=1; i--){

        //    if (temperatura[i] < Mf)
        //        soma = soma + deltaX;
        //}

        return camadaTotTemp * 1000;
    }

    public double getTemperaturaRevenido(){

       // double soma = 0;

       // for (int i = 1; i<= numeroCamadas; i++){
        //    soma += temperatura[i];
        //System.out.println(soma);
      //  }

       // for (int i=1; i<=numeroCamadas; i++){

       //     soma += temperatura[i]*massa[i];
       // }

       return temperaturaRevenido;

       // return soma / numeroCamadas;

    }

   
    public double limiteEscoamento(){

        double LEMartensita = (Math.exp(-0.0000025*Math.pow(temperaturaRevenido,2)))*Math.pow( C , 0.5 ) * 350;
       // double LEBainitaInferior = Math.pow( C , 0.5 ) * 140;
       // double LEBainitaSuperior = Math.pow( C , 0.5 ) * 105;
        double LEPerlita = (Math.exp(-0.0000025*Math.pow(700,2)))*Math.pow( C , 0.5 ) * 350;
        
        //double massaBainitaInferior = 0;
       // double massaBainitaSuperior = 0;
       

     //           }

        return (massaMartensita * LEMartensita + massaPerlita * LEPerlita)
                /massaTot;
    }
    
}
