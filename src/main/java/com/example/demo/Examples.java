package com.example.demo;

public class Examples {
  public static void main(String[] args) throws InterruptedException {
    System.out.println("Ejercicio 1: Hola Hilo");
    HolaHilo saludo = new HolaHilo("Monitor-1");
    saludo.start();
    saludo.join();

    System.out.println("\nEjercicio 2: Dos tareas simultáneas");
    RegistrarPaquete r = new RegistrarPaquete();
    CalcularCosto c = new CalcularCosto();
    r.start();
    c.start();
    r.join();
    c.join();

    System.out.println("\nEjercicio 3: Hilo con parámetro");
    TransaccionesHilo t = new TransaccionesHilo("Cajero-1", 4);
    t.start();
    t.join();

    System.out.println("\nEjercicio 4: Hilos con nombre personalizado");
    ConductorHilo carlos = new ConductorHilo("Carlos");
    ConductorHilo luisa = new ConductorHilo("Luisa");
    ConductorHilo marta = new ConductorHilo("Marta");
    carlos.start();
    luisa.start();
    marta.start();
    carlos.join();
    luisa.join();
    marta.join();

    System.out.println("\nEjercicio 5: Pausa entre tareas (sensor)");
    SensorHilo sensor = new SensorHilo();
    sensor.start();
    sensor.join();

    System.out.println("\nEjercicio 6: Contador regresivo");
    ContadorRegresivo cr = new ContadorRegresivo("Crono", 10);
    cr.start();
    cr.join();

    System.out.println("\nEjercicio 7: Simulación de tareas concurrentes");
    PrepararPlato p = new PrepararPlato();
    AtenderPedido a = new AtenderPedido();
    p.start();
    a.start();
    p.join();
    a.join();

    System.out.println("\nEjercicio 8: Hilos con prioridad");
    PrioridadHilo alta = new PrioridadHilo("Alta", "tarea crítica");
    PrioridadHilo media = new PrioridadHilo("Media", "tarea normal");
    PrioridadHilo baja = new PrioridadHilo("Baja", "tarea baja");
    alta.setPriority(Thread.MAX_PRIORITY);
    media.setPriority(Thread.NORM_PRIORITY);
    baja.setPriority(Thread.MIN_PRIORITY);
    alta.start();
    media.start();
    baja.start();
    alta.join();
    media.join();
    baja.join();

    System.out.println("\nEjercicio 9: Ciclo de vida del hilo");
    Thread demo = new Thread(() -> System.out.println("Hilo en ejecución"), "DemoVida");
    CicloVidaDemo.mostrarEstados(demo);
    demo.start();
    CicloVidaDemo.mostrarEstados(demo);
    demo.join();
    CicloVidaDemo.mostrarEstados(demo);

    System.out.println("\nEjercicio 10: Hilos con parámetros múltiples");
    PedidoHilo pedido1 = new PedidoHilo("ClienteA", 101, 59.99);
    PedidoHilo pedido2 = new PedidoHilo("ClienteB", 102, 120.5);
    pedido1.start();
    pedido2.start();
    pedido1.join();
    pedido2.join();

    System.out.println("\nEjercicio 11: Temporizador de tareas");
    TemporizadorHilo timer = new TemporizadorHilo("Timer-1", 3);
    timer.start();
    timer.join();

    System.out.println("\nEjercicio 12: Simulación de carga paralela");
    ServidorProgreso s1 = new ServidorProgreso("Server-1");
    ServidorProgreso s2 = new ServidorProgreso("Server-2");
    ServidorProgreso s3 = new ServidorProgreso("Server-3");
    s1.start();
    s2.start();
    s3.start();
    s1.join();
    s2.join();
    s3.join();

    System.out.println("\nTodos los ejemplos completados.");
  }
}
