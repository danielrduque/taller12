package com.example.demo;

public class ConductorHilo extends Thread {
  public ConductorHilo(String name) {
    super(name);
  }

  @Override
  public void run() {
    System.out.println("Conductor " + this.getName() + " en ruta");
  }
}
