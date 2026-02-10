package br.com.pedroferreira.domain;

/**
 * @author Pedro Ferreira
 */

public class Utilitario extends Carros{
  public Utilitario (String modelo){
    super(modelo);
  }
  @Override
  public void info() {
    System.out.println("Utilitário: " + modelo );
  }
}
