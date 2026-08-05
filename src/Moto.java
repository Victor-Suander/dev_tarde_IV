import com.sun.tools.javac.Main;

public class Moto extends Main {


    public String marca;
    public String modelo;
    public String cor;
    public String versao;

    @Override
    public String toString() {
        return "moto{" +
                "  \n marca='" + marca + '\'' +
                ", \n modelo='" + modelo + '\'' +
                ", \n cor='" + cor + '\'' +
                ", \n versao='" + versao + '\'' +
                '}';
    }

    public Moto(String marca, String modelo, String cor, String versao) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.versao = versao;
    }

    public String acelerarMoto(){

        return  "Acelerando Moto!";
    }
    public String freiarMoto(){

        return  "Freiando Moto!";
    }
    public String ligarMoto(){

        return  "Veiculo Ligado com Sucesso!";
    }
    public String desligarMoto(){
        return  "Veiculo Desligado com Sucesso!";
    }

}
