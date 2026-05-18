
package com.example.namma_vastra

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import androidx.compose.foundation.lazy.LazyRow
import android.widget.Toast
import com.example.namma_vastra.ui.components.BottomNavigationBar
import com.example.namma_vastra.ui.screens.LoomGalleryScreen
import com.example.namma_vastra.ui.screens.MaterialCostingScreen
import com.example.namma_vastra.ui.screens.TrendBoardScreen
import com.example.namma_vastra.ui.screens.WeaversStoryScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                NammaVastraApp()
            }
        }
    }
}

data class SareeItem(
    val name: String,
    val description: String,
    val image: Int,
    val price: String,
    val colors: String,
    val design: String,
    val designer: String
)

data class TrendItem(
    val title: String,
    val image: Int,
    val colors: String
)

val sareeList = listOf(

    SareeItem(
        "Royal Red Ilkal Saree",
        "Traditional Ilkal silk saree for weddings and festivals.",
        R.drawable.saree_red,
        "₹ 8,500",
        "Red, Gold, Maroon",
        "Temple Border",
        "Namma Handloom Studio"
    ),

    SareeItem(
        "Lavender Designer Saree",
        "Modern pastel silk saree collection.",
        R.drawable.saree_blue,
        "₹ 7,200",
        "Lavender, Silver, Violet",
        "Floral Design",
        "Urban Weaves"
    ),

    SareeItem(
        "Grey Corporate Saree",
        "Elegant office wear saree.",
        R.drawable.saree_blue,
        "₹ 6,900",
        "Grey, Black",
        "Minimal Design",
        "City Looms"
    ),

    SareeItem(
        "Pink Bridal Saree",
        "Premium bridal silk saree.",
        R.drawable.saree_red,
        "₹ 12,000",
        "Pink, Gold",
        "Heavy Zari",
        "Bridal Arts"
    ),

    SareeItem(
        "Green Festival Saree",
        "Traditional Karnataka handloom collection.",
        R.drawable.saree_blue,
        "₹ 7,800",
        "Green, Red",
        "Peacock Design",
        "Heritage Looms"
    ),

    SareeItem(
        "White Cotton Saree",
        "Daily wear cotton saree.",
        R.drawable.saree_red,
        "₹ 4,500",
        "White, Brown",
        "Simple Border",
        "Village Cotton Works"
    ),

    SareeItem(
        "Blue Designer Saree",
        "Premium urban silk saree.",
        R.drawable.saree_blue,
        "₹ 9,500",
        "Blue, Silver",
        "Diamond Pattern",
        "Blue Loom"
    ),

    SareeItem(
        "Golden Wedding Saree",
        "Luxury wedding silk collection.",
        R.drawable.saree_red,
        "₹ 14,000",
        "Gold, Cream",
        "Royal Bridal Design",
        "Golden Threads"
    ),

    SareeItem(
        "Classic Black Silk Saree",
        "Elegant black saree for evening events.",
        R.drawable.saree_blue,
        "₹ 10,500",
        "Black, Silver",
        "Royal Border",
        "Classic Looms"
    ),

    SareeItem(
        "Sky Blue Party Wear",
        "Modern soft silk saree.",
        R.drawable.saree_blue,
        "₹ 8,900",
        "Sky Blue, White",
        "Stone Work",
        "Urban Silk House"
    )
)

val trendList = listOf(

    TrendItem(
        "Pastel Wedding Collection",
        R.drawable.trend_pastel,
        "Pastel Pink, Lavender, Cream"
    ),

    TrendItem(
        "Modern Grey Sarees",
        R.drawable.trend_pastel,
        "Grey, Silver, Black"
    ),

    TrendItem(
        "Urban Boutique Silk",
        R.drawable.trend_pastel,
        "Blue, Ice Grey"
    ),

    TrendItem(
        "Peacock Festival Shades",
        R.drawable.trend_pastel,
        "Green, Peacock Blue"
    )
)

val cartItems = mutableStateListOf<SareeItem>()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NammaVastraApp() {

    val navController = rememberNavController()

    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )

    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(

        drawerState = drawerState,

        drawerContent = {

            ModalDrawerSheet {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Namma-Vastra",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("home")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Gallery") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("gallery")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Trend Board") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("trends")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Price Calculator") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("price")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Login") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("login")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Cart") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("cart")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Orders") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("orders")
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Weaver Story") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("story")
                    }
                )
            }
        }

    ) {

        Scaffold(

            topBar = {

                TopAppBar(

                    title = {
                        Text("Namma-Vastra")
                    },

                    navigationIcon = {

                        IconButton(

                            onClick = {

                                scope.launch {
                                    drawerState.open()
                                }
                            }

                        ) {

                            Icon(
                                Icons.Filled.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomNavigationBar(navController = navController)
            }

        ) { paddingValues ->

            NavHost(

                navController = navController,

                startDestination = "home",

                modifier = Modifier.padding(paddingValues)

            ) {

                composable("home") {
                    HomeScreen(navController)
                }

                composable("gallery") {
                    LoomGalleryScreen()
                }

                composable("trends") {
                    TrendBoardScreen()
                }

                composable("price") {
                    MaterialCostingScreen()
                }

                composable("login") {
                    LoginScreen(navController)
                }

                composable("cart") {
                    CartScreen()
                }

                composable("orders") {
                    OrderScreen()
                }

                composable("story") {
                    WeaversStoryScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavHostController) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)

    ) {

        Text(
            text = "Trending Saree Collections",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(trendList) { trend ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.width(200.dp)
                ) {
                    Column {
                        AsyncImage(
                            model = trend.image,
                            contentDescription = trend.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                        )
                        Text(
                            text = trend.title,
                            modifier = Modifier.padding(8.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("trends")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Trend Board")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("gallery")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Saree Gallery")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("price")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Price Calculator")
        }
    }
}

@Composable
fun LoginScreen(navController: NavHostController) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Weaver Login", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { 
                if (email.isNotEmpty() && password.isNotEmpty()) {
                    Toast.makeText(context, "Logged in successfully!", Toast.LENGTH_SHORT).show()
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                } else {
                    Toast.makeText(context, "Please enter email and password", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Sign In") }

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedButton(
            onClick = { 
                Toast.makeText(context, "Google Sign-In Clicked", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Sign In with Google") }
    }
}

@Composable
fun CartScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Your Cart", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        if (cartItems.isEmpty()) {
            Text("Your cart is empty.", style = MaterialTheme.typography.bodyLarge)
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                        Row(modifier = Modifier.padding(10.dp)) {
                            AsyncImage(
                                model = item.image,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp))
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(item.name, fontWeight = FontWeight.Bold)
                                Text(item.price, color = Color(0xFF006400))
                                Button(
                                    onClick = { cartItems.remove(item) },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                                ) { Text("Remove") }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { /* Checkout */ }, modifier = Modifier.fillMaxWidth()) { Text("Checkout (${cartItems.size} items)") }
        }
    }
}

@Composable
fun OrderScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("How To Order", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))
        Text("1. Open Saree Gallery")
        Spacer(modifier = Modifier.height(10.dp))
        Text("2. Select Your Favorite Saree")
        Spacer(modifier = Modifier.height(10.dp))
        Text("3. Click Order Now")
        Spacer(modifier = Modifier.height(10.dp))
        Text("4. WhatsApp Opens")
        Spacer(modifier = Modifier.height(10.dp))
        Text("5. Talk Directly To Weaver")
        Spacer(modifier = Modifier.height(10.dp))
        Text("6. Confirm Address & Payment")
    }
}
