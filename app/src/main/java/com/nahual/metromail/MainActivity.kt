package com.nahual.metromail

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nahual.metromail.ui.theme.MetroBlue
import com.nahual.metromail.ui.theme.MetroBlueDark
import com.nahual.metromail.ui.theme.MetroListBg

enum class SidebarSection{
    INBOX,
    FAVORITES,
    FLAGGED,
    NEWSLETTERS,
    FOLDERS
}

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
    //Datos de Ejemplos
    val favoriteContacs = listOf(
        "Eric Pollas",
        "Querri Nonga",
        "Eric Pene"
    )

    val folderNames = listOf(
        "Bandeja de entrada",
        "Borradores",
        "Enviados",
        "Bandeja de salida",
        "Correo no deseado",
        "Eliminados"
    )

    var selectedSection by remember { mutableStateOf(SidebarSection.INBOX) }
    var selectedFavorite by remember { mutableStateOf<String?>(null) }
    var selectedFolder by remember { mutableStateOf("Bandeja de Entrada") }
    var favoritesExpanded by remember { mutableStateOf(true) }
    var foldersOpen by remember { mutableStateOf(false) }

    val inboxTitle = when (selectedSection) {
        SidebarSection.INBOX -> "Bandeja de Entrada"
        SidebarSection.FAVORITES -> selectedFavorite ?: "Favoritos"
        SidebarSection.FLAGGED -> "Con bandera"
        SidebarSection.NEWSLETTERS -> "Newslatter"
        SidebarSection.FOLDERS -> selectedFolder
    }

    Row( //Lo que separa a los hijos?
        modifier = Modifier.fillMaxSize()
    ){
        SiderbarPane(
            accountLabel = "Gmail",
            selectedSection = selectedSection
            favorites = favoriteContacts,
            selectedFavorite = selectedFavorite,
            favoritesExpanded = favoritesExpanded,
            foldersOpen = foldersOpen,
            onSectionClick = { section ->
                when(section){
                    SidebarSection.FAVORITES -> {
                        selectedSection = SidebarSection.FAVORITES
                        selectedFavorite = null
                        favoritesExpanded = !favoritesExpanded
                        foldersOpen = false
                    }
                    SidebarSection.FOLDERS -> {
                        foldersOpen = !foldersOpen
                    }
                    else -> {
                        selectedSection = section
                        selectedFavorite = null
                        foldersOpen = false
                    }
                }
            },
            onFavoriteClick = { contact ->
                selectedSection = SidebarSection.FAVORITES
                selectedFavorite //Hasta aquiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii
            }
        )


        Box(  //Barra Lateral azul estilo Metro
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