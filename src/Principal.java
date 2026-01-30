import Alura.ScreenMatch.Calculos.CalculadoraDeTempo;
import Alura.ScreenMatch.Calculos.FiltroRecomendacao;
import Alura.ScreenMatch.Modelos.Episodio;
import Alura.ScreenMatch.Modelos.Filme;
import Alura.ScreenMatch.Modelos.Serie;
import Alura.ScreenMatch.Modelos.Titulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("O poderoso chefão", 1970);
        meuFilme.setDuracaoEmMinutos(180);
        System.out.println("Duração do filme: " + meuFilme.getDuracaoEmMinutos());

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(5);
        meuFilme.avalia(10);
        System.out.println("Total de avaliações: " + meuFilme.getTotalDeAvaliacoes());
        System.out.println(meuFilme.pegaMedia());

        Serie lost = new Serie("lost", 2000);
        lost.setNome("Lost");
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        System.out.println("Duração para maratonar Lost: " + lost.getDuracaoEmMinutos());

        Filme outroFilme = new Filme("Avatar", 2023);
        outroFilme.avalia(3);
        outroFilme.avalia(7);
        outroFilme.setDuracaoEmMinutos(200);

        Filme ultimoFilme = new Filme("titanic", 2003);
        ultimoFilme.avalia(10);
        ultimoFilme.avalia(8);
        ultimoFilme.avalia(7.5);
        ultimoFilme.setDuracaoEmMinutos(230);

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtra(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(lost);
        episodio.setTotalVisualizacoes(300);
        filtro.filtra(episodio);

        ArrayList<Titulo> listaDeFilmes = new ArrayList<>();
        listaDeFilmes.add(meuFilme);
        listaDeFilmes.add(outroFilme);
        listaDeFilmes.add(ultimoFilme);
        listaDeFilmes.add(lost);

        for (Titulo item : listaDeFilmes) {

            System.out.println(item);
            if(item instanceof Filme filme && filme.getClassificacao() > 2){
                System.out.println("nota: " + filme.getClassificacao());
            }

        }


        System.out.println("lista ordenada em ordem alfabetica:");
        Collections.sort(listaDeFilmes);
        System.out.println(listaDeFilmes);

        System.out.println("lista ordenada por ano:");
        listaDeFilmes.sort(Comparator.comparing(Titulo::getAnoDeLancamento));
        System.out.println(listaDeFilmes);

    }
}
