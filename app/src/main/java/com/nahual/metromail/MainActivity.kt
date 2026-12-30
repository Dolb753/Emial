package com.nahual.metromail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nahual.metromail.ui.theme.MetroMailTheme
import com.nahual.metromail.ui.theme.MetroBlue
import com.nahual.metromail.ui.theme.MetroListBg

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MetroMailShell()
        }
    }
}

@Composable
fun MetroMailShell() {
    Row(
        modifier = Modifier.fillMaxSize()
    ){
        //Barra Lateral azul estilo Metro
        Box(
            modifier = Modifier
                .width(180.dp)
                .fillMaxHeight()
                .background(MetroBlue)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ){
            Text(
                text = "Gmail", //El texto gmail tendra que ser remplazado por una variable que identifique que tipo de provedor est ocupando (gmail,outlok,etc)
                fontSize = 32.sp,
                fontWeight = FontWeight.Light,
                color = MetroListBg
            )
        }

        //Panel de bandeja de entrada
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .background(MetroListBg)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ){
            Text(
                text = "Mi Cuenta",
                fontSize = 14.sp,
                color = MetroBlue
            )
            Text(
                text = "Inbox",
                fontSize = 32.sp,
                fontWeight = FontWeight.Light,
                color = MetroBlue
            )
            Text(
                text = "Aqui edstaran los Correos",
                fontSize = 14.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MetroMailShellPreview(){
    MetroMailShell()
}