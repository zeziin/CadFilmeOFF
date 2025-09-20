package br.unisanta.cadfilme.view

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.cadfilme.R
import br.unisanta.cadfilme.adapter.FilmesAdapter
import br.unisanta.cadfilme.model.Filmes
import br.unisanta.cadfilme.model.FilmesDAOimpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaFilmes : AppCompatActivity() {
    private lateinit var adapter: FilmesAdapter
    private val dao = FilmesDAOimpl()
    private lateinit var listaItemsParaAdapter: MutableList<Filmes>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_filmes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvFilmes = findViewById<RecyclerView>(R.id.rv_filmes)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)

        rvFilmes.layoutManager = LinearLayoutManager(this)
        listaItemsParaAdapter = dao.obterFilmes().toMutableList()
        adapter = FilmesAdapter(listaItemsParaAdapter, dao, context = this)
        rvFilmes.adapter = adapter

        fabVolta.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        val itensAtuaisizados = dao.obterFilmes().toMutableList()

        listaItemsParaAdapter.clear()
        listaItemsParaAdapter.addAll(itensAtuaisizados)
        adapter.notifyDataSetChanged()
    }


}