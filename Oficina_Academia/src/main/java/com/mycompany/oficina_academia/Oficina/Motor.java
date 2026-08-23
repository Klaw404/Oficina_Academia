package com.mycompany.oficina_academia.Oficina;

public class Motor {
    private String potencia;
    private String tipoCombustivel;
    
    public Motor(String potencia, String tipoCombustivel){
        this.potencia = potencia;
        this.tipoCombustivel = tipoCombustivel;
    }
    
    public String getPotencia(){
        return potencia;
    }

    public void setPotencia(String potencia){
        this.potencia = potencia;
    }

    public String getTipoCombustivel(){
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel){
        this.tipoCombustivel = tipoCombustivel;
    }

    @Override
    public String toString(){
        return "Motor [Potência: " + potencia + ", Combustível: " + tipoCombustivel + "]";
    }
}
