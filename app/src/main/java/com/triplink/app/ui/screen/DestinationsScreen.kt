package com.triplink.app.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.triplink.app.data.model.Destination
import com.triplink.app.ui.components.DestinationCard
import com.triplink.app.ui.components.LoaderView
import com.triplink.app.ui.destinations.DestinationsViewModel
import com.triplink.app.utils.ResultWrapper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinationsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDestinationDetails: (Int) -> Unit,
    viewModel: DestinationsViewModel = hiltViewModel()
) {
    val destinations by viewModel.destinations.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val showFilters by viewModel.showFilters.collectAsState()
    val selectedDestinations by viewModel.selectedDestinations.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Destinations") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.toggleFilters() }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filters")
                    }
                    IconButton(onClick = { viewModel.toggleMap() }) {
                        Icon(Icons.Default.Map, contentDescription = "Map")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Search Bar
            SearchBar(
                query = searchQuery,
                onQueryChange = { viewModel.setSearchQuery(it) },
                onSearch = { viewModel.loadDestinations() },
                modifier = Modifier.padding(16.dp)
            )

            // Filters
            if (showFilters) {
                FiltersSection(
                    onCountryChange = { viewModel.setSelectedCountry(it) },
                    onCategoryChange = { viewModel.setSelectedCategory(it) },
                    onPriceMinChange = { viewModel.setPriceMin(it) },
                    onPriceMaxChange = { viewModel.setPriceMax(it) },
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Selected destinations count
            if (selectedDestinations.isNotEmpty()) {
                SelectedDestinationsBar(
                    count = selectedDestinations.size,
                    onClear = { viewModel.clearSelection() },
                    modifier = Modifier.padding(16.dp)
                )
            }

            // Destinations list
            when (destinations) {
                is ResultWrapper.Loading -> {
                    LoaderView(modifier = Modifier.fillMaxSize())
                }
                is ResultWrapper.Success -> {
                    val destinationsList = (destinations as ResultWrapper.Success<List<Destination>>).data
                    if (destinationsList.isEmpty()) {
                        EmptyState(modifier = Modifier.fillMaxSize())
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(destinationsList.chunked(2)) { rowDestinations ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    rowDestinations.forEach { destination ->
                                        Box(modifier = Modifier.weight(1f)) {
                                            DestinationCard(
                                                destination = destination,
                                                onCardClick = { onNavigateToDestinationDetails(destination.id) },
                                                onWishlistClick = { viewModel.toggleWishlist(destination.id) }
                                            )
                                        }
                                    }
                                    repeat(2 - rowDestinations.size) {
                                        Box(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }
                is ResultWrapper.Error -> {
                    ErrorState(
                        message = (destinations as ResultWrapper.Error).message ?: "An unknown error occurred",
                        onRetry = { viewModel.loadDestinations() },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Search destinations...") },
            modifier = Modifier.weight(1f),
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(onClick = onSearch) {
            Text("Search")
        }
    }
}

@Composable
private fun FiltersSection(
    onCountryChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onPriceMinChange: (String) -> Unit,
    onPriceMaxChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCountry by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("") }
    var priceMin by remember { mutableStateOf("") }
    var priceMax by remember { mutableStateOf("") }

    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Filters",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Country filter
            OutlinedTextField(
                value = selectedCountry,
                onValueChange = {
                    selectedCountry = it
                    onCountryChange(it)
                },
                placeholder = { Text("Country") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Category filter
            OutlinedTextField(
                value = selectedCategory,
                onValueChange = {
                    selectedCategory = it
                    onCategoryChange(it)
                },
                placeholder = { Text("Category") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Price range
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = priceMin,
                    onValueChange = {
                        priceMin = it
                        onPriceMinChange(it)
                    },
                    placeholder = { Text("Min price") },
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = priceMax,
                    onValueChange = {
                        priceMax = it
                        onPriceMaxChange(it)
                    },
                    placeholder = { Text("Max price") },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SelectedDestinationsBar(
    count: Int,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$count destinations selected",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
            TextButton(onClick = onClear) {
                Text("Clear")
            }
        }
    }
}

@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.SearchOff,
            contentDescription = "No results",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No destinations found",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Try adjusting your search or filters",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.Error,
            contentDescription = "Error",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Something went wrong",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text("Try Again")
        }
    }
}
