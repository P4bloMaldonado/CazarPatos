package com.maldonado.pablo.cazarpatos

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.play.core.integrity.g
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class LoginActivity : AppCompatActivity() {

    private lateinit var manejadorArchivo: FileHandler
    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var buttonNewUser: Button
    private lateinit var checkBoxRecordarme: CheckBox
    private lateinit var mediaPlayer: MediaPlayer
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        manejadorArchivo = EncryptedPreferencesManager(this)

        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPassword = findViewById(R.id.editTextPassword)
        buttonLogin = findViewById(R.id.buttonLogin)
        buttonNewUser = findViewById(R.id.buttonNewUser)
        checkBoxRecordarme = findViewById(R.id.checkBoxRecordarme)

        //Initialize Firebase Auth
        auth = Firebase.auth

        ExternalFileManager(this).write("pablo.maldonado@epn.edu.ec", "12345678")
        ExternalFileManager(this).read()

        leerDatosDePreferencias()

        buttonLogin.setOnClickListener {
            val email = editTextEmail.text.toString()
            val clave = editTextPassword.text.toString()

            //validacion de datos requeridos y formatos
            if(!validateRequiredData())
                return@setOnClickListener
            //guardar datos en preferencias
            guardarDatosEnPreferencias()
            AutenticarUsuario(email, clave)
        }

        buttonNewUser.setOnClickListener {}

        mediaPlayer = MediaPlayer.create(this, R.raw.title_screen)
        mediaPlayer.start()
    }
    fun AutenticarUsuario (email:String, password:String){
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) {task ->
                if(task.isSuccessful){
                    Log.d(EXTRA_LOGIN,"signInWithEmail:sucess")
                    //si para validacion de datos requeridos ir a pantalla principal
                    val intencion = Intent(this, MainActivity::class.java)
                    intencion.putExtra(EXTRA_LOGIN, auth.currentUser!!.email)
                    startActivity(intencion)

                }else{
                    Log.w(EXTRA_LOGIN,"signInWithEmail:failure", task.exception)
                    Toast.makeText(baseContext, task.exception!!.message,
                        Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun leerDatosDePreferencias() {
        val (email, clave) = manejadorArchivo.readInformation()
        checkBoxRecordarme.isChecked = email.isNotBlank() || clave.isNotBlank()
        editTextEmail.setText(email)
        editTextPassword.setText(clave)
    }

    private fun guardarDatosEnPreferencias() {
        val email = editTextEmail.text.toString()
        val clave = editTextPassword.text.toString()
        val datosAGrabar = if (checkBoxRecordarme.isChecked) email to clave else "" to ""
        manejadorArchivo.saveInformation(datosAGrabar)
    }

    private fun validateRequiredData(): Boolean {
        val email = editTextEmail.text.toString()
        val password = editTextPassword.text.toString()

        if (email.isEmpty()) {
            editTextEmail.error = getString(R.string.error_email_required)
            editTextEmail.requestFocus()
            return false
        }
        if (password.isEmpty()) {
            editTextPassword.error = getString(R.string.error_password_required)
            editTextPassword.requestFocus()
            return false
        }
        if (password.length < 3) {
            editTextPassword.error = getString(R.string.error_password_min_length)
            editTextPassword.requestFocus()
            return false
        }
        return true
    }

    override fun onDestroy() {
        mediaPlayer.release()
        super.onDestroy()
    }
}
