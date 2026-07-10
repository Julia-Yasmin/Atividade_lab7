package Questao2;

public class PDfexport implements Visitor{

    public void visit(Paragraph paragraph){
        System.out.println("Exportando parágrafo para PDF");
    }
    public void visit(Table table){
        System.out.println("Exportando tabela para PDF");
    }
    public void visit(Image image) {
        System.out.println("Exortando imagem para PDF");
    }
}

