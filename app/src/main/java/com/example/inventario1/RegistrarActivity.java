package com.example.inventario1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class RegistrarActivity extends AppCompatActivity {

    // (Paso 7) Declaración de los componentes de la UI y la lista
    private EditText edtId, edtMarca, edtProcesador, edtMemoria, edtCantidad;
    private RadioGroup rgGrafica;
    private RadioButton rbtnSi, rbtnNo;
    private Spinner spnPantalla;
    private TextView tvResultado;

    // Usamos 'static' para que la lista persista y sea accesible desde otras actividades
    public static ArrayList<Computadora> listaComputadoras = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        // (Paso 8) Vinculación de los componentes con sus IDs del XML
        edtId = findViewById(R.id.edtId);
        edtMarca = findViewById(R.id.edtMarca);
        edtProcesador = findViewById(R.id.edtProcesador);
        edtMemoria = findViewById(R.id.edtMemoria);
        edtCantidad = findViewById(R.id.edtCantidad);
        rgGrafica = findViewById(R.id.rgGrafica);
        rbtnSi = findViewById(R.id.rbtnSi);
        rbtnNo = findViewById(R.id.rbtnNo);
        spnPantalla = findViewById(R.id.spnPantalla);
        tvResultado = findViewById(R.id.tvResultado);
    }

    // (Paso 9) Método para el botón "Enviar datos"
    public void enviarDatos(View view) {
        // Validación de campos
        if (edtId.getText().toString().isEmpty() ||
                edtMarca.getText().toString().isEmpty() ||
                edtProcesador.getText().toString().isEmpty() ||
                edtMemoria.getText().toString().isEmpty() ||
                edtCantidad.getText().toString().isEmpty() ||
                rgGrafica.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return; // Detiene la ejecución si falta algún dato
        }

        // Recuperar datos de los campos
        int id = Integer.parseInt(edtId.getText().toString());
        String marca = edtMarca.getText().toString();
        String procesador = edtProcesador.getText().toString();
        int memoria = Integer.parseInt(edtMemoria.getText().toString());
        int cantidad = Integer.parseInt(edtCantidad.getText().toString());
        boolean tieneGrafica = rbtnSi.isChecked();
        String pantalla = spnPantalla.getSelectedItem().toString();

        // Crear un nuevo objeto Computadora
        Computadora nuevaComputadora = new Computadora(id, marca, procesador, memoria, cantidad, tieneGrafica, pantalla);

        // Agregar el objeto a la lista
        listaComputadoras.add(nuevaComputadora);

        // Mostrar un mensaje de éxito (Toast)
        Toast.makeText(this, "¡Equipo registrado con éxito!", Toast.LENGTH_SHORT).show();

        // Mostrar los datos del último registro en el TextView
        tvResultado.setText(nuevaComputadora.toString());

        // Limpiar los campos para un nuevo registro
        limpiarCampos(view);
    }

    // (Paso 10) Método para el botón "Limpiar"
    public void limpiarCampos(View view) {
        edtId.setText("");
        edtMarca.setText("");
        edtProcesador.setText("");
        edtMemoria.setText("");
        edtCantidad.setText("");
        rgGrafica.clearCheck();
        spnPantalla.setSelection(0);
        edtId.requestFocus(); // Pone el cursor en el primer campo
    }
}