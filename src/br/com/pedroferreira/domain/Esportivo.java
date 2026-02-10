package br.com.pedroferreira.domain;

/**
 * @author Pedro Ferreira
 */

public class Esportivo extends Carros{
  public Esportivo(String modelo){
    super(modelo);
  }

  @Override
  public void info() {
    System.out.println("Esportivo: " + modelo);
  }
}
