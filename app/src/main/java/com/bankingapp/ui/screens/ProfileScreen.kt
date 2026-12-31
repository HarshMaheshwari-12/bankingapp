package com.bankingapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bankingapp.data.MockCustomers
import com.bankingapp.ui.viewmodel.home.HomeUiState

@Composable
fun ProfileScreen(
  state: HomeUiState,
  onRetry: () -> Unit,
  onLogout: () -> Unit,
  modifier: Modifier = Modifier
) {
  val customer = state.customer ?: MockCustomers.primary

  Column(
    modifier
      .fillMaxSize()
      .padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    Icon(
      Icons.Filled.Person,
      contentDescription = null,
      modifier = Modifier
        .padding(top = 20.dp)
        .size(76.dp),
      tint = MaterialTheme.colorScheme.primary
    )
    Spacer(Modifier.height(16.dp))
    Text(
      customer.name,
      style = MaterialTheme.typography.headlineSmall,
      fontWeight = FontWeight.Bold
    )
    Spacer(Modifier.height(24.dp))
    ProfileRow("Customer ID", customer.id.toString())
    ProfileRow("Username", customer.username)
    ProfileRow("Email", customer.email)
    ProfileRow("Account status", "Active")
    ProfileNetworkStatus(
      isLoading = state.isLoading,
      error = state.error,
      onRetry = onRetry
    )
    Spacer(Modifier.height(24.dp))
    Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
      Icon(Icons.AutoMirrored.Filled.Logout, null)
      Spacer(Modifier.width(8.dp))
      Text("Log out")
    }
  }
}

@Composable
private fun ProfileRow(label: String, value: String) {
  Column(
    Modifier
      .fillMaxWidth()
      .padding(vertical = 12.dp)
  ) {
    Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(3.dp))
    Text(value, style = MaterialTheme.typography.bodyLarge)
  }
}

@Composable
private fun ProfileNetworkStatus(
  isLoading: Boolean,
  error: String?,
  onRetry: () -> Unit
) {
  when {
    isLoading -> Row(
      modifier = Modifier.padding(top = 8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      CircularProgressIndicator(
        modifier = Modifier.size(16.dp),
        strokeWidth = 2.dp
      )
      Spacer(Modifier.width(8.dp))
      Text(
        "Updating profile details…",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
    error != null -> Column(
      modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
          Icons.Filled.Warning,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.error,
          modifier = Modifier.size(16.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
          "Showing mock profile data",
          color = MaterialTheme.colorScheme.error,
          style = MaterialTheme.typography.bodySmall
        )
      }
      TextButton(onClick = onRetry) { Text("Retry network data") }
    }
  }
}
