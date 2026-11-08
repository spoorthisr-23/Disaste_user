package com.example.disaste_user

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.disaste_user.ui.theme.Disaste_userTheme
import io.appwrite.Client
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Disaste_userTheme {
                Disaste_userApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun Disaste_userApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Greeting(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    FAVORITES("Favorites", R.drawable.ic_favorite),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var pingResult by rememberSaveable { mutableStateOf("") }
    
    val client = Client(context)
        .setEndpoint("https://sgp.cloud.appwrite.io/v1") // Your API Endpoint
        .setProject("6ae7636800347d9de771") // Your project ID

    Column(modifier = modifier) {
        Text(
            text = "Hello $name!",
        )
        Button(onClick = {
            scope.launch {
                try {
                    val result = client.ping()
                    pingResult = "Ping Success: $result"
                    Log.d("Appwrite", "Ping Success: $result")
                } catch (e: Exception) {
                    pingResult = "Ping Failed: ${e.message}"
                    Log.e("Appwrite", "Ping Failed", e)
                }
            }
        }) {
            Text("Ping Appwrite")
        }
        if (pingResult.isNotEmpty()) {
            Text(text = pingResult)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Disaste_userTheme {
        Greeting("Android")
    }
}