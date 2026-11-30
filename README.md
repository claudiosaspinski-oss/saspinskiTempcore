[desenhos.pdf](https://github.com/user-attachments/files/35646932/desenhos.pdf)
## Download

[Baixar a versão mais recente](https://github.com/claudiosaspinski-oss/saspinskiTempcore/releases/download/v1.0.0/TempcorePortugues.jar)


**Descrição do Programa**

Calcula por diferenças finitas o fluxo de calor por condução no aço, a partir de um brusco resfriamento com água em sua superfície. A maior incerteza está na estimativa do coeficiente *h* de troca térmica por convecção, função da vazão e turbulência do fluxo de água. O programa calcula um *h* (basta que o usuário digite *0* para esse item), de acordo com a vazão de água, a velocidade da barra e o diâmetro dos tubos. Assume-se que quanto maior for a velocidade da água em relação à da barra nos tubos (elas tem o mesmo sentido) maior é a troca térmica por convecção. Essa estimativa foi calibrada experimentalmente para alguns diâmetros de vergalhão, variando a vazão de água. 

Obviamente, para uma mesma vazão, a velocidade da água é tanto maior quanto mais estreito é o tubo em relação ao diâmetro do vergalhão. Mas ao mesmo tempo é preciso um mínimo de folga para que ele passe sem ser obstruído. 

Outra variável chave é o tempo de contato com a água, o que depende da velocidade da barra e do comprimento da linha de tubos. Quanto menor essa velocidade e maior o comprimento total da linha de tubos maior o tempo de contato e mais intenso o resfriamento.

O efeito desse resfriamento é temperar uma camada superficial do vergalhão, cuja temperatura chega a ficar menor que a da transformação martensítica durante o breve tempo de contato com a água. Uma vez saído dos tubos, o interior da barra, ainda com o calor inicial da laminação, aquece essa camada superficial, agindo como no processo de revenido. A espessura da camada de martensita revenida, (bem como a temperatura de revenido), em relação ao interior do vergalhão que não foi temperado, determina o limite de escoamento. 

O processo permite obter vergalhões com 50 kg/mm2 de escoamento a partir de aços de baixo carbono como o SAE 1012. 
