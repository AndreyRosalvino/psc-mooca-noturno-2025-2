package com.example;


public class Jogo {

    public static void main(String[] args) {
        Personagem cacador = new Personagem("Whinderson Nunes ", 1, 1, 1);
        Personagem soneca = new Personagem("Tirulipa ", 2, 2, 2);

        while(true){
        cacador.cacar();
        soneca.dormir();
        cacador.comer();
        cacador.dormir();
        soneca.dormir();
        cacador.cacar();
        cacador.cacar();
        soneca.dormir();
        cacador.cacar();
        System.out.println("========================");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ex) {
            }
        }
    }
    
}
