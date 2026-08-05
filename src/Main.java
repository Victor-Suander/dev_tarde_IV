//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Carro carro =
            new Carro(
                    "Volksvagem",
                    "Fox",
                    "Preto",
                    "2026"
            );
    IO.println(carro);
    IO.println(carro.ligarCarro());
    IO.println(carro.acelerarCarro());

    IO.println();
    IO.println();

    Caminhao caminhao =
            new Caminhao(
                    "Ford",
                    "F4000",
                    "Branco",
                    "2004"
            );

    IO.println(caminhao);
    IO.println(caminhao.ligarCaminhao());
    IO.println(caminhao.acelerarCaminhao());

    IO.println();
    IO.println();

    Moto moto =
            new Moto(
                    "Honda",
                    "Fan-150-mix",
                    "Preto",
                    "2012"
            );

    IO.println(moto);
    IO.println(moto.ligarMoto());
    IO.println(moto.acelerarMoto());

    IO.println();
    IO.println();


    Bicicleta bicicleta =
            new Bicicleta(
                    "BMX",
                    "BMX-1000",
                    "Preto-Branco"
            );


    IO.println(bicicleta);
    IO.println(bicicleta.pedalarBi());
    IO.println(bicicleta.freiarBi());

}
