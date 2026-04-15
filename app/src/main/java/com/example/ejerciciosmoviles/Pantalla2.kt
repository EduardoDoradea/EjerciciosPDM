package com.example.ejerciciosmoviles


import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
class Pantalla2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            pantalla2()
        }
    }
}


@Preview()
@Composable
fun pantalla2(){
    val GradienteFondo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFA0B5EB),
            Color(0xFFEA52F8),
            Color(0xFF0066FF)
        )
    )

    Column(
        modifier = Modifier.fillMaxSize()
            .background(GradienteFondo)){
        Column(
            modifier = Modifier
                .height(135.dp)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Text(text = "El Salvador",
                textAlign = TextAlign.Center,
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold)

            Text(text = "25°C",
                textAlign = TextAlign.Center,
                color = Color.White,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold)

            Text(text = "Soleado",
                textAlign = TextAlign.Center,
                color = Color.White,
                fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "PRONOSTICO POR HORAS",
            textAlign = TextAlign.Center,
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.5f),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Row(
            modifier = Modifier
                .height(100.dp)
                .width(450.dp)
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Pronostico("Ahora", Icons.Default.Star, "25°C")
            Pronostico("14:00", Icons.Default.Star, "26°C")
            Pronostico("16:00", Icons.Default.Star, "24°C")
            Pronostico("18:00", Icons.Default.Star, "22°C")
            Pronostico("20:00", Icons.Default.Star, "20°C")
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            ),
            shape = RoundedCornerShape(24.dp)
        ) {

            Text(text = "DETALLES",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.5f),
                modifier = Modifier.padding(horizontal = 18.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DatosTem("Humedad", "65%")
                DatosTem("Viento", "12")
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DatosTem("Presion", "hPa")
                DatosTem("UV", "5")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "PRONOSTICO SEMANAL",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.5f),
            modifier = Modifier.padding(horizontal = 16.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            ),
            shape = RoundedCornerShape(24.dp)
        ){
            PronosticoSemanal("Lun", Icons.Default.Star, "28°", "/22°")
            PronosticoSemanal("Mar", Icons.Default.Star, "27°", "/21°")
            PronosticoSemanal("Mie", Icons.Default.Star, "26°", "/20°")
            PronosticoSemanal("Jue", Icons.Default.Star, "25°", "/19°")
            PronosticoSemanal("Vie", Icons.Default.Star, "24°", "/18°")
        }

    }
}

@Composable
fun Pronostico(titulo: String, icono: ImageVector, grados: String){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ){
        Text(titulo,
            color = Color.White,
            fontSize = 16.sp)

        Spacer(modifier = Modifier.height(6.dp))

        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(grados,
            color = Color.White,
            fontSize = 16.sp)
    }
}

@Composable
fun PronosticoSemanal(titulo: String,icono: ImageVector ,gradoPrincipal: String, gradoSecundario: String){

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Text(titulo,
            color = Color.White,
            fontSize = 16.sp)

        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )

        Row{
            Text(gradoPrincipal,
                color = Color.White,
                fontSize = 16.sp)

            Text(gradoSecundario,
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 16.sp)
        }
    }
}

@Composable
fun DatosTem(titulo: String, dato: String){
    Column {
        Text(titulo,
            color = Color.White.copy(alpha = 0.5f), fontSize = 16.sp)
        Text(dato,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold)
    }
}