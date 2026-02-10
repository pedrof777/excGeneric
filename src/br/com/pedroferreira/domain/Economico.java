package br.com.pedroferreira.domain;

/**
 * @author Pedro Ferreira
 */

public class Economico extends Carros{
  public Economico(String modelo){
    super(modelo);
  }

  @Override
  public void info() {
    System.out.println("Economico: " + modelo);
  }
}
