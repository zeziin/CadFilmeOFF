package br.unisanta.cadfilme.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.cadfilme.R
import br.unisanta.cadfilme.model.Filmes
import br.unisanta.cadfilme.model.FilmesDAOimpl

class MainActivity : AppCompatActivity() {

    private val dao = FilmesDAOimpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtTitulo = findViewById<EditText>(R.id.edt_titulo)
        val edtDescricao = findViewById<EditText>(R.id.edt_descricao)
        val edtUrlVideo = findViewById<EditText>(R.id.edt_linkvideo)
        val txv_avaliacao = findViewById<TextView>(R.id.txv_avaliacao)
        val sb_avaliacao = findViewById<SeekBar>(R.id.sb_avaliacao)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)

        sb_avaliacao.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                txv_avaliacao.text = "Avaliação: $progress" // Atualiza o valor mostrado no TextView
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnCadastrar.setOnClickListener {
            val titulo = edtTitulo.text.toString()
            val descricao = edtDescricao.text.toString()
            val avaliacao = sb_avaliacao.progress
            val url = edtUrlVideo.text.toString()  // Corrigido aqui para pegar o texto correto

            // Verifica se a URL não está vazia antes de adicionar
            if (url.isNotEmpty()) {
                dao.adicionarFilme(Filmes(titulo, descricao, avaliacao, url))

                val intent = Intent(this, ListaFilmes::class.java)
                startActivity(intent)
            } else {
                // Mostrar erro se a URL estiver vazia
                edtUrlVideo.error = "URL do vídeo é obrigatória"
            }
        }

    }
}