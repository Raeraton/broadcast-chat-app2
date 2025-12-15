package hu.raeraton.bm.ui.screens.login


import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import hu.raeraton.bm.R
import hu.raeraton.bm.ui.screens.login.LoginViewModel.Companion.factory
import kotlin.contracts.contract
import kotlin.math.log
import androidx.lifecycle.viewmodel.compose.viewModel

private enum class LoginOption {
    EXISTING, NEW
}

private fun isPasswordGood( password: String ): Boolean{
    var smallLetter = false
    var bigLetter = false
    var number = false

    for( letter in password ){
        if( 'a' <= letter  &&  letter <= 'z'  ){
            smallLetter = true
        }else if( 'A' <= letter  && letter  <= 'Z' ){
            bigLetter = true
        }else if( '0' <= letter  && letter  <= '9' ){
            number = true
        }

        if( bigLetter && smallLetter && number ) return true;
    }

    return false
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel( factory = LoginViewModel.factory )
){
    val state = viewModel.state.collectAsStateWithLifecycle().value

    var loginOption by rememberSaveable { mutableStateOf(LoginOption.EXISTING) }

    var unameCont by rememberSaveable { mutableStateOf("") }

    var passwCont by rememberSaveable { mutableStateOf("") }
    var hidePassword by rememberSaveable { mutableStateOf(false) }

    val passwordIsGood = isPasswordGood(passwCont);

    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Column (
            modifier = Modifier
                .padding(10.dp, 10.dp)
        ){
            Row (
            ){
                Surface(
                    onClick = {
                        loginOption = LoginOption.EXISTING
                    }
                ){
                    Text(
                        modifier = Modifier.padding(5.dp),
                        color = if(loginOption==LoginOption.EXISTING){
                            MaterialTheme.colorScheme.primary
                        }else{
                            MaterialTheme.colorScheme.secondary
                        },
                        text = "Existing"
                    )
                }
                Surface(
                    onClick = {
                        loginOption = LoginOption.NEW
                    }
                ) {
                    Text(
                        modifier = Modifier.padding(5.dp),
                        color = if(loginOption==LoginOption.NEW){
                            MaterialTheme.colorScheme.primary
                        }else{
                            MaterialTheme.colorScheme.secondary
                        },
                        text = "new"
                    )
                }
            }
            if( loginOption == LoginOption.EXISTING ){
                LazyColumn {
                    items(
                        items = state,
                        key = { user -> user.id },
                    ) { user ->
                        Surface(
                            onClick = { TODO() }
                        ){
                            Text( user.name )
                        }
                    }
                }
            }else {
                Column {
                    OutlinedTextField(
                        value = unameCont,
                        onValueChange = { if(unameCont.length<=32){ unameCont = it; } },
                        maxLines = 1,
                        label = { Text(stringResource(R.string.login_username_input_label)) }
                    )
                    OutlinedTextField(
                        value = passwCont,
                        onValueChange = { if(passwCont.length<=32){ passwCont = it; } },
                        maxLines = 1,
                        label = {
                            if( passwordIsGood || passwCont.isEmpty()) {
                                Text(stringResource(R.string.login_password_input_label))
                            }else{
                                Text(stringResource(R.string.login_password_input_label_wrong))
                            }
                        },
                        isError = !passwordIsGood && passwCont.isNotEmpty(),
                        visualTransformation =
                            if(hidePassword) {
                                PasswordVisualTransformation()
                            }else{
                                VisualTransformation.None },
                        trailingIcon = {
                            Surface( onClick = {hidePassword=!hidePassword} ) {
                                Text("*")
                            }
                        }
                    )
                    Button(
                        enabled = passwordIsGood && unameCont.isNotEmpty(),
                        onClick = {
                            viewModel.createNewUser(unameCont, passwCont)
                        }
                    ) {
                        Text( text = stringResource(R.string.login_button_text) )
                    }
                }
            }
        }
    }
}

@Preview( showBackground = true )
@Composable
fun LoginScreenPreview(){
    LoginScreen()
}