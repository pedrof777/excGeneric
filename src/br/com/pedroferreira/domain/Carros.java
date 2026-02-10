package br.com.pedroferreira.domain;

/**
 * @author Pedro Ferreira
 */

public abstract class Carros {
  protected String modelo;

  public Carros( String modelo){
    this.modelo = modelo;
  }

  public abstract void info();
}
