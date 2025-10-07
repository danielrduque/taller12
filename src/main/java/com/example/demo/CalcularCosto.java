package com.example.demo;

public class CalcularCosto extends Thread {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Calculando costo");
    }
  }
}
