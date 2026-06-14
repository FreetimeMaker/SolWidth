package com.freetime.solwidth.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.window.core.layout.WindowWidthSizeClass
import com.freetime.solwidth.data.RewardTransaction
import com.freetime.solwidth.ui.theme.SolWidthTheme
import com.freetime.solwidth.viewmodel.MainViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DonationScreen(onContinue: () -> Unit) {
    val adaptiveInfo = currentWindowAdaptiveInfo()
    val isExpanded = adaptiveInfo.windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .widthIn(max = if (isExpanded) 600.dp else 400.dp)
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.VolunteerActivism,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Welcome to SolWidth",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Early Access & Community Support",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Project Status",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "SolWidth is a decentralized bandwidth-sharing network. While our native token is in development, you can support the project and early contributors through direct donations.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Solana Donation Address",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "8xB5kxQMHr44czWYdNZTrwvho17SW23KEnAMxe7V85RR",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { /* Copy to clipboard */ }) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = "Copy")
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Button(
                onClick = onContinue,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                contentPadding = PaddingValues(16.dp)
            ) {
                Text("Enter App", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Rounded.ArrowForward, contentDescription = null)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "By continuing, you acknowledge the experimental nature of this project.",
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun DashboardScreen(viewModel: MainViewModel) {
    val isSharingEnabled by viewModel.isSharingEnabled.collectAsState()
    val isCurrentlySharing by viewModel.isCurrentlySharing.collectAsState()
    val adaptiveInfo = currentWindowAdaptiveInfo()
    val isExpanded = adaptiveInfo.windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .widthIn(max = if (isExpanded) 600.dp else 400.dp)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Monetize Your Bandwidth",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Share your idle internet and earn SolWidth rewards.",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(48.dp))

            SharingToggle(
                isEnabled = isSharingEnabled,
                onToggle = { viewModel.toggleSharing(it) }
            )

            Spacer(modifier = Modifier.height(48.dp))

            StatusCard(isCurrentlySharing = isCurrentlySharing)
        }
    }
}

@Composable
fun SharingToggle(
    isEnabled: Boolean,
    onToggle: (Boolean) -> Unit
) {
    val containerColor by animateColorAsState(
        targetValue = if (isEnabled) MaterialTheme.colorScheme.primaryContainer 
                      else MaterialTheme.colorScheme.surfaceVariant,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "color"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = MaterialTheme.shapes.extraLarge,
        onClick = { onToggle(!isEnabled) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = if (isEnabled) "Sharing Active" else "Sharing Inactive",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEnabled) "Stop earning rewards" else "Start earning rewards",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Switch(
                checked = isEnabled,
                onCheckedChange = onToggle,
                thumbContent = {
                    Icon(
                        imageVector = if (isEnabled) Icons.Rounded.Bolt else Icons.Rounded.PowerOff,
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize)
                    )
                }
            )
        }
    }
}

@Composable
fun StatusCard(isCurrentlySharing: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(2.dp)
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isCurrentlySharing) Icons.Rounded.Wifi else Icons.Rounded.WifiOff,
                contentDescription = null,
                tint = if (isCurrentlySharing) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = if (isCurrentlySharing) "Connected to Pool" else "Disconnected",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = if (isCurrentlySharing) "Your bandwidth is being monetized" else "No data is being shared currently",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun RewardsScreen(viewModel: MainViewModel) {
    val totalRewards by viewModel.totalRewards.collectAsState()
    val rewardHistory by viewModel.rewardHistory.collectAsState()
    val walletAddress by viewModel.walletAddress.collectAsState()
    val navigator = rememberListDetailPaneScaffoldNavigator<RewardTransaction>()
    val scope = rememberCoroutineScope()

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        value = navigator.scaffoldValue,
        listPane = {
            Column(modifier = Modifier.fillMaxSize()) {
                TotalRewardsHeader(totalRewards, walletAddress) {
                    viewModel.withdrawRewards()
                }
                
                Text(
                    text = "Transaction History",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(rewardHistory) { transaction ->
                        RewardItem(
                            transaction = transaction,
                            onClick = {
                                scope.launch {
                                    navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, transaction)
                                }
                            }
                        )
                    }
                }
            }
        },
        detailPane = {
            val transaction = navigator.currentDestination?.contentKey
            if (transaction != null) {
                RewardDetailScreen(transaction = transaction) {
                    scope.launch {
                        navigator.navigateBack()
                    }
                }
            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Select a transaction to see details")
                }
            }
        }
    )
}

