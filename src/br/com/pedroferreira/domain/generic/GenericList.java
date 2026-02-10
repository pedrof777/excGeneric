package br.com.pedroferreira.domain.generic;

import br.com.pedroferreira.domain.Carros;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Pedro Ferreira
 */

public class GenericList <T extends Carros>{
  private List<T> carros = new ArrayList<>();

  public void add(T carro){
    carros.add(carro);
  }

  public void read(){
    carros.forEach((c) -> c.info());
  }
}
