import interfaces.*;
import adapter.*;
import Console.*;
import JOptionPane.*;

public class Application {

    private final AdaptadorDeEntrada input;
    private final AdaptadorGenerico output;

    public Application(IOFactory factory) {
        Input camInput = factory.createInput();
        Output camOutput = factory.createOutput();

        this.input = new AdaptadorDeEntrada(camInput);
        this.output = new AdaptadorDeSalida(camOutput);
    }

    public void run() {

        output.write("Enter your age:");
        Integer age = input.readInt();

        output.write("You entered age: " + age);

        output.write("Enter your name:");
        String name = input.readString();

        output.write("Hello " + name + ", age " + age);
    }

    public static void main(String[] args) {

        IOFactory tempFactory = new ConsoleIOFactory();
        Input tempInput = tempFactory.createInput();
        Output tempOutput = tempFactory.createOutput();

        tempOutput.write("Select interface type: (1) Console  (2) GUI");
        String choice = tempInput.read();

        IOFactory factory;

        if (choice.equals("2")) {
            factory = new JOptionPaneIOFactory();
        } else {
            factory = new ConsoleIOFactory();
        }

        Application app = new Application(factory);
        app.run();
    }
}