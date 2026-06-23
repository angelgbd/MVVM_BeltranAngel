package beltran.angel.mvvm_beltranangel.viewModel

import androidx.lifecycle.ViewModel
import beltran.angel.mvvm_beltranangel.data.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PokemonViewModel: ViewModel() {

    val repository = PokemonRepository()

    private val _name = MutableStateFlow<String>("")
    val name: StateFlow<String> = _name
}