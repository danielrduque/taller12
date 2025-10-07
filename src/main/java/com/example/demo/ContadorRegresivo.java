package com.example.demo;

public class ContadorRegresivo extends Thread {
  private final int from;

  public ContadorRegresivo(String name, int from) {
    super(name);
    this.from = from;
  }

  @Override
  public void run() {
    for (int i = from; i >= 1; i--) {
      System.out.println(this.getName() + " - " + i);
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return;
      }
    }
  }
}
