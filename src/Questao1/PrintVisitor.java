package Questao1;

public class PrintVisitor implements Visitor {
    public void visit(Carro c){
        System.out.println(c.getCor());
        System.out.println(c.getModelo());
        System.out.println(c.getMarca());
    }
    public void visit (Onibus o){
        System.out.println(o.getQtd_lugares());
        System.out.println(o.getAno_fabricacao());
    }
    public void visit (Bicicleta b){
        System.out.println(b.getCor());
    }

}
