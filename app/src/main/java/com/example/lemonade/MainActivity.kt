package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LemonadeApp()
                }
            }
        }
    }
}

@Composable
fun LemonadeApp() {
    var step by remember { mutableIntStateOf(1) }
    var squeezeCount by remember { mutableIntStateOf(0) }
    var requiredSqueezes by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Barre jaune en haut avec le titre
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFD54F))
                .padding(vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Lemonade",
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Gestion des images à afficher
            Image(
                painter = painterResource(
                    id = when (step) {
                        1 -> R.drawable.lemon_tree
                        2 -> R.drawable.lemon_squeeze
                        3 -> R.drawable.lemon_drink
                        else -> R.drawable.lemon_restart
                    }
                ),
                contentDescription = stringResource(
                    id = when (step) {
                        1 -> R.string.lemon_tree_content_description
                        2 -> R.string.lemon_content_description
                        3 -> R.string.lemon_drink_content_description
                        else -> R.string.lemon_restart_content_description
                    }
                ),
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(color = Color(0xFFC3E9DC))
                    .clickable {
                        //Gestion des conditions de cliquage
                        when (step) {
                            //Etape 1
                            1 -> {
                                step = 2
                                requiredSqueezes = (2..4).random()
                                squeezeCount = 0
                            }
                            //Etape 2
                            2 -> {
                                squeezeCount++
                                if (squeezeCount >= requiredSqueezes) step = 3
                            }
                            //Etape 4
                            3 -> step = 4
                            //Etape 5
                            4 -> step = 1
                        }
                    }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = when (step) {
                    1 -> stringResource(R.string.lemon_tree_text)
                    2 -> stringResource(R.string.lemon_squeeze_text)
                    3 -> stringResource(R.string.lemon_drink_text)
                    else -> stringResource(R.string.lemon_restart_text)
                },
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (step == 2) {
                Text(
                    text = "Presser: $squeezeCount / $requiredSqueezes",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonadeApp()
    }
}
