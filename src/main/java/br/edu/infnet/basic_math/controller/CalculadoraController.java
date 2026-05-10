package br.edu.infnet.basic_math.controller;

import org.springframework.web.bind.annotation.RestController;

import br.edu.infnet.basic_math.dto.CalculadoraDTO;
import br.edu.infnet.basic_math.service.CalculadoraService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {

  private final CalculadoraService calculadoraService;

  public CalculadoraController(CalculadoraService calculadoraService) {
    this.calculadoraService = calculadoraService;
  }

  @GetMapping("/somar")
  public double somar(@RequestParam double num1, @RequestParam double num2) {
    return calculadoraService.somar(num1, num2);
  }

  @PostMapping("/somar")
  public double somar(@RequestBody CalculadoraDTO calculadora) {
    return calculadoraService.somar(calculadora.getNum1(), calculadora.getNum2());
  }

  @GetMapping("/subtrair")
  public double subtrair(@RequestParam double num1, @RequestParam double num2) {
    return calculadoraService.subtrair(num1, num2);
  }

  @PostMapping("/subtrair")
  public double subtrair(@RequestBody CalculadoraDTO calculadora) {
    return calculadoraService.subtrair(calculadora.getNum1(), calculadora.getNum2());
  }

  @GetMapping("/multiplicar")
  public double multiplicar(@RequestParam double num1, @RequestParam double num2) {
    return calculadoraService.multiplicar(num1, num2);
  }

  @PostMapping("/multiplicar")
  public double multiplicar(@RequestBody CalculadoraDTO calculadora) {
    return calculadoraService.multiplicar(calculadora.getNum1(), calculadora.getNum2());
  }

  @GetMapping("/dividir")
  public double dividir(@RequestParam double num1, @RequestParam double num2) {
    return calculadoraService.dividir(num1, num2);
  }

  @PostMapping("/dividir")
  public double dividir(@RequestBody CalculadoraDTO calculadora) {
    return calculadoraService.dividir(calculadora.getNum1(), calculadora.getNum2());
  }

}