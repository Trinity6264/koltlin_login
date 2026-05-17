package com.example.myapplication3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication3.models.LoginState
import com.example.myapplication3.ui.theme.MyApplication3Theme
import com.example.myapplication3.ui.theme.Purple40
import com.example.myapplication3.viewModels.LoginViewModel

class MainActivity : ComponentActivity() {
    val vm = LoginViewModel(ApiService());
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginPage( modifier = Modifier.padding(innerPadding), vm = vm)
                }
            }
        }
    }
}


@Composable
fun LoginPage(modifier: Modifier = Modifier, vm: LoginViewModel) {
    var emailValue by remember {
        mutableStateOf("")
    }

    var passwordValue by remember {
        mutableStateOf("")
    }
    val state by vm.loginState   // androidx.compose.runtime.getValue
    val context = LocalContext.current

    // Side-effect: show toast when state becomes Success or Error
    LaunchedEffect (state) {
        when (val s = state) {
            is LoginState.Success -> {
                Toast.makeText(context, s.message, Toast.LENGTH_SHORT).show()
//                vm.reset()
            }
            is LoginState.Error -> {
                Toast.makeText(context, s.error, Toast.LENGTH_LONG).show()
//                vm.reset()
            }
            else -> Unit
        }
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Login Page", modifier = modifier.padding(16.dp))
        Spacer(modifier = modifier.height(16.dp))
        // Here you can add your login form (TextFields for email and password, and a Button to submit)
        EmailInputText(
            modifier = modifier.padding(bottom = 8.dp),
            onChanged = { emailValue = it; },
            value = emailValue,
        )
        PasswordInputText(
            modifier = modifier.padding(bottom = 16.dp),
            onChanged = {
                passwordValue = it;
            },
            value = passwordValue,
        )
        SignInButton(
            modifier = modifier.padding(bottom = 16.dp),
            onClicked = {
                vm.login(emailValue, passwordValue);
            },
            isLoading = vm.loginState.value is LoginState.Loading
            )

    }
}

@Composable
fun EmailInputText(
    modifier: Modifier = Modifier,
    onChanged: (value: String) -> Unit,
    value: String
) {
    TextField(
        value = value,
        onValueChange = { onChanged(it) },
        placeholder = { Text("Email") },
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Unspecified, autoCorrectEnabled = false,
            keyboardType = KeyboardType.Email, imeAction = ImeAction.Next
        ),
    )
}

@Composable
fun PasswordInputText(
    modifier: Modifier = Modifier,
    onChanged: (value: String) -> Unit,
    value: String
) {
    TextField(
        value = value,
        onValueChange = { onChanged(it) },
        placeholder = { Text("Password") },
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Unspecified, autoCorrectEnabled = false,
            keyboardType = KeyboardType.Password, imeAction = ImeAction.Done
        ),
    )
}

@Composable
fun SignInButton(modifier: Modifier = Modifier, onClicked: () -> Unit, isLoading: Boolean) {
    // Here you can implement your sign-in button and its functionality
    // For example, you can use a Button composable and call the login function from your
    // ViewModel when the button is clicked.

    ElevatedButton(
        onClick = onClicked,
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Purple40,
            contentColor = Color.White,
        ),
    ) {

        if (isLoading) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.padding(vertical = 4.dp),
            )
        } else {
            Text(
                text = "Sign In",
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    color = Color.White,
                    fontSize = 20.sp,
                ),
                modifier = Modifier.padding(vertical = 4.dp),
            )
        }
    }
}