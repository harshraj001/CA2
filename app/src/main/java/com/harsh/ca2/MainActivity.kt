package com.harsh.ca2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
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
            Login(nav)
        }
        composable("home/{email}"){backTrace->
            val email=backTrace.arguments?.getString("email")?:""
            Home(nav,email)
        }
        composable("signup"){
            Signup(nav)
        }
    }
}

@Composable
fun Login(nav: NavHostController){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        var email by remember { mutableStateOf("") }
        var pass by remember { mutableStateOf("") }
        var rem by remember { mutableStateOf(false) }
        val context= LocalContext.current
        TextField(value = email, onValueChange = {email=it}, label = {Text(stringResource(id = R.string.email))})
        TextField(value = pass, onValueChange = {pass=it}, label = {Text(stringResource(id = R.string.password))})
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rem, onCheckedChange = { rem = it })
            Text(stringResource(id = R.string.remember_me))
        }
        Button(onClick = {
            if(email=="admin123@gmail.com"&&pass=="123"){
                if(rem){
                    nav.navigate("home/$email")
                }else{
                    Toast.makeText(context, context.getString(R.string.correct_credentials), Toast.LENGTH_SHORT).show()
                }
            }
            else if(email.isEmpty()||pass.isEmpty()){
                Toast.makeText(context, context.getString(R.string.please_fill_all_fields), Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(context, context.getString(R.string.incorrect_credentials), Toast.LENGTH_SHORT).show()
            }
        }) {
            Text(stringResource(id = R.string.login))
        }
        Text(stringResource(id = R.string.dont_have_account))
        Button(onClick = { nav.navigate("signup") }) {
            Text(stringResource(id = R.string.sign_up))
        }

    }
}

@Composable
fun Home(nav: NavHostController,email: String){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(text = stringResource(id = R.string.welcome_with_email, email))
        Button(onClick = { nav.popBackStack() }) {
            Text(stringResource(id = R.string.logout))
        }
    }
}

@Composable
fun Signup(nav: NavHostController){
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        var email by remember { mutableStateOf("") }
        var pass by remember { mutableStateOf("") }
        var confirm by remember { mutableStateOf("") }
        var rem by remember { mutableStateOf(false) }
        val context = LocalContext.current

        TextField(value = email, onValueChange = { email = it }, label = { Text(stringResource(id = R.string.email)) })
        TextField(value = pass, onValueChange = { pass = it }, label = { Text(stringResource(id = R.string.password)) })
        TextField(value = confirm, onValueChange = { confirm = it }, label = { Text(stringResource(id = R.string.confirm_password)) })

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rem, onCheckedChange = { rem = it })
            Text(stringResource(id = R.string.remember_me))
        }

        Button(onClick = {
            when {
                email.isEmpty() || pass.isEmpty() || confirm.isEmpty() -> {
                    Toast.makeText(context, context.getString(R.string.please_fill_all_fields), Toast.LENGTH_SHORT).show()
                }
                pass != confirm -> {
                    Toast.makeText(context, context.getString(R.string.passwords_do_not_match), Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(context, context.getString(R.string.account_created), Toast.LENGTH_SHORT).show()
                    nav.navigate("home/$email")
                }
            }
        }) {
            Text(stringResource(id = R.string.sign_up))
        }

        Button(onClick = { nav.popBackStack() }) {
            Text(stringResource(id = R.string.back_to_login))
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