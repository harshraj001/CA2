package com.harsh.ca2

import android.R.id.home
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.harsh.ca2.ui.theme.CA2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CA2Theme {
                AppNav()

            }
        }
    }
}

@Composable
fun AppNav(){
    val nav=rememberNavController()
    NavHost(
        navController = nav,
        startDestination = "login"
    ){
        composable("login"){
            login(nav)
        }
        composable("home/{email}"){backTrace->
            val email=backTrace.arguments?.getString("email")?:""
            home(nav,email)
        }
    }
}

@Composable
fun login(nav: NavHostController){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        var email by remember { mutableStateOf("") }
        var pass by remember { mutableStateOf("") }
        var rem by remember { mutableStateOf(false) }
        val context= LocalContext.current
        TextField(value = email, onValueChange = {email=it}, label = {Text("Email")})
        TextField(value = pass, onValueChange = {pass=it}, label = {Text("Password")})
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rem, onCheckedChange = { rem = it })
            Text("Remember me")
        }
        Button(onClick = {
            if(email=="admin123@gmail.com"&&pass=="123"){
                if(rem){
                    nav.navigate("home/$email")
                }else{
                    Toast.makeText(context,"Correct Credentials",Toast.LENGTH_SHORT).show()
                }
            }
            else if(email.isEmpty()||pass.isEmpty()){
                Toast.makeText(context,"Please fill all fields",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(context,"Incorrect Credentials",Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Login")
        }
}
}

@Composable
fun home(nav: NavHostController,email: String){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = "Welcome $email")
        Button(onClick = { nav.popBackStack() }) {
            Text("Logout")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CA2Theme {
        AppNav()
    }
}