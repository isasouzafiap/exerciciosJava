package br.com.fiap;

public class UsaTelevisor {
    public static void main(String[] args) {
        Televisor televisor1 = new Televisor();
        televisor1.volume = 16;
        televisor1.canal = 5;
        televisor1.trocarCanal(30);
        televisor1.aumentarVolume();
        televisor1.diminuirVolume();
        System.out.println("Volume: " + televisor1.volume + "\n Canal: " + televisor1.canal );
    }
}
