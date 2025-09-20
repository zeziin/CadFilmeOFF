package br.unisanta.cadfilme.model

class FilmesDAOimpl: FilmesDAO {

    companion object{
        val filmes = mutableListOf<Filmes>()
    }

    override fun adicionarFilme(filme: Filmes) {
        filmes.add(filme)
    }

    override fun obterFilmes(): List<Filmes> {
        return filmes
    }

    override fun removerFilme(filme: Filmes) {
        filmes.remove(filme)
    }

}