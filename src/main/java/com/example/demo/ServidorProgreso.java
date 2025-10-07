package com.example.demo;

public class ServidorProgreso extends Thread {
  public ServidorProgreso(String name) {
    super(name);
  }

  @Override
  public void run() {
    for (int p = 1; p <= 100; p += 10) {
      System.out.println(this.getName() + " progreso: " + p + "%");
      try {
        Thread.sleep(100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        return;
      }
    }
  }
}
