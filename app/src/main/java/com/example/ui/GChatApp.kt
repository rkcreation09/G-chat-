package com.example.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.local.ChatMessageEntity
import com.example.ui.components.SplashOverlay
import com.example.ui.components.TeachKnowledgeDialog
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.screens.VaultScreen
import com.example.ui.state.AppTab
import com.example.ui.state.GChatViewModel
import com.example.ui.theme.GChatTheme

@Composable
fun GChatApp(
    viewModel: GChatViewModel,
    onToggleSpeak: (ChatMessageEntity) -> Unit,
    onAutoSpeak: (ChatMessageEntity) -> Unit,
    onStartVoice: () -> Unit,
    onStopVoice: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.events.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.autoSpeakEvent.collect { msg ->
            onAutoSpeak(msg)
        }
    }

    val recordAudioLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            onStartVoice()
        } else {
            viewModel.showNotice(context.getString(R.string.voice_permission_denied))
        }
    }

    val handleMicClick: () -> Unit = {
        if (state.isListening) {
            onStopVoice()
        } else if (
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            onStartVoice()
        } else {
            recordAudioLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    // Zero-permission Storage Access Framework launchers for unlimited offline packs
    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
    ) { uri ->
        if (uri != null) viewModel.importPack(uri)
    }
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json"),
    ) { uri ->
        if (uri != null) viewModel.exportPack(uri)
    }
    val sampleExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json"),
    ) { uri ->
        if (uri != null) viewModel.exportSamplePack(uri)
    }

    // Handle hardware/gesture back cleanly for secondary tabs and sheets
    BackHandler(enabled = state.showHistorySheet || state.currentTab != AppTab.CHAT) {
        when {
            state.showHistorySheet -> viewModel.setHistorySheetVisible(false)
            state.currentTab != AppTab.CHAT -> viewModel.selectTab(AppTab.CHAT)
        }
    }

    GChatTheme(themeMode = state.themeMode) {
        Box(modifier = Modifier.fillMaxSize()) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = {
                        if (!useRail) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                windowInsets = WindowInsets.navigationBars,
                            ) {
                                AppTab.entries.forEach { tab ->
                                    NavigationBarItem(
                                        selected = state.currentTab == tab,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = { TabIcon(tab) },
                                        label = { Text(tabLabel(tab)) },
                                        modifier = Modifier.testTag("nav_${tab.name.lowercase()}"),
                                    )
                                }
                            }
                        }
                    },
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    ) {
                        if (useRail) {
                            NavigationRail(
                                containerColor = MaterialTheme.colorScheme.surface,
                            ) {
                                AppTab.entries.forEach { tab ->
                                    NavigationRailItem(
                                        selected = state.currentTab == tab,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = { TabIcon(tab) },
                                        label = { Text(tabLabel(tab)) },
                                        modifier = Modifier.testTag("rail_${tab.name.lowercase()}"),
                                    )
                                }
                            }
                        }

                        Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                            when (state.currentTab) {
                                AppTab.CHAT -> ChatScreen(
                                    state = state,
                                    onSend = viewModel::sendMessage,
                                    onNewChat = viewModel::startNewChat,
                                    onOpenTeach = viewModel::openTeachDialog,
                                    onToggleSpeak = onToggleSpeak,
                                    onMicClick = handleMicClick,
                                    onToggleAutoVoice = viewModel::toggleAutoVoiceReply,
                                    onOpenHistory = viewModel::setHistorySheetVisible,
                                    onSelectSession = viewModel::openSession,
                                    onDeleteSession = viewModel::deleteSession,
                                    onClearHistory = viewModel::clearAllHistory,
                                )
                                AppTab.VAULT -> VaultScreen(
                                    state = state,
                                    onSearchChange = viewModel::updateVaultSearch,
                                    onCategorySelect = viewModel::updateVaultCategory,
                                    onAddClick = { viewModel.openTeachDialog() },
                                    onEditClick = viewModel::openEditDialog,
                                    onDeleteClick = viewModel::deleteKnowledge,
                                    onAskClick = viewModel::askFromVaultOrTools,
                                    onImportClick = {
                                        importLauncher.launch(
                                            arrayOf("application/json", "text/csv", "text/plain", "text/*"),
                                        )
                                    },
                                    onExportClick = {
                                        exportLauncher.launch("gchat_knowledge_backup.json")
                                    },
                                )
                                AppTab.TOOLS -> ToolsScreen(
                                    state = state,
                                    onTryFormula = viewModel::askFromVaultOrTools,
                                    onThemeSelect = viewModel::setThemeMode,
                                    onExportSamplePack = {
                                        sampleExportLauncher.launch("gchat_sample_pack.json")
                                    },
                                    onClearHistory = viewModel::clearAllHistory,
                                )
                            }
                        }
                    }
                }
            }

            state.teachDialog?.let { dialog ->
                TeachKnowledgeDialog(
                    initial = dialog,
                    onDismiss = viewModel::dismissTeachDialog,
                    onSave = viewModel::saveKnowledge,
                )
            }

            AnimatedVisibility(
                visible = state.showSplash,
                exit = fadeOut(),
            ) {
                SplashOverlay(onDismiss = viewModel::dismissSplash)
            }
        }
    }
}

@Composable
private fun TabIcon(tab: AppTab) {
    val iconRes = when (tab) {
        AppTab.CHAT -> R.drawable.ic_chat
        AppTab.VAULT -> R.drawable.ic_vault
        AppTab.TOOLS -> R.drawable.ic_formula
    }
    Icon(
        painter = painterResource(iconRes),
        contentDescription = null,
        modifier = Modifier.size(22.dp),
    )
}

@Composable
private fun tabLabel(tab: AppTab): String {
    return when (tab) {
        AppTab.CHAT -> stringResource(R.string.nav_chat)
        AppTab.VAULT -> stringResource(R.string.nav_vault)
        AppTab.TOOLS -> stringResource(R.string.nav_tools)
    }
}
