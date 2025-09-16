package com.matheusmartin.livrosfirebase.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.matheusmartin.livrosfirebase.datasource.DataSource
import com.matheusmartin.livrosfirebase.ui.theme.Pink40
import com.matheusmartin.livrosfirebase.ui.theme.Purple400
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InformacaoLivro(navController: NavController,nome:String?,descricao:String? ,autor:String?) {

    var scope = rememberCoroutineScope()
    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)


    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Livros", modifier = Modifier.padding(16.dp))
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") },
                    selected = false,
                    onClick = { navController.navigate("ListaLivro") }
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro de Livros") },
                    selected = false,
                    onClick = { navController.navigate("CadastroLivro") }
                )
                // ...other drawer items
            }
        }
    ) {

        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Informações") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = Color.White

                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    DrawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu,
                                contentDescription = "Icone do menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    //Text("Rodapé")
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("CadastroTarefa") }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar")
                }
            }
        ) { innerPadding ->

            Column(modifier = Modifier.fillMaxSize().padding(innerPadding).background(Pink40)) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text("📌 Nome do Livro:",fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("$nome")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text("💬 Genêro do Livro:",fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("$descricao")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text("👤 Autor do Livro:", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("$autor")
                }

            }
        }
    }
}







