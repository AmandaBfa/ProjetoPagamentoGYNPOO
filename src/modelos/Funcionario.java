/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author PUC
 */
public class Funcionario {
    //atributos
    private String matricula = "";
    private String nome = "";
    private int dependentes = 0;
    private float salario = 0;
    private float gratificacao = 0;
    
    //get e set

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nomee) {
        this.nome = nomee;
    }

    public int getDependentes() {
        return dependentes;
    }

    public void setDependentes(int dependentes) {
        this.dependentes = dependentes;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }

    public float getGratificacao() {
        return gratificacao;
    }

    public void setGratificacao(float gratificacao) {
        this.gratificacao = gratificacao;
    }
    
    //metodos
    public float calcularSalarioBruto(){
        return salario + gratificacao;
    }
    public float calcularDescontoINSS(){
        float bruto = calcularSalarioBruto();
        if(bruto <= 1412.00) return (float)(bruto * 0.075);
        if(bruto <= 2666.68) return (float)(bruto * 0.09);
        if(bruto <= 4000.03) return (float) (bruto * 0.12);
        return (float) (bruto * 0.14);
    }
    public float calcularDescontoIRPF(){
        float bruto = calcularSalarioBruto();
        float inss = calcularDescontoINSS();
        float descontoDependentes = (float) (dependentes * 123.00);
        float irpf = bruto - inss - descontoDependentes;
        if (irpf <= 2259.20) return 0;
        if (irpf <= 2826.21) return (float) (irpf * 0.075);
        if (irpf <= 3751.05) return (float) (irpf * 0.15);
        if(irpf <= 4664.68) return (float) (irpf * 0.225);
        return (float) (irpf * 0.275);
    }
    public float calcularSalarioLiquido(){
        float bruto = calcularSalarioBruto();
        float inss = calcularDescontoINSS();
        float irpf = calcularDescontoIRPF();
        return bruto - inss - irpf;
    }
    public void exibirContracheque(){
        float bruto = calcularSalarioBruto();
        float inss = calcularDescontoINSS();
        float descontoDependentes = (float) (dependentes * 123.00);
        float irpf = calcularDescontoIRPF();
        float liquido = calcularSalarioLiquido();
    }
}
