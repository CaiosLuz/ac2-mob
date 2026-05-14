package com.example.treino;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtDataTreino, edtDuracaoMinutos;
    Spinner spTipoAtividade, spIntensidade;
    CheckBox chkConcluido;
    Button bntSalvar;
    ListView listView;

    FirebaseFirestore db;

    ArrayList<Treino> treinos;
    ArrayAdapter<Treino> adapter;

    String idAtual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        spTipoAtividade = findViewById(R.id.spTipoAtividade);
        edtDataTreino = findViewById(R.id.edtDataTreino);
        edtDuracaoMinutos = findViewById(R.id.edtDuracaoMinutos);
        spIntensidade = findViewById(R.id.spIntensidade);
        chkConcluido = findViewById(R.id.chkConcluido);
        bntSalvar = findViewById(R.id.btnSalvar);
        listView = findViewById(R.id.listView);

        String[] categoria = {"Musculação", "Corrida", "Caminhada", "Ciclismo", "Funcional"};
        ArrayAdapter<String> spAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categoria);
        spTipoAtividade.setAdapter(spAdapter);

        String[] formaPagamento = {"Leve", "Moderada", "Intensa"};
        spAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, formaPagamento);
        spIntensidade.setAdapter(spAdapter);

        treinos = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                treinos
        );

        listView.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        carregarTreinos();

        bntSalvar.setOnClickListener(v -> salvarTreino());

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Treino t = treinos.get(position);

            idAtual = t.getId();

            edtNome.setText(t.getNome());
            edtDataTreino.setText(t.getDataTreino());
            edtDuracaoMinutos.setText(t.getDuracaoMinutos());
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Treino t = treinos.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Excluir")
                    .setMessage("Deseja excluir o treino?")
                    .setPositiveButton("sim", (dialog, which) -> {
                        db.collection("treino")
                                .document(t.getId())
                                .delete();
                        carregarTreinos();
                    })
                    .setNegativeButton("Não", null)
                    .show();
            return true;
        });
    }

    private void salvarTreino() {
        String nome = edtNome.getText().toString();
        String tipoAtividade = spTipoAtividade.getSelectedItem().toString();
        String dataTreino = edtDataTreino.getText().toString();
        String duracaoMinutos = edtDuracaoMinutos.getText().toString();
        String intensidade = spIntensidade.getSelectedItem().toString();

        boolean concluido = chkConcluido.isChecked();

        if(nome.isEmpty()) {
            edtNome.setError("Preencha o nome");
            return;
        }

        if(tipoAtividade.equals("Selecione")) {
            Toast.makeText(this, "Selecione a categoria", Toast.LENGTH_SHORT).show();
            return;
        }

        if(dataTreino.isEmpty()) {
            edtDataTreino.setError("Preencha a data do treino");
            return;
        }

        if(duracaoMinutos.isEmpty()) {
            edtDuracaoMinutos.setError("Preencha a duração em minutos");
            return;
        }

        if(intensidade.equals("Selecione")) {
            Toast.makeText(this, "Selecione a intensidade", Toast.LENGTH_SHORT).show();
            return;
        }

        Treino treino = new Treino(idAtual, nome, tipoAtividade, dataTreino, duracaoMinutos, intensidade, concluido);

        if(idAtual.isEmpty()) {
            db.collection("treino")
                    .add(treino);
        } else {
            db.collection("treino")
                    .document(idAtual)
                    .set(treino);
            idAtual = "";
        }

        limparCampos();
        carregarTreinos();
    }

    private void carregarTreinos() {
        treinos.clear();
        db.collection("treino")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    for (var t : queryDocumentSnapshots) {
                        Treino treino = t.toObject(Treino.class);
                        treino.setId(t.getId());
                        treinos.add(treino);
                    }
                    adapter.notifyDataSetChanged();
                    });
                }

    private void limparCampos() {
        edtNome.setText("");
        spTipoAtividade.setSelection(0);
        edtDataTreino.setText("");
        edtDuracaoMinutos.setText("");
        spIntensidade.setSelection(0);
        chkConcluido.setChecked(false);
    }
}
