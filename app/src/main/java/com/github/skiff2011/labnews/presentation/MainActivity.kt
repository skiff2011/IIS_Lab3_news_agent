package com.github.skiff2011.labnews.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.RssFeed
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.github.skiff2011.labnews.presentation.add.AddSubScreen
import com.github.skiff2011.labnews.presentation.news.NewsScreen
import com.github.skiff2011.labnews.presentation.subs.SubscriptionsScreen
import com.github.skiff2011.labnews.presentation.ui.theme.LabNewsTheme
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabNewsTheme {
                val backStack = remember {
                    mutableStateListOf<Destination>(Destination.Home)
                }

                NavDisplay(
                    backStack = backStack,
                    entryProvider = { destination ->
                        when (destination) {
                            is Destination.Add -> NavEntry(destination) {
                                AddSubScreen()
                            }

                            Destination.Home -> NavEntry(destination) {
                                HomeScreen(
                                    goToAddSub = {
                                        backStack.add(Destination.Add)
                                    }
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
    goToAddSub: () -> Unit,
) {
    var selectedTab by rememberSaveable {
        mutableStateOf(Tab.News)
    }

    BackHandler(selectedTab != Tab.News) {
        selectedTab = Tab.News
    }

    val notificationPermissionState = rememberPermissionState(
        android.Manifest.permission.POST_NOTIFICATIONS
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = selectedTab.title)
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (!notificationPermissionState.status.isGranted) {
                                notificationPermissionState.launchPermissionRequest()
                            }
                            goToAddSub()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = tab.icon,
                                contentDescription = tab.title
                            )
                        },
                        label = {
                            Text(text = tab.title)
                        },
                        selected = selectedTab == tab,
                        onClick = {
                            selectedTab = tab
                        }
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (selectedTab) {
                Tab.News -> NewsScreen()
                Tab.Subs -> SubscriptionsScreen()
            }
        }
    }
}

@Serializable
sealed interface Destination {
    @Serializable
    data object Home : Destination

    @Serializable
    data object Add : Destination
}

enum class Tab(val title: String, val icon: ImageVector) {
    News("News", Icons.Default.RssFeed),
    Subs("Subscriptions", Icons.Default.Settings),
}