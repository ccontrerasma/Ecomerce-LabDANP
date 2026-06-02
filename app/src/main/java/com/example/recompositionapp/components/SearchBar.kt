package com.example.recompositionapp.components
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SearchBar(
    value = homeViewModel.searchText,

    onValueChange = {
        homeViewModel.onSearchChange(it)
    },

    modifier = Modifier.weight(1f)
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        label = {
            Text("Buscar producto")
        }
    )
}