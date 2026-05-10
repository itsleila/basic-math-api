package br.edu.infnet.basic_math.service;

import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

  public double somar(double num1, double num2) {
    return num1 + num2;
  }

  public double subtrair(double num1, double num2) {
    return num1 - num2;
  }

  public double multiplicar(double num1, double num2) {
    return num1 * num2;
  }

  public double dividir(double num1, double num2) {
    if (num2 == 0) {
      throw new IllegalArgumentException("Divisão por zero não é permitida.");
    }
    return num1 / num2;
  }
}