@Composable
fun TotalRewardsHeader(
    totalRewards: Double,
    walletAddress: String,
    onWithdraw: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Available Balance", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.GeneratingTokens, contentDescription = null, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = String.format("%.2f SolWidth", totalRewards),
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Black
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (walletAddress.isEmpty()) {
                Text(
                    text = "Add a wallet address in settings to withdraw",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
            } else {
                Button(
                    onClick = onWithdraw,
                    enabled = totalRewards > 0,
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large
                ) {
                    Icon(Icons.Rounded.AccountBalanceWallet, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Withdraw to Wallet")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Target: ${walletAddress.take(4)}...${walletAddress.takeLast(4)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun RewardDetailScreen(transaction: RewardTransaction, onBack: () -> Unit) {
    val dateFormat = remember { SimpleDateFormat("EEEE, MMMM dd, yyyy 'at' HH:mm", Locale.getDefault()) }
    val isWithdrawal = transaction.amountSolWidth < 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = if (isWithdrawal) "Withdrawal Details" else "Reward Details",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        DetailItem(label = "Amount", value = "${String.format("%.6f", transaction.amountSolWidth)} SolWidth")
        DetailItem(label = "Date", value = dateFormat.format(Date(transaction.timestamp)))
        DetailItem(label = "Status", value = if (isWithdrawal) "SENT" else transaction.status.name)
        DetailItem(label = "Transaction ID", value = transaction.id)
        DetailItem(label = "Network", value = "SolWidth Network")
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { /* Open network info */ },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large
        ) {
            Icon(if (isWithdrawal) Icons.Rounded.CheckCircle else Icons.Rounded.Info, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (isWithdrawal) "Transaction Confirmed" else "Network Information")
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
        HorizontalDivider(modifier = Modifier.padding(top = 12.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
    }
}

@Composable
fun RewardItem(transaction: RewardTransaction, onClick: () -> Unit) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()) }
    val isWithdrawal = transaction.amountSolWidth < 0
    
    ListItem(
        headlineContent = { 
            Text(
                text = (if (isWithdrawal) "" else "+") + String.format("%.4f", transaction.amountSolWidth) + " SolWidth",
                color = if (isWithdrawal) MaterialTheme.colorScheme.error else Color.Unspecified
            ) 
        },
        supportingContent = { Text(dateFormat.format(Date(transaction.timestamp))) },
        leadingContent = {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = if (isWithdrawal) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer
            ) {
                Icon(
                    imageVector = if (isWithdrawal) Icons.Rounded.Upload else Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.padding(8.dp),
                    tint = if (isWithdrawal) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        },
        trailingContent = {
            Text(
                text = if (isWithdrawal) "SENT" else transaction.status.name,
                style = MaterialTheme.typography.labelSmall,
                color = if (isWithdrawal) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .clickable { onClick() },
        colors = ListItemDefaults.colors(containerColor = Color.Transparent)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: MainViewModel) {
    val isWifiOnly by viewModel.isWifiOnly.collectAsState()
    val isBatteryPriority by viewModel.isBatteryPriority.collectAsState()
    val walletAddress by viewModel.walletAddress.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Usage Controls",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        SettingsToggleItem(
            title = "Wi-Fi Only",
            subtitle = "Only share bandwidth when connected to Wi-Fi",
            icon = Icons.Rounded.Wifi,
            checked = isWifiOnly,
            onCheckedChange = { viewModel.setWifiOnly(it) }
        )

        SettingsToggleItem(
            title = "Battery Priority",
            subtitle = "Pause sharing when battery is low",
            icon = Icons.Rounded.BatteryChargingFull,
            checked = isBatteryPriority,
            onCheckedChange = { viewModel.setBatteryPriority(it) }
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            text = "Payout Settings",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = walletAddress,
            onValueChange = { viewModel.setWalletAddress(it) },
            label = { Text("Solana Wallet Address") },
            placeholder = { Text("Enter your SPL-compatible address") },
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Rounded.AccountBalanceWallet, contentDescription = null) },
            shape = MaterialTheme.shapes.large,
            singleLine = true
        )
        
        Text(
            text = "All accumulated rewards will be sent to this address upon withdrawal.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 8.dp, start = 4.dp)
        )
    }
}

@Composable
fun SettingsToggleItem(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = { Text(subtitle) },
        leadingContent = { Icon(icon, contentDescription = null) },
        trailingContent = {
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DonationPreview() {
    SolWidthTheme {
        DonationScreen(onContinue = {})
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    SolWidthTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            SharingToggle(isEnabled = true, onToggle = {})
            Spacer(modifier = Modifier.height(16.dp))
            StatusCard(isCurrentlySharing = true)
        }
    }
}
