/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adapter;
import interfaces.Input;
/**
 *
 * @author DAVID
 */
public class AdaptadorDeEntrada {
    private Input input;

    public AdaptadorDeEntrada(Input input) {
        this.input = input;
    }
    public Integer readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.read());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid integer:");
            }
        }
    }


   public Double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(input.read());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid decimal:");
            }
        }
    }

    public Boolean readBoolean() {
        return Boolean.parseBoolean(input.read());
    }

    public String readString() {
        return input.read();
    }
}
