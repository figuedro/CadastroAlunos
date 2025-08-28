package com.example.cadastroalunos.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadastroalunos.R
import com.example.cadastroalunos.model.Aluno
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNomeAluno = findViewById<EditText>(R.id.edt_nome_aluno)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)
        var aluno = Aluno("Sem Titulo", "")

        btnCadastrar.setOnClickListener{
            val nomeAluno = edtNomeAluno.text.toString()
            val matriculaAluno = (1000..9999).random().toString()
            aluno = Aluno(nomeAluno, matriculaAluno)
            alertaSucesso()
            edtNomeAluno.text.clear()
        }

        fabAvanca.setOnClickListener{
            val intent = Intent(this, AlunoActivity::class.java)
            intent.putExtra("nomeAluno", aluno.nome)
            intent.putExtra("matriculaAluno", aluno.matricula)
            startActivity(intent)
        }
    }

    fun alertaSucesso(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sucesso")
        builder.setMessage("Cadastro Ok!")
        val alert = builder.create()
        alert.show()
    }
}