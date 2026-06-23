package beltran.angel.mvvm_beltranangel.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import beltran.angel.mvvm_beltranangel.viewModel.PokemonViewModel

@Composable
fun RegisterPokemonScreen(vm: PokemonViewModel = viewModel()){
    val name by vm.name.collectAsState()
}