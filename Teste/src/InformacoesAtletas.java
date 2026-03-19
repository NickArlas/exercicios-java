public class InformacoesAtletas {

    public void imprimeExclusivosAtleta(Atleta a) {

        if (a instanceof Nadador) {
            Nadador n = (Nadador) a;
            System.out.println("É um nadador, e sua categoria é " + n.getCategoria());
        } 
        else if (a instanceof Corredor) {
            Corredor c = (Corredor) a;
            System.out.println("É um corredor, e o peso deste corredor é " + c.getPeso());
        } 
        else {
            System.out.println("Tipo de atleta desconhecido.");
        }
    }

    public void imprimeInformacoesAtleta(Atleta a) {
        a.imprimeInfo();
        imprimeExclusivosAtleta(a);
    }
}