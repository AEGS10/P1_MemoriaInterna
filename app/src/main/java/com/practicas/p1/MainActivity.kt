package com.practicas.p1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.io.*
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etContenido: EditText
    private lateinit var tvResultado: TextView

    private val NOMBRE_ARCHIVO = "miArchivo.txt"
    private val ARCHIVO_LOG = "log.txt"
    private val ARCHIVO_JSON = "datos.json"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etContenido = findViewById(R.id.etContenido)
        tvResultado = findViewById(R.id.tvResultado)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            guardarTexto()
            guardarLog("Se presionó GUARDAR")
        }

        findViewById<Button>(R.id.btnLeer).setOnClickListener {
            leerTexto()
            guardarLog("Se presionó LEER")
        }

        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            eliminarArchivo()
            guardarLog("Se presionó ELIMINAR")
        }

        findViewById<Button>(R.id.btnLeerJson).setOnClickListener {
            leerJson()
            guardarLog("Se presionó LEER JSON")
        }

        findViewById<Button>(R.id.btnLeerLog).setOnClickListener {
            leerLog()
        }

        guardarJson()
        borrarLogAlIniciar()

    }


    // ACTIVIDAD 1: GUARDAR TEXTO
    private fun guardarTexto() {
        val texto = etContenido.text.toString()

        try {
            openFileOutput(NOMBRE_ARCHIVO, MODE_PRIVATE).use {
                it.write(texto.toByteArray())
            }
            Toast.makeText(this, getString(R.string.msg_guardado), Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.msg_error_guardar), Toast.LENGTH_SHORT).show()
        }
    }

    // ACTIVIDAD 2: LEER CON VALIDACIÓN DE EXISTENCIA
    private fun leerTexto() {

        if (!fileList().contains(NOMBRE_ARCHIVO)) {
            Toast.makeText(this, getString(R.string.msg_no_archivo), Toast.LENGTH_SHORT).show()
            return
        }

        val contenido = StringBuilder()

        try {
            openFileInput(NOMBRE_ARCHIVO).use { fis ->
                BufferedReader(InputStreamReader(fis)).use { reader ->
                    var linea = reader.readLine()
                    while (linea != null) {
                        contenido.append(linea).append("\n")
                        linea = reader.readLine()
                    }
                }
            }

            tvResultado.text = contenido.toString()
            Toast.makeText(this, "Archivo leído correctamente", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Toast.makeText(this, getString(R.string.msg_error_leer), Toast.LENGTH_SHORT).show()
        }
    }

    // ACTIVIDAD 1: ELIMINAR ARCHIVO
    private fun eliminarArchivo() {
        val archivo = File(filesDir, NOMBRE_ARCHIVO)

        if (archivo.exists()) {
            archivo.delete()
            tvResultado.text = ""
            Toast.makeText(this, getString(R.string.msg_eliminado), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, getString(R.string.msg_no_archivo), Toast.LENGTH_SHORT).show()
        }
    }

    // ACTIVIDAD 3: GUARDAR JSON
    private fun guardarJson() {
        val json = """{"nombre":"Juan", "edad":20}"""

        try {
            openFileOutput(ARCHIVO_JSON, MODE_PRIVATE).use {
                it.write(json.toByteArray())
            }
            Toast.makeText(this, getString(R.string.msg_json_guardado), Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
        }
    }

    private fun leerJson() {

        if (!fileList().contains(ARCHIVO_JSON)) {
            Toast.makeText(this, "No existe el archivo JSON", Toast.LENGTH_SHORT).show()
            return
        }

        val contenido = StringBuilder()

        try {
            openFileInput(ARCHIVO_JSON).use { fis ->
                BufferedReader(InputStreamReader(fis)).use { reader ->
                    var linea = reader.readLine()
                    while (linea != null) {
                        contenido.append(linea)
                        linea = reader.readLine()
                    }
                }
            }

            tvResultado.text = contenido.toString()

            Toast.makeText(this, "JSON leído correctamente", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Toast.makeText(this, "Error al leer el JSON", Toast.LENGTH_SHORT).show()
        }
    }


    // ACTIVIDAD 4: LOG INTERNO CON FECHA Y HORA
    private fun guardarLog(accion: String) {
        val fecha = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
        val linea = "$fecha - $accion\n"

        openFileOutput(ARCHIVO_LOG, MODE_APPEND).use {
            it.write(linea.toByteArray())
        }
    }
    private fun leerLog() {

        if (!fileList().contains(ARCHIVO_LOG)) {
            Toast.makeText(this, "El archivo de log no existe", Toast.LENGTH_SHORT).show()
            return
        }

        val contenido = StringBuilder()

        try {
            openFileInput(ARCHIVO_LOG).use { fis ->
                BufferedReader(InputStreamReader(fis)).use { reader ->
                    var linea = reader.readLine()
                    while (linea != null) {
                        contenido.append(linea).append("\n")
                        linea = reader.readLine()
                    }
                }
            }

            tvResultado.text = contenido.toString()
            Toast.makeText(this, "Log leído correctamente", Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Toast.makeText(this, "Error al leer el log", Toast.LENGTH_SHORT).show()
        }
    }
    private fun borrarLogAlIniciar() {
        val archivo = File(filesDir, ARCHIVO_LOG)
        if (archivo.exists()) {
            archivo.delete()
        }
    }

}
