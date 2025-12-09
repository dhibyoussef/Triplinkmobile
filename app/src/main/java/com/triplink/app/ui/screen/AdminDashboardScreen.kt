package com.triplink.app.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.triplink.app.data.model.Destination
import com.triplink.app.data.model.User
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.ui.screen.LoaderView

import com.triplink.app.ui.screen.LoaderView


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDestinationAdd: () -> Unit,
    onNavigateToDestinationEdit: (Int) -> Unit,
    onNavigateToUserDetails: (Int) -> Unit,
    viewModel: AdminViewModel = hiltViewModel(),
) {
    val stats by viewModel.stats.collectAsState()
    val users by viewModel.users.collectAsState()
    val destinations by viewModel.destinations.collectAsState()
    val activeTab by viewModel.activeTab.collectAsState()
    val searchTerm by viewModel.searchTerm.collectAsState()
    val filterStatus by viewModel.filterStatus.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle logout */ }) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Logout")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = getTabIndex(activeTab)) {
                listOf("Overview", "Users", "Destinations").forEachIndexed { index, title ->
                    Tab(
                        text = { Text(title) },
                        selected = getTabIndex(activeTab) == index,
                        onClick = { viewModel.setActiveTab(title.lowercase()) }
                    )
                }
            }

            when (activeTab) {
                "overview" -> OverviewTab(stats, users, destinations, onNavigateToUserDetails)
                "users" -> UsersTab(users, searchTerm, filterStatus, viewModel, onNavigateToUserDetails)
                "destinations" -> DestinationsTab(
                    destinations = destinations,
                    viewModel = viewModel,
                    onNavigateToDestinationAdd = onNavigateToDestinationAdd,
                    onNavigateToDestinationEdit = onNavigateToDestinationEdit
                )
            }
        }
    }
}

