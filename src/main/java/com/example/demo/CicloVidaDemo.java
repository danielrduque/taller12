package com.example.demo;

public class CicloVidaDemo {
  public static void mostrarEstados(Thread t) {
    System.out.println("Estado actual de " + t.getName() + ": " + t.getState());
  }
}
