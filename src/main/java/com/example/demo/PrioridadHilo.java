package com.example.demo;

public class PrioridadHilo extends Thread {
  private final String msg;

  public PrioridadHilo(String name, String msg) {
    super(name);
    this.msg = msg;
  }

  @Override
  public void run() {
    for (int i = 0; i < 5; i++) {
      System.out.println(this.getName() + " - " + msg + " (iteration " + i + ")");
    }
  }
}
