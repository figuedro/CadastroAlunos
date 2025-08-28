package com.example.cadastroalunos.view

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cadastroalunos.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlunoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_aluno)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvNomeAluno = findViewById<TextView>(R.id.txv_nome_aluno)
        val txvMatriculaAluno = findViewById<TextView>(R.id.txv_matricula_aluno)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)

        txvNomeAluno.text = intent.getStringExtra("nomeAluno")
        txvMatriculaAluno.text = intent.getStringExtra("matriculaAluno")

        fabVolta.setOnClickListener{
            finish()
        }
    }
}