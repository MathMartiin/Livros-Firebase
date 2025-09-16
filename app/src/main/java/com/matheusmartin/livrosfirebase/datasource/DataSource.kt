package com.matheusmartin.livrosfirebase.datasource

import com.google.firebase.firestore.FirebaseFirestore

class DataSource {

    private val db= FirebaseFirestore.getInstance()

    fun salvarLivro(
        livro: String,
        descricao: String,
        autor: String,
        onSuccess: () -> Unit,
        onFailure: (Any) -> Unit
    ){

        val livroMap = hashMapOf(
            "livro" to livro,
            "genero" to descricao,
            "autor" to autor
        )

        db.collection("Livros")
            .document(livro)
            .set(livroMap)
            .addOnSuccessListener{
                onSuccess()
            }
            .addOnFailureListener{
                    erro -> onFailure(erro)
            }
    }

    fun listarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livros")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }

    fun informarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livros")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }


    fun deletarLivro(livro: String){
        db.collection("Livros").document(livro).delete()

    }


}

