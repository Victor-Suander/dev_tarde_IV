import com.sun.tools.javac.Main;

public class Carro extends Main {

    public String marca;
    public String modelo;
    public String cor;
    public String versao;

    @Override
    public String toString() {
        return "carro{" +
                "  \n marca='" + marca + '\'' +
                ", \n modelo='" + modelo + '\'' +
                ", \n cor='" + cor + '\'' +
                ", \n versao='" + versao + '\'' +
                '}';
    }

    public Carro(String marca, String modelo, String cor, String versao) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.versao = versao;
    }


    public String acelerarCarro(){

        return  "Acelerando Carro!";
    }
    public String freiarCarro(){

        return  "Freiando Carro!";
    }
    public String ligarCarro(){

        return  "Veiculo Ligado com Sucesso!";
    }
    public String desligarCarro(){
        return  "Veiculo Desligado com Sucesso!";
    }

}
