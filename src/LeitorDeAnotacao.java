import java.lang.reflect.Field;

public class LeitorDeAnotacao {

    public static void main(String[] args) {


        Class<?> classe = ClasseComAnotacao.class;


        if (classe.isAnnotationPresent(PrimeiraAnotacao.class)) {


            PrimeiraAnotacao anotacaoClasse = classe.getAnnotation(PrimeiraAnotacao.class);


            String nomeDaTabela = anotacaoClasse.value();


            System.out.println(" Nome da Tabela lido da Anotação da Classe: " + nomeDaTabela);
        } else {
            System.out.println(" A classe não possui a anotação @PrimeiraAnotacao.");
        }

        System.out.println("------------------------------------------");


        try {
            Field campoNome = classe.getDeclaredField("nome");
            if (campoNome.isAnnotationPresent(PrimeiraAnotacao.class)) {
                PrimeiraAnotacao anotacaoCampo = campoNome.getAnnotation(PrimeiraAnotacao.class);
                String valorCampo = anotacaoCampo.value();
                System.out.println(" Valor da Anotação do Campo 'nome': " + valorCampo);
            }
        } catch (NoSuchFieldException e) {
            System.out.println("Campo 'nome' não encontrado.");
        }
    }
}