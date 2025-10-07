package com.example.demo;

public class TemporizadorHilo extends Thread {
  private final int seconds;

  public TemporizadorHilo(String name, int seconds) {
    super(name);
    this.seconds = seconds;
  }

  @Override
  public void run() {
    long end = System.currentTimeMillis() + seconds * 1000L;
    while (System.currentTimeMillis() < end) {
      System.out
          .println(this.getName() + " ejecutando. Tiempo restante: " + (end - System.currentTimeMillis()) / 1000 + "s");
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.out.println(this.getName() + " interrumpido");
        return;
      }
    }
    System.out.println(this.getName() + " finalizó su temporizador");
  }
}
