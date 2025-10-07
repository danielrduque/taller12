package com.example.demo;

public class HolaHilo extends Thread {

  public HolaHilo(String name) {
    super(name);
  }

  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("El sistema está activo - " + this.getName());
    }
  }

}
