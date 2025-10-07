package com.example.demo;

public class RegistrarPaquete extends Thread {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Registrando paquete");
    }
  }
}
