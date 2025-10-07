package com.example.demo;

public class SensorHilo extends Thread {
  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println("Leyendo temperatura...");
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.out.println("Sensor interrumpido");
        return;
      }
    }
  }
}
