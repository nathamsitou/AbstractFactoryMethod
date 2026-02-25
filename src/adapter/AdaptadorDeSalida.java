/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;

import interfaces.Output;

/**
 *
 * @author DAVID
 */
public class AdaptadorDeSalida implements AdaptadorGenerico {
private Output output;

    public AdaptadorDeSalida(Output output) {
        this.output = output;
    }

    @Override
    public void write(Object dato) {
       String message = String.valueOf(dato);
        output.write(message);
    }
    
}
