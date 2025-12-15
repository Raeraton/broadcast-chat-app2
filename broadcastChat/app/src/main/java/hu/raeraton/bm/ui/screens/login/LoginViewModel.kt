package hu.raeraton.bm.ui.screens.login

import android.app.admin.FactoryResetProtectionPolicy
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import hu.raeraton.bm.BMApplication
import hu.raeraton.bm.data.users.UserInfo
import hu.raeraton.bm.domain.usecase.UsersUsecase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val users: UsersUsecase
): ViewModel() {

    private val _state = MutableStateFlow<List<UserInfo>>(listOf())
    val state = _state.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers(){
        viewModelScope.launch {
            try{
                _state.value = users.getAll().getOrThrow()
            }catch (e: Exception){
                _state.value = listOf<UserInfo>()
                Log.println(Log.ERROR, "users_database", e.toString())
            }
        }
    }

    fun createNewUser( name: String, password: String ){
        viewModelScope.launch {
            users.insert(
                UserInfo(
                    0, name, password, "", "", ""
                )
            )
        }
    }

    companion object{
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val usersUsecase = UsersUsecase(BMApplication.usersRepo)
                LoginViewModel(usersUsecase)
            }
        }
    }

}