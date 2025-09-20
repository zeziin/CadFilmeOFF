package br.unisanta.cadfilme.adapter

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.MediaController
import android.widget.TextView
import android.widget.VideoView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.cadfilme.R
import br.unisanta.cadfilme.model.Filmes
import br.unisanta.cadfilme.model.FilmesDAOimpl

class FilmesAdapter (private val filmes: MutableList<Filmes>, private val dao: FilmesDAOimpl, private val context: Context):
    RecyclerView.Adapter<FilmesAdapter.ViewHolder>()

{
    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val txvTituloFilme = itemView.findViewById<TextView>(R.id.txv_titulo_filme)
        val txvDescricaoFilme = itemView.findViewById<TextView>(R.id.txv_descricao_filme)
        val txvAvaliacaoFilme = itemView.findViewById<TextView>(R.id.txv_avaliacao_filme)
        val videoView = itemView.findViewById<VideoView>(R.id.view_video)
        val btnExcluirItem = itemView.findViewById<Button>(R.id.btn_excluir)
        val btnFav = itemView.findViewById<Button>(R.id.btn_fav)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filme, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return filmes.size
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val filme = filmes[position]
        holder.txvTituloFilme.text = filme.titulo
        holder.txvDescricaoFilme.text = filme.descricao
        holder.txvAvaliacaoFilme.text = filme.notaUsuario.toString()

        // Configuração do VideoView
        val uri: Uri = Uri.parse(filme.urlVideo)
        holder.videoView.setVideoURI(uri)

        // Configurar MediaController para controle do vídeo
        val mediaController = MediaController(context)
        mediaController.setAnchorView(holder.videoView)
        holder.videoView.setMediaController(mediaController)

        // Prepara o vídeo e começa a reprodução
        holder.videoView.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.setLooping(true)  // Opcional: se você quiser que o vídeo se repita
            holder.videoView.start()  // Começa o vídeo
        }

        holder.videoView.setOnErrorListener { _, what, extra ->
            // Tratar erros de reprodução
            true  // Retorna true para indicar que o erro foi tratado
        }

        holder.btnExcluirItem.setOnClickListener {
            val currentAdapterPositionOnClick = holder.adapterPosition

            if (currentAdapterPositionOnClick != RecyclerView.NO_POSITION) {
                val itemParaRemover = filmes[currentAdapterPositionOnClick]

                val builder = androidx.appcompat.app.AlertDialog.Builder(holder.itemView.context)
                builder.setTitle("Excluir Item")
                builder.setMessage("Deseja realmente excluir '${itemParaRemover.titulo}'?")

                builder.setPositiveButton("Excluir") { dialog, _ ->
                    dao.removerFilme(itemParaRemover)
                    filmes.removeAt(currentAdapterPositionOnClick)
                    notifyItemRemoved(currentAdapterPositionOnClick)
                    notifyItemRangeChanged(currentAdapterPositionOnClick, filmes.size - currentAdapterPositionOnClick)
                    dialog.dismiss()
                }

                builder.setNegativeButton("Cancelar") { dialog, _ -> dialog.dismiss() }

                val alert = builder.create()
                alert.show()
            }
        }

        holder.btnFav.setOnClickListener {
            // Implementar a lógica de favoritar
        }
    }

}