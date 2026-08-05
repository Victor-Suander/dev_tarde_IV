import com.sun.tools.javac.Main;

public class Bicicleta extends Main {

    public String marca;
    public String modelo;
    public String cor;

    @Override
    public String toString() {
        return "bicicleta{" +
                "  \n marca='" + marca + '\'' +
                ", \n modelo='" + modelo + '\'' +
                ", \n cor='" + cor + '\'' +
                '}';
    }

    public Bicicleta(String marca, String modelo, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
    }

    public String pedalarBi(){

        return  "Pedalando!";
    }
    public String freiarBi(){

        return  "Freiando Bicicleta";
    }

}
