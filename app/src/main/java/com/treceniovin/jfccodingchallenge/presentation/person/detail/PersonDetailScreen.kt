package com.treceniovin.jfccodingchallenge.presentation.person.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.treceniovin.jfccodingchallenge.presentation.util.UiEvent
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PersonDetailScreen(
    onPopBackStack: () -> Unit,
    onNavigateToTasks: (Long) -> Unit,
    viewModel: PersonDetailViewModel = hiltViewModel()
) {
    val state = viewModel.state.value
    val scrollState = rememberScrollState()

    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                is UiEvent.PopBackStack -> onPopBackStack()
                is UiEvent.ShowSnackbar -> {
                    // Handle snackbar if needed, or pass it up
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = if (state.isEditing) "Edit Person" else "Add Person", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onPopBackStack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (state.isEditing) {
                        IconButton(onClick = { onNavigateToTasks(state.id) }) {
                            Icon(imageVector = Icons.Default.Assignment, contentDescription = "View Tasks")
                        }
                    }
                },
                windowInsets = TopAppBarDefaults.windowInsets,
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.onEvent(PersonDetailEvent.SavePerson)
            }) {
                Icon(imageVector = Icons.Rounded.Check, contentDescription = "Save")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = state.firstName,
                onValueChange = { viewModel.onEvent(PersonDetailEvent.EnteredFirstName(it)) },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.lastName,
                onValueChange = { viewModel.onEvent(PersonDetailEvent.EnteredLastName(it)) },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.email,
                onValueChange = { viewModel.onEvent(PersonDetailEvent.EnteredEmail(it)) },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = state.phoneNumber,
                onValueChange = { viewModel.onEvent(PersonDetailEvent.EnteredPhoneNumber(it)) },
                label = { Text("Phone Number") },
                modifier = Modifier.fillMaxWidth()
            )

            Text(text = "Business", style = MaterialTheme.typography.titleMedium)
            
            // Simple Business Selection (Dropdown or RadioButtons)
            state.businesses.forEach { business ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = state.businessId == business.id,
                        onClick = { viewModel.onEvent(PersonDetailEvent.SelectedBusiness(business.id)) }
                    )
                    Text(text = business.name)
                }
            }
            // Option for no business
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                RadioButton(
                    selected = state.businessId == null,
                    onClick = { viewModel.onEvent(PersonDetailEvent.SelectedBusiness(null)) }
                )
                Text(text = "None")
            }

            Text(text = "Tags", style = MaterialTheme.typography.titleMedium)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.allTags.forEach { tag ->
                    val isSelected = state.selectedTags.any { it.id == tag.id }
                    FilterChip(
                        selected = isSelected,
                        onClick = { viewModel.onEvent(PersonDetailEvent.ToggleTag(tag)) },
                        label = { Text(tag.name) },
                        shape = CircleShape,
                        colors = FilterChipDefaults.filterChipColors(
                            labelColor = Color.Black,
                            selectedLabelColor = MaterialTheme.colorScheme.primary,
                            containerColor = Color.Transparent,
                            selectedContainerColor = Color.Transparent
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = Color.Gray,
                            selectedBorderColor = MaterialTheme.colorScheme.primary,
                            borderWidth = 1.dp,
                            selectedBorderWidth = 1.dp
                        )
                    )
                }
            }
        }
    }
}
