package br.com.fiap;

public class UsaArCondicionado {
    public static void main(String[] args) {
        ArCondicionado arcondicionado1 = new ArCondicionado();
        arcondicionado1.temperatura = 20;
        arcondicionado1.modo = "frio";
        arcondicionado1.trocarModo("quente");
        arcondicionado1.aumentarTemperatura();
        arcondicionado1.diminuirTemperatura();
        System.out.println("Temperatura: " + arcondicionado1.temperatura + "\n Modo: " + arcondicionado1.modo);
    }

}
