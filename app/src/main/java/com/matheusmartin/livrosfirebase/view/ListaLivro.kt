package com.matheusmartin.livrosfirebase.view

import android.graphics.Color.WHITE
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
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

import com.google.rpc.context.AttributeContext.Auth
import com.matheusmartin.livrosfirebase.datasource.Authentication
import com.matheusmartin.livrosfirebase.datasource.DataSource
import com.matheusmartin.livrosfirebase.ui.theme.Pink40
import com.matheusmartin.livrosfirebase.ui.theme.Purple400
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaLivro(navController: NavController){

    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }
    val Auth = Authentication()
    var scope = rememberCoroutineScope()

    //Carregar lista ao abrir a tela
    LaunchedEffect(Unit) {
        dataSource.listarLivros(
            onResult = { livros -> listaLivros = livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Livros", modifier = Modifier.padding(16.dp))
                HorizontalDivider()

                NavigationDrawerItem(
                    label = { Text("Usuário", fontWeight = FontWeight.Bold) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text(Auth.user?.email.toString()) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text( "Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "")} ,
                    onClick = {
                        Auth.logout()
                        navController.navigate("Login")
                    }
                )

                HorizontalDivider()
                Text("Menu de Opções", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.Bold)
                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") },
                    selected = false,
                    onClick = {navController.navigate("ListaLivro")}
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro de Livros") },
                    selected = false,
                    onClick = {navController.navigate("CadastroLivro")}
                )
                // ...other drawer items
            }
        }
    ){
        //Screen content


            Scaffold(modifier = Modifier.fillMaxSize(),
                topBar = {
                    TopAppBar(
                        title = { Text("Lista de Livros") },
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
                                Icon(Icons.Default.Menu,
                                    contentDescription = "Icone do menu",
                                    tint = Color.White,
                                    modifier = Modifier.size(30.dp))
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
                    FloatingActionButton(onClick = { navController.navigate("CadastroLivro") }) {
                        Icon(Icons.Default.Add, contentDescription = "Adicionar")
                    }
                }
            ) { innerPadding ->

                Column(modifier = Modifier.fillMaxSize().padding(innerPadding).background(Pink40)) {

                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(listaLivros) { livro ->
                            val li = livro["livro"] as? String ?: "Sem título"
                            val l = livro["genero"] as? String ?: "Sem genero"
                            val au = livro["autor"] as? String ?: "Sem autor"

                            Column(modifier = Modifier.clickable{
                                navController.navigate("InformacaoLivro/$li/$l/$au")
                            }){
                                Row(
                                    modifier = Modifier.padding(
                                        start = 10.dp,
                                        top = 10.dp,
                                        end = 10.dp
                                    )
                                ) {
                                    Text("📌 $li", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                    Icon(Icons.Default.Delete,
                                        contentDescription = "Icone para apagar qualquer livro",
                                        tint = Color.Red,
                                        modifier = Modifier.size(30.dp).clickable {
                                            dataSource.deletarLivro(livro["livro"].toString())
                                            navController.navigate("ListaLivro")

                                        }

                                    )
                                }
                                Row(
                                    modifier = Modifier.padding(
                                        start = 35.dp,
                                        top = 0.dp,
                                        end = 10.dp,
                                        bottom = 10.dp
                                    )
                                ) { Text("🖊$l") }
                                Row(
                                    modifier = Modifier.padding(
                                        start = 35.dp,
                                        top = 0.dp,
                                        end = 10.dp,
                                        bottom = 10.dp
                                    )
                                ) {
                                    Text("👤$au")

                                }
                                HorizontalDivider(color = Color.Black)
                            }
                        }
                    }
                    Text(text = mensagem, modifier = Modifier.padding(8.dp))
                }
            }
    }
}

