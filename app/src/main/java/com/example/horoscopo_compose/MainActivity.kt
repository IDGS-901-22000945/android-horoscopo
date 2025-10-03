package com.example.horoscopo_compose

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.horoscopo_compose.ui.theme.HoroscopocomposeTheme
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HoroscopocomposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HoroscopoScreen()
                }
            }
        }
    }
}

@Composable
fun HoroscopoScreen() {
    var nombre by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("") }
    var fechaSeleccionada by remember { mutableStateOf<Date?>(null) }
    var resultado by remember { mutableStateOf("") }
    var signo by remember { mutableStateOf("") }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val fechaMaxima = Calendar.getInstance()

    val fechaMinima = Calendar.getInstance()
    fechaMinima.add(Calendar.YEAR, -100)

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            calendar.set(year, month, dayOfMonth)
            fechaSeleccionada = calendar.time

            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            fechaNacimiento = formatter.format(calendar.time)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).apply {
        datePicker.maxDate = fechaMaxima.timeInMillis
        datePicker.minDate = fechaMinima.timeInMillis
    }

    val horoscopos = listOf(
        "Amor: nuevas oportunidades.\n Dinero: cuida tus gastos.\n Salud: mantén el equilibrio.",
        "Amor: retos esta semana.\n Dinero: sorpresas positivas.\n Salud: estable y enérgica.",
        "Amor: armonía con tu pareja.\n Dinero: buen momento para invertir.\n Salud: energía muy alta.",
        "Amor: altibajos emocionales.\n Dinero: evita arriesgar demasiado.\n Salud: mejora con ejercicio."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Horóscopo de la Semana",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = fechaNacimiento,
            onValueChange = { },
            label = { Text("Fecha de nacimiento") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { datePickerDialog.show() }) {
                    Icon(Icons.Filled.DateRange, contentDescription = null)
                }
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (nombre.isNotBlank() && fechaSeleccionada != null) {
                    val cal = Calendar.getInstance()
                    cal.time = fechaSeleccionada!!

                    val dia = cal.get(Calendar.DAY_OF_MONTH)
                    val mes = cal.get(Calendar.MONTH) + 1

                    signo = obtenerSigno(dia, mes)

                    resultado = "Hola $nombre, tu signo es $signo.\n\n" +
                            horoscopos.random()
                } else {
                    resultado = "Completa todos los campos"
                }
            },
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Filled.Star, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Ver mi horóscopo")
        }

        Spacer(modifier = Modifier.height(25.dp))

        if (resultado.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Resultado", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(resultado, fontSize = 16.sp)
                }
            }
        }
    }
}

fun obtenerSigno(dia: Int, mes: Int): String {
    return when (mes) {
        1 -> if (dia < 20) "Capricornio" else "Acuario"
        2 -> if (dia < 19) "Acuario" else "Piscis"
        3 -> if (dia < 21) "Piscis" else "Aries"
        4 -> if (dia < 20) "Aries" else "Tauro"
        5 -> if (dia < 21) "Tauro" else "Géminis"
        6 -> if (dia < 21) "Géminis" else "Cáncer"
        7 -> if (dia < 23) "Cáncer" else "Leo"
        8 -> if (dia < 23) "Leo" else "Virgo"
        9 -> if (dia < 23) "Virgo" else "Libra"
        10 -> if (dia < 23) "Libra" else "Escorpio"
        11 -> if (dia < 22) "Escorpio" else "Sagitario"
        12 -> if (dia < 22) "Sagitario" else "Capricornio"
        else -> "Desconocido"
    }
}