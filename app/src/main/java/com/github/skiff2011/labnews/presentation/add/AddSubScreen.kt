package com.github.skiff2011.labnews.presentation.add

import android.widget.Toast
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import com.github.skiff2011.labnews.model.SyncInterval
import com.github.skiff2011.labnews.utils.getText
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSubScreen() {
    val viewModel: AddSubViewModel = koinViewModel()
    val backPressDispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val ctx = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.subscriptionAddedFlow.collect { subscription ->
            if (subscription == null) {
                Toast.makeText(ctx, "Already Added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(ctx, "Added", Toast.LENGTH_SHORT).show()
                backPressDispatcher?.onBackPressed()
            }
        }
    }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "Add Subscription")
                },
                navigationIcon = {
                    IconButton(
                        onClick = { backPressDispatcher?.onBackPressed() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back",
                        )
                    }
                }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(16.dp)
        ) {
            val textState = rememberTextFieldState()
            OutlinedTextField(
                state = textState,
                label = { Text("Query") },
                placeholder = { Text("Enter your news query") },
                modifier = Modifier.fillMaxWidth()
            )

            var selectedInterval: SyncInterval? by remember {
                mutableStateOf(null)
            }

            Column {
                SyncInterval.entries.forEach { interval ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedInterval == interval,
                            onClick = { selectedInterval = interval }
                        )
                        Text(text = interval.getText())
                    }
                }
            }

            val buttonEnabled by remember {
                derivedStateOf {
                    textState.text.isNotBlank() && selectedInterval != null
                }
            }

            Button(
                enabled = buttonEnabled,
                onClick = {
                    viewModel.createSubscription(
                        query = textState.text.toString(),
                        interval = requireNotNull(selectedInterval)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Add".toUpperCase(Locale.current))
            }
        }
    }
}