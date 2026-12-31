package com.bankingapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bankingapp.data.mock.MockAccounts
import com.bankingapp.domain.model.Account
import com.bankingapp.domain.model.Customer
import com.bankingapp.ui.state.HomeUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  state: HomeUiState,
  onRetry: () -> Unit,
  modifier: Modifier = Modifier
) {
  var selectedAccountIndex by rememberSaveable { mutableStateOf<Int?>(null) }

  PullToRefreshBox(
    isRefreshing = state.isLoading,
    onRefresh = onRetry,
    modifier = modifier.fillMaxSize()
  ) {
    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(20.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
      item {
        Text(
          "Welcome to your account summary",
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold
        )
      }
      item {
        when {
          state.isLoading -> CustomerLoadingCard()
          state.error != null -> CustomerErrorCard(state.error, onRetry)
          state.customer != null -> CustomerCard(state.customer)
        }
      }
      item {
        Text(
          "Your accounts",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.SemiBold,
          modifier = Modifier.padding(top = 8.dp)
        )
      }
      items(MockAccounts.items.withIndex().toList()) { indexedAccount ->
        AccountCard(indexedAccount.value) { selectedAccountIndex = indexedAccount.index }
      }
      item {
        Text(
          "Balances and account numbers are mock data for this assessment.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )
      }
    }
  }

  selectedAccountIndex?.let { index ->
    AccountDetailsDialog(
      account = MockAccounts.items[index],
      onDismiss = { selectedAccountIndex = null }
    )
  }
}

@Composable
private fun CustomerLoadingCard() {
  Card(modifier = Modifier.fillMaxWidth()) {
    Row(
      modifier = Modifier.padding(18.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      CircularProgressIndicator(modifier = Modifier.size(28.dp), strokeWidth = 3.dp)
      Spacer(Modifier.width(14.dp))
      Column {
        Text("Loading customer details", fontWeight = FontWeight.SemiBold)
        Text(
          "Contacting JSONPlaceholder…",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }
  }
}

@Composable
private fun CustomerErrorCard(message: String, onRetry: () -> Unit) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(
      containerColor = MaterialTheme.colorScheme.errorContainer
    )
  ) {
    Column(Modifier.padding(18.dp)) {
      Text(
        "Customer details unavailable",
        color = MaterialTheme.colorScheme.onErrorContainer,
        fontWeight = FontWeight.SemiBold
      )
      Spacer(Modifier.height(5.dp))
      Text(
        message,
        color = MaterialTheme.colorScheme.onErrorContainer,
        style = MaterialTheme.typography.bodyMedium
      )
      Spacer(Modifier.height(8.dp))
      TextButton(onClick = onRetry) { Text("Retry") }
    }
  }
}

@Composable
private fun CustomerCard(customer: Customer) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(Modifier.padding(20.dp)) {
      Text(
        "Good to see you, ${customer.name.substringBefore(' ')}",
        color = MaterialTheme.colorScheme.onPrimary,
        style = MaterialTheme.typography.titleLarge
      )
      Spacer(Modifier.height(8.dp))
      Text(
        customer.name,
        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
      )
      Text(
        "@${customer.username}",
        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
      )
      Text(
        customer.email,
        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
      )
    }
  }
}

@Composable
private fun AccountCard(account: Account, onClick: () -> Unit) {
  Card(
    onClick = onClick,
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = Modifier
      .fillMaxWidth()
      .semantics {
        contentDescription =
          "${account.type}, account ${account.maskedNumber}, balance ${account.balance}"
      }
  ) {
    Row(
      modifier = Modifier.padding(18.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        Icons.Filled.AccountBalanceWallet,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(34.dp)
      )
      Spacer(Modifier.width(14.dp))
      Column(Modifier.weight(1f)) {
        Text(account.type, fontWeight = FontWeight.SemiBold)
        Text(
          account.maskedNumber,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          style = MaterialTheme.typography.bodyMedium
        )
      }
      Text(account.balance, fontWeight = FontWeight.Bold)
    }
  }
}

@Composable
private fun AccountDetailsDialog(account: Account, onDismiss: () -> Unit) {
  AlertDialog(
    onDismissRequest = onDismiss,
    title = { Text(account.type) },
    text = {
      Column {
        Text(account.maskedNumber, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        Text("Available balance")
        Text(
          account.balance,
          style = MaterialTheme.typography.headlineSmall,
          fontWeight = FontWeight.Bold
        )
      }
    },
    confirmButton = {
      TextButton(onClick = onDismiss) { Text("Close") }
    }
  )
}