@Composable
fun OverviewTab(
    stats: ResultWrapper<Map<String, Any>>,
    users: ResultWrapper<List<User>>,
    destinations: ResultWrapper<List<Destination>>,
    onNavigateToUserDetails: (Int) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            when (stats) {
                is ResultWrapper.Success -> {
                    StatsGrid(stats.data)
                }
                is ResultWrapper.Loading -> {
                    LoaderView(modifier = Modifier.height(200.dp))
                }
                is ResultWrapper.Error -> {
                    ErrorMessage(stats.message)
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Recent Users",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        when (users) {
            is ResultWrapper.Success -> {
                items(users.data.take(6)) { user ->
                    UserListItem(user = user, onClick = { onNavigateToUserDetails(user.id) })
                }
            }
            is ResultWrapper.Loading -> {
                item { LoaderView(modifier = Modifier.height(100.dp)) }
            }
            is ResultWrapper.Error -> {
                item { ErrorMessage(users.message) }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Recent Destinations",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }

        when (destinations) {
            is ResultWrapper.Success -> {
                items(destinations.data.take(6)) { destination ->
                    DestinationListItem(destination = destination, onClick = {})
                }
            }
            is ResultWrapper.Loading -> {
                item { LoaderView(modifier = Modifier.height(100.dp)) }
            }
            is ResultWrapper.Error -> {
                item { ErrorMessage(destinations.message) }
            }
        }
    }
}

@Composable
fun StatsGrid(stats: Map<String, Any>) {
    val statItems = listOf(
        StatItem("Total Users", stats["totalUsers"]?.toString() ?: "0", Icons.Default.People, MaterialTheme.colorScheme.primary),
        StatItem("Active Users", stats["activeUsers"]?.toString() ?: "0", Icons.Default.Person, MaterialTheme.colorScheme.secondary),
        StatItem("Suspended", stats["suspendedUsers"]?.toString() ?: "0", Icons.Default.Block, MaterialTheme.colorScheme.error),
        StatItem("Pending", stats["pendingUsers"]?.toString() ?: "0", Icons.Default.Schedule, MaterialTheme.colorScheme.tertiary)
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(statItems) { stat ->
            StatCard(stat)
        }
    }
}

@Composable
fun StatCard(stat: StatItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = stat.value,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = stat.color
                    )
                    Text(
                        text = stat.title,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = stat.icon,
                    contentDescription = stat.title,
                    tint = stat.color,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}

@Composable
fun UserListItem(user: User, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        MaterialTheme.colorScheme.primary,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${user.firstName?.firstOrNull() ?: 'U'}${user.lastName?.firstOrNull() ?: 'S'}",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "${user.firstName ?: "User"} ${user.lastName ?: ""}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = user.email,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = if (user.isVerified) "Verified" else "Pending",
                style = MaterialTheme.typography.labelSmall,
                color = if (user.isVerified) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary,
                modifier = Modifier
                    .background(
                        if (user.isVerified) MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                        else MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f),
                        RoundedCornerShape(4.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
fun DestinationListItem(destination: Destination, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant,
                        RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Place,
                    contentDescription = "Destination",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = destination.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = destination.country,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (destination.rating != null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = "Rating",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = destination.rating.toString(),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun UsersTab(
    users: ResultWrapper<List<User>>,
    searchTerm: String,
    filterStatus: String,
    viewModel: AdminViewModel,
    onNavigateToUserDetails: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchTerm,
                onValueChange = { viewModel.setSearchTerm(it) },
                placeholder = { Text("Search users...") },
                modifier = Modifier.weight(1f),
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                }
            )

            OutlinedButton(onClick = { /* Show filter dialog */ }) {
                Icon(Icons.Default.FilterList, contentDescription = "Filter")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (users) {
            is ResultWrapper.Success -> {
                val filteredUsers = users.data.filter { user ->
                    user.email.contains(searchTerm, ignoreCase = true) ||
                            user.firstName?.contains(searchTerm, ignoreCase = true) == true ||
                            user.lastName?.contains(searchTerm, ignoreCase = true) == true
                }

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredUsers) { user ->
                        UserManagementCard(
                            user = user,
                            viewModel = viewModel,
                            onViewDetails = { onNavigateToUserDetails(user.id) }
                        )
                    }
                }
            }
            is ResultWrapper.Loading -> {
                LoaderView(modifier = Modifier.fillMaxSize())
            }
            is ResultWrapper.Error -> {
                ErrorMessage(users.message)
            }
        }
    }
}

@Composable
fun UserManagementCard(
    user: User,
    viewModel: AdminViewModel,
    onViewDetails: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${user.firstName?.firstOrNull() ?: 'U'}${user.lastName?.firstOrNull() ?: 'S'}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${user.firstName ?: "User"} ${user.lastName ?: ""}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Text(
                    text = if (user.isVerified) "Active" else "Pending",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (user.isVerified) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier
                        .background(
                            if (user.isVerified) MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f)
                            else MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onViewDetails,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("View")
                }

                OutlinedButton(
                    onClick = {
                        if (user.isVerified) {
                            viewModel.suspendUser(user.id)
                        } else {
                            viewModel.activateUser(user.id)
                        }
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = if (user.isVerified) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Text(if (user.isVerified) "Suspend" else "Activate")
                }

                OutlinedButton(
                    onClick = { viewModel.deleteUser(user.id) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Delete")
                }
            }
        }
    }
}

@Composable
fun DestinationsTab(
    destinations: ResultWrapper<List<Destination>>,
    viewModel: AdminViewModel,
    onNavigateToDestinationAdd: () -> Unit,
    onNavigateToDestinationEdit: (Int) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = onNavigateToDestinationAdd,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add Destination")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when (destinations) {
            is ResultWrapper.Success -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(destinations.data.chunked(2)) { rowDestinations ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            rowDestinations.forEach { destination ->
                                Box(modifier = Modifier.weight(1f)) {
                                    DestinationManagementCard(
                                        destination = destination,
                                        onEdit = { onNavigateToDestinationEdit(destination.id) },
                                        onDelete = { viewModel.deleteDestination(destination.id) }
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
            is ResultWrapper.Loading -> {
                LoaderView(modifier = Modifier.fillMaxSize())
            }
            is ResultWrapper.Error -> {
                ErrorMessage(destinations.message)
            }
        }
    }
}

@Composable
fun DestinationManagementCard(
    destination: Destination,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Place,
                    contentDescription = "Destination",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(40.dp)
                )
            }

            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = destination.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = destination.country,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    if (destination.priceMin != null) {
                        Text(
                            text = "$${destination.priceMin}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (destination.rating != null) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = "Rating",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = destination.rating.toString(),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onEdit,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Edit")
                    }

                    OutlinedButton(
                        onClick = onDelete,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}

@Composable
fun ErrorMessage(message: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.Error,
            contentDescription = "Error",
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(48.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun LoaderView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

private fun getTabIndex(tab: String): Int {
    return when (tab) {
        "overview" -> 0
        "users" -> 1
        "destinations" -> 2
        else -> 0
    }
}

data class StatItem(
    val title: String,
    val value: String,
    val icon: ImageVector,
    val color: Color
)
