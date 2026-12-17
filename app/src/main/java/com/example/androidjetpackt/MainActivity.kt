package com.example.androidjetpackt

//import com.example.androidjetpackt.JetpackComposeLearnings.paging.manualPaging.ui.ProductScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.androidjetpackt.pagination3.paging3.presentation.ui.ProductScreen
import com.example.androidjetpackt.project.coffeeapp.screens.welcomescreen.WelcomeScreenUI
import com.example.androidjetpackt.ui.theme.AndroidJetpackTTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidJetpackTTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    TextEx("Login", modifier = Modifier.padding(innerPadding))
//                    TextFieldExample( modifier = Modifier.padding(top = 100.dp))
//                    OutlinedTextFieldExample(modifier = Modifier.padding(top = 200.dp))
//                    Column(
//                        horizontalAlignment = Alignment.CenterHorizontally,
//                        modifier = Modifier
//                            .padding(innerPadding)
//                            .fillMaxWidth()
//                            .background(color = Color.Cyan)
//                    ) {
//                        Spacer(modifier = Modifier.height(100.dp))
//                        TextEx("Login", modifier = Modifier.padding())
//                        Spacer(modifier = Modifier.height(60.dp))
//                        TextFieldExample(modifier = Modifier.padding())
//                        Spacer(modifier = Modifier.height(20.dp))
//                        OutlinedTextFieldExample(modifier = Modifier.padding())
//                    }

//                    ColumnExample()
//                    BoxLayoutExample()
//                    ImagesAndIconsExample()

//                    AllButtonExample()
//                    CardExample()
                    // StateManagementExample()
//                    StateHoistingExampleParent()
//                    AlertDialogExample()
//                    NavGraph()

//                    NormalVerticalScrollExample()
//                    LazyColumnExample()
//                    LazyRowExample()
//                    NestedLazyColumnRow()

//                    ScaffoldExample()
//                    NavBarNavGraph()
//                    SnackBarExample()

//                    ProScreen()
//                    ProductScreen()
//                    ProductScreen(
                    WelcomeScreenUI()
                }
            }
        }
    }
}