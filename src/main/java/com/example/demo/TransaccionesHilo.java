package com.example.demo;

public class TransaccionesHilo extends Thread {
  private final int n;

  public TransaccionesHilo(String name, int n) {
    super(name);
    this.n = n;
  }

  @Override
  public void run() {
    for (int i = 1; i <= n; i++) {
      System.out.println(this.getName() + " procesa transacción " + i);
    }
  }
}
