package com.example.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentes.ui.theme.ComponentesTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponentesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyTextFieldAdvance(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun MyTextFieldAdvance(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        var myText by remember { mutableStateOf("") }
        var buttonText by remember { mutableStateOf("Presionar Boton") }
        var progress by remember { mutableFloatStateOf(0.5f) }
        var switchChecked by remember { mutableStateOf(true) }
        var checkBoxChecked by remember { mutableStateOf(false) }
        var dropdownExpanded by remember { mutableStateOf(false) }
        var dropdownText by remember { mutableStateOf("Seleccionar opcion") }
        var sliderValue by remember { mutableFloatStateOf(0.4f) }
        var sectionSliderValue by remember { mutableFloatStateOf(50f) }
        var showDialog by remember { mutableStateOf(false) }

        TextField(
            value = myText,
            onValueChange = { myText = it },
            modifier = Modifier.padding(24.dp),
            label = { Text("Ingrese su nombre") }
        )

        OutlinedTextField(
            value = myText,
            onValueChange = { myText = it },
            modifier = Modifier.padding(24.dp),
            label = { Text("Ingrese su nombre") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Magenta,
                unfocusedBorderColor = Color.Cyan
            )
        )

        Text(
            text = "Ejemplo de Text",
            modifier = Modifier.padding(24.dp),
            fontWeight = FontWeight.Bold
        )
        Text(text = "Este componente sirve para mostrar texto en pantalla.")

        Button(
            onClick = { buttonText = "Boton Presionado" },
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = buttonText)
        }

        OutlinedButton(
            onClick = { buttonText = "OutlineButton presionado" },
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = "OutlineButton")
        }

        TextButton(
            onClick = { buttonText = "TextButton presionado" },
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = "TextButton")
        }

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen de ejemplo",
            modifier = Modifier.padding(24.dp)
        )

        Icon(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Icono de ejemplo",
            tint = Color.Blue,
            modifier = Modifier.padding(24.dp)
        )

        Text(
            text = "ProgressBar",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        LinearProgressIndicator(modifier = Modifier.padding(24.dp))

        Text(
            text = "ProgressBar avanzado",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.padding(24.dp)
        )

        Button(
            onClick = {
                progress = if (progress >= 1f) 0f else progress + 0.1f
            },
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = "Aumentar progreso")
        }

        Text(
            text = "Switch",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(24.dp)
        ) {
            Switch(
                checked = switchChecked,
                onCheckedChange = { switchChecked = it }
            )
            Text(text = if (switchChecked) "Activado" else "Desactivado")
        }

        Text(
            text = "CheckBox",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Checkbox(
            checked = checkBoxChecked,
            onCheckedChange = { checkBoxChecked = it },
            modifier = Modifier.padding(24.dp)
        )

        Text(
            text = "CheckBox con texto",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(24.dp)
        ) {
            Checkbox(
                checked = checkBoxChecked,
                onCheckedChange = { checkBoxChecked = it }
            )
            Text(text = "Acepto los terminos")
        }

        Text(
            text = "Card",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Card(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "Contenido dentro de una Card",
                modifier = Modifier.padding(16.dp)
            )
        }

        Text(
            text = "Surface",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Surface(
            color = Color.Cyan,
            modifier = Modifier.padding(24.dp)
        ) {
            Text(
                text = "Contenido dentro de Surface",
                modifier = Modifier.padding(16.dp)
            )
        }

        Text(
            text = "BadgeBox",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        BadgedBox(
            badge = { Badge { Text(text = "3") } },
            modifier = Modifier.padding(24.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "Icono con badge"
            )
        }

        Text(
            text = "Divider",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.padding(24.dp))

        Text(
            text = "DropdownMenu",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Box(modifier = Modifier.padding(24.dp)) {
            Button(onClick = { dropdownExpanded = true }) {
                Text(text = dropdownText)
            }
            DropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Opcion 1") },
                    onClick = {
                        dropdownText = "Opcion 1"
                        dropdownExpanded = false
                    }
                )
                DropdownMenuItem(
                    text = { Text("Opcion 2") },
                    onClick = {
                        dropdownText = "Opcion 2"
                        dropdownExpanded = false
                    }
                )
            }
        }

        Text(
            text = "Slider",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            modifier = Modifier.padding(24.dp)
        )

        Text(
            text = "Section Slider",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Slider(
            value = sectionSliderValue,
            onValueChange = { sectionSliderValue = it },
            valueRange = 0f..100f,
            steps = 3,
            modifier = Modifier.padding(24.dp)
        )

        Text(
            text = "AlertDialog",
            modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            fontWeight = FontWeight.Bold
        )
        Button(
            onClick = { showDialog = true },
            modifier = Modifier.padding(24.dp)
        ) {
            Text(text = "Mostrar AlertDialog")
        }

        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text(text = "Titulo del dialogo") },
                text = { Text(text = "Este es un ejemplo de AlertDialog.") },
                confirmButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text(text = "Aceptar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text(text = "Cancelar")
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun MyScaffoldExample() {
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "ModalDrawer",
                    modifier = Modifier.padding(24.dp),
                    fontWeight = FontWeight.Bold
                )
                NavigationDrawerItem(
                    label = { Text("Opcion del menu") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("TopAppBar") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                                contentDescription = "Abrir menu"
                            )
                        }
                    }
                )
            },
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("FloatingActionButton presionado")
                        }
                    }
                ) {
                    Text(text = "+")
                }
            },
            bottomBar = {
                BottomAppBar {
                    Text(
                        text = "BottomBar",
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp)
            ) {
                Text(
                    text = "Scaffold",
                    fontWeight = FontWeight.Bold
                )
                Text(text = "Este ejemplo usa TopAppBar, SnackBar, BottomBar, FloatingActionButton y ModalDrawer.")

                Button(
                    onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar("SnackBar mostrado")
                        }
                    },
                    modifier = Modifier.padding(top = 24.dp)
                ) {
                    Text(text = "Mostrar SnackBar")
                }

                Button(
                    onClick = { scope.launch { drawerState.open() } },
                    modifier = Modifier.padding(top = 24.dp)
                ) {
                    Text(text = "Abrir ModalDrawer")
                }
            }
        }
    }
}
