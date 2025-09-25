package ricardosornosa.a2025_2026dam2apmdmintroduccin;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import ricardosornosa.a2025_2026dam2apmdmintroduccin.models.UsuarioModel;

public class MainActivity extends AppCompatActivity {
    // VARIABLES DE INTERFAZ
    private TextView lblVeces;
    private Button btnPulsame;
    private EditText txtEmail;
    private EditText txtPassword;
    private Button btnRegistrarse;

    // VARIABLES DE LÓGICA
    private int contador;
    private ArrayList<UsuarioModel> listaUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        contador = 0;
        listaUsuarios = new ArrayList<>();

        btnPulsame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,
                        "HAS PULSADO EL BOTÓN",
                        Toast.LENGTH_SHORT).show();
                contador++;
                lblVeces.setText(contador + " veces");
            }
        });

        btnRegistrarse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = txtEmail.getText().toString();
                String password = txtPassword.getText().toString();
                UsuarioModel adrian = new UsuarioModel(email, password);
                listaUsuarios.add(adrian);
                Toast.makeText(MainActivity.this,
                        adrian.toString(),
                        Toast.LENGTH_LONG).show();
                txtEmail.setText("");
                txtPassword.setText("");
            }
        });
    }

    //public void btnPulsameClick(View vista) {
    //    contador++;
    //    lblVeces.setText(contador + " veces");
    //}

    private void inicializarVistas() {
        lblVeces = findViewById(R.id.lblVecesMain);
        btnPulsame = findViewById(R.id.btnPulsameMain);
        txtEmail = findViewById(R.id.txtEmailMain);
        txtPassword = findViewById(R.id.txtPasswordMain);
        btnRegistrarse = findViewById(R.id.btnRegistrarseMain);
    }
}