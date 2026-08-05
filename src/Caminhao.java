import com.sun.tools.javac.Main;

public class Caminhao extends Main {



    public String marca;
    public String modelo;
    public String cor;
    public String versao;


    @Override
    public String toString() {
        return "Caminhao{" +
                "  \n marca='" + marca + '\'' +
                ", \n modelo='" + modelo + '\'' +
                ", \n cor='" + cor + '\'' +
                ", \n versao='" + versao + '\'' +
                '}';
    }

    public Caminhao (String marca, String modelo, String cor, String versao) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.versao = versao;
    }


    public String acelerarCaminhao(){

        return  "Acelerando Caminhão!";
    }
    public String freiarCaminhao(){

        return  "Freiando Caminhão!";
    }
    public String ligarCaminhao(){

        return  "Veiculo Ligado com Sucesso!";
    }
    public String desligarCaminhao(){
        return  "Veiculo Desligado com Sucesso!";
    }

}
