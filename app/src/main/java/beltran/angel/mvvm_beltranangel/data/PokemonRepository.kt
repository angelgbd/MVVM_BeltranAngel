package beltran.angel.mvvm_beltranangel.data

import beltran.angel.mvvm_beltranangel.data.models.Pokemon

class PokemonRepository {

    private val pokemons = mutableListOf<Pokemon>()

    fun addPokemon(pokemon: Pokemon){
        pokemons.add(pokemon)
    }

    fun getPokemon(): List<Pokemon> = pokemons.toList()

}