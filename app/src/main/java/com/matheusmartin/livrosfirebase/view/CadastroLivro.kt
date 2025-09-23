package com.matheusmartin.livrosfirebase.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.matheusmartin.livrosfirebase.datasource.Authentication
import com.matheusmartin.livrosfirebase.datasource.DataSource
import com.matheusmartin.livrosfirebase.ui.theme.Pink40
import com.matheusmartin.livrosfirebase.ui.theme.Pink80
import com.matheusmartin.livrosfirebase.ui.theme.Purple40
import com.matheusmartin.livrosfirebase.ui.theme.Purple400
import com.matheusmartin.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroLivro(navController: NavController) {

    var titulo by remember { mutableStateOf("") } //preservar o estado da variavel
    var autor by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    val Auth = Authentication()
    //Instanciando o Banco de Dados
    val dataSource = DataSource()

    var scope = rememberCoroutineScope()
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
                    title = { Text("Cadastro") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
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
                                modifier = Modifier.size(30.dp))
                        }
                    }
                )
            },

            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("ListaLivro") }) {
                    Icon(Icons.Default.Menu, contentDescription = "Adicionar")
                }

            }
        ) { innerPadding ->
            Column(

                modifier = Modifier.fillMaxSize().padding(innerPadding).background(Pink40),


                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { novoTitulo ->
                        titulo = novoTitulo
                    },
                    label = { Text(text = "Título do livro") }
                )
                Spacer(modifier = Modifier.size(10.dp))

                OutlinedTextField(
                    value = genero,
                    onValueChange = { novoGenero ->
                        genero = novoGenero
                    },
                    label = { Text(text = "Genêro") }
                )
                Spacer(modifier = Modifier.size(10.dp))

                OutlinedTextField(
                    value = autor,
                    onValueChange = { novoAutor ->
                        autor = novoAutor
                    },
                    label = { Text(text = "Autor") }
                )
                Spacer(modifier = Modifier.size(10.dp))
                Button(
                    onClick = {
                        if (titulo.isNotBlank() && genero.isNotBlank() && autor.isNotBlank()) {
                            dataSource.salvarLivro(
                                titulo,
                                genero,
                                autor,
                                onSuccess = {
                                    mensagem = "✅ Seu livro foi Cadastrado"
                                },
                                onFailure = { erro ->
                                    mensagem = "❌ Erro no cadastro do seu livro"
                                }
                            )

                            titulo = ""
                            genero = ""
                            autor = ""
                        }
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = Pink80
                    )
                ) {
                    Text(text = "Cadastrar Livro")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem)
            }
        }
    }
}
