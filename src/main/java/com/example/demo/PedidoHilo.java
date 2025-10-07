package com.example.demo;

public class PedidoHilo extends Thread {
  private final int id;
  private final double total;

  public PedidoHilo(String name, int id, double total) {
    super(name);
    this.id = id;
    this.total = total;
  }

  @Override
  public void run() {
    System.out.println("Pedido " + id + " - Cliente: " + this.getName() + " - Total: " + total);
  }
}
