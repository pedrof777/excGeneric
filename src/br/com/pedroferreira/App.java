package br.com.pedroferreira;

import br.com.pedroferreira.domain.Carros;
import br.com.pedroferreira.domain.Economico;
import br.com.pedroferreira.domain.Esportivo;
import br.com.pedroferreira.domain.Utilitario;
import br.com.pedroferreira.domain.generic.GenericList;

/**
 * @author Pedro Ferreira
 */

public class App {

  static void main(String args[]){
    GenericList<Carros> garagem = new GenericList<>();

    garagem.add(new Utilitario("Fiorino"));
    garagem.add(new Esportivo("Ferrari"));
    garagem.add(new Economico("Uno"));
    garagem.read();
  }
}
