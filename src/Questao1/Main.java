package Questao1;

import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args) {
        Carro meuCarro= new Carro();
        meuCarro.setCor("Vermelho");
        meuCarro.setMarca("BMW");
        meuCarro.setModelo("nao sei");

        List<Veiculo> veiculos = new ArrayList<Veiculo>();
        veiculos.add(meuCarro);

        Visitor printVisitor = new PrintVisitor();
        for (Veiculo v: veiculos){
            veiculos.accept(printVisitor);
        }
    }
}
