package mx.edu.itesca.practica8

import android.accessibilityservice.GestureDescription
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import  androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.itesca.practica8.domain.Pokemon
import mx.edu.itesca.practica8.ui.theme.Practica8Theme

class MainActivity : ComponentActivity() {
    val pokemon = Pokemon("Gligar", 207, "Tierra/Volador",
        "Construyen sus nidos en precipicios escarpados, a los que regresan dando pequeños saltos una vez que han dado por concluido su planeo.",
        1.1f, 64.8f, true, "Corte Fuerte", R.drawable.gligar)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica8Theme {
                PokedexScreen(pokemon)
            }
        }
    }
}

@Composable
fun PokemonHeader(name: String, number: Int, fav: Boolean) {
    Row(Modifier.fillMaxWidth().padding(15.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Column() {
            Text(name, )
            Text("#${number}", modifier = Modifier.align(Alignment.End))
        }
        Box{
            Image(painter = painterResource(R.drawable.pokeball),
                contentDescription = "pokeball image",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(130.dp).offset(30.dp, 20.dp)
            )
            Image(painter = painterResource(if(fav)R.drawable.star_filled else R.drawable.star_outline),
                contentDescription = if(fav) "yellow star filled" else "yellow star outlined",
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }
    }
}

@Composable
fun PokemonCard(
    name: String,
    weight: Float,
    height: Float,
    description: String,
    ability: String,
    image: Int
){
    var showInfo by remember { mutableStateOf(false) }
    Card(modifier = Modifier.padding(16.dp).clickable{
        showInfo=!showInfo
    }
    ){
        Column{
            Image(painter = painterResource(image), contentDescription = name)
            if (showInfo){
                Text(text = "Descripcion: $description")
                Text(text = "Altura: $height m")
                Text(text = "Peso: $weight kg")
                Text(text = "Habilidad: $ability")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonHeaderPreview(){
    Practica8Theme() {
        PokemonHeader("Gligar", 207, true)
    }
}

@Composable
fun Greeting(pokemon: Pokemon, modifier: Modifier = Modifier){
    Column{
        PokemonHeader(pokemon.name, pokemon.number, pokemon.fav)
        PokemonCard(pokemon.name, pokemon.weight, pokemon.height, pokemon.description, pokemon.ability, pokemon.image)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practica8Theme {
        Greeting(Pokemon("Gligar", 207,
            "Tierra/Volador",
            "Construyen sus nidos en precipicios escarpados, a los que regresan dando pequeños saltos una vez que han dado por concluido su planeo.",
            1.1f, 64.8f,
            true, "Corte Fuerte", R.drawable.gligar))
    }
}

@Composable
fun PokedexScreen(pokemon: Pokemon){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFD50000))
                .padding(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color.Cyan, CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(15.dp)
                        .background(Color.Yellow, CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(15.dp)
                        .background(Color.Green, CircleShape)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                colors = CardDefaults.cardColors(containerColor = Color.LightGray),
                border = BorderStroke(3.dp, Color.Black)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = pokemon.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Image(
                        painter = painterResource(pokemon.image),
                        contentDescription = pokemon.name,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Text("HP: 65")
                    Text("Attack: 75")
                    Text("Defense: 105")
                    Text("Speed: 85")

                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.Blue, CircleShape)
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(20.dp)
                            .background(Color.Green, RoundedCornerShape(50))
                    )
                    Box(
                        modifier = Modifier
                            .width(80.dp)
                            .height(20.dp)
                            .background(Color.Yellow, RoundedCornerShape(50))
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.Red, CircleShape)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(Color(0xFFFFC107), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.CenterStart
            ){
                Text(
                    text = "Busca tu pokemon",
                    modifier = Modifier.padding(start = 16.dp),
                    color = Color.White
                )
            }
        }
    }
}