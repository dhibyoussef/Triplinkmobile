package com.triplink.app.ui.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.triplink.app.data.model.Destination
import com.triplink.app.ui.admin.AdminViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDestinationEditScreen(
    destinationId: Int? = null,
    onNavigateBack: () -> Unit,
    viewModel: AdminViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priceMin by remember { mutableStateOf("") }
    var priceMax by remember { mutableStateOf("") }
    var image by remember { mutableStateOf("") }

    LaunchedEffect(destinationId) {
        if (destinationId != null) {
            viewModel.loadDestinationDetails(destinationId)
        }
    }

    // Collect destination details if editing existing
    val selectedDestination by viewModel.selectedDestination.collectAsState()
    LaunchedEffect(selectedDestination) {
        if (selectedDestination is com.triplink.app.utils.ResultWrapper.Success && destinationId != null) {
            val dest = (selectedDestination as com.triplink.app.utils.ResultWrapper.Success<Destination>).data
            name = dest.name
            country = dest.country
            city = dest.city ?: ""
            category = dest.category ?: ""
            description = dest.description ?: ""
            priceMin = dest.priceMin?.toString() ?: ""
            priceMax = dest.priceMax?.toString() ?: ""
            image = dest.image ?: ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (destinationId == null) "Add Destination" else "Edit Destination")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Destination Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = country,
                onValueChange = { country = it },
                label = { Text("Country") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("City") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Category") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = priceMin,
                    onValueChange = { priceMin = it },
                    label = { Text("Min Price") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    )
                )

                OutlinedTextField(
                    value = priceMax,
                    onValueChange = { priceMax = it },
                    label = { Text("Max Price") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal
                    )
                )
            }

            OutlinedTextField(
                value = image,
                onValueChange = { image = it },
                label = { Text("Image URL") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val destination = Destination(
                        id = destinationId ?: 0,
                        name = name,
                        country = country,
                        city = city.takeIf { it.isNotBlank() },
                        category = category.takeIf { it.isNotBlank() },
                        description = description.takeIf { it.isNotBlank() },
                        image = image.takeIf { it.isNotBlank() },
                        images = emptyList(),
                        price = null,
                        priceMin = priceMin.toDoubleOrNull(),
                        priceMax = priceMax.toDoubleOrNull(),
                        rating = null,
                        aiRecommended = false,
                        wishlisted = false,
                        createdAt = null,
                        updatedAt = null
                    )

                    if (destinationId == null) {
                        viewModel.createDestination(destination)
                    } else {
                        viewModel.updateDestination(destinationId, destination)
                    }
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && country.isNotBlank()
            ) {
                Text("Save Destination")
            }
        }
    }
}
