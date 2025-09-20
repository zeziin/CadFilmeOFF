package br.unisanta.cadfilme.model

interface FilmesDAO {
    fun adicionarFilme(filme: Filmes)
    fun obterFilmes(): List<Filmes>
    fun removerFilme(filme: Filmes)
}