package com.example.kotlinshoppinglist.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlinshoppinglist.data.ShoppingItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingScreen(vm: ShoppingViewModel) {
    val items by vm.items.collectAsState()

    var name by remember { mutableStateOf("") }
    var qtyText by remember { mutableStateOf("1") }

    var editingItem by remember { mutableStateOf<ShoppingItem?>(null) }
    var editName by remember { mutableStateOf("") }
    var editQtyText by remember { mutableStateOf("1") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("KotlinShoppingList") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Új tétel", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Megnevezés") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                Spacer(Modifier.width(8.dp))
                OutlinedTextField(
                    value = qtyText,
                    onValueChange = { qtyText = it },
                    label = { Text("Db") },
                    modifier = Modifier.width(110.dp),
                    singleLine = true
                )
            }

            Spacer(Modifier.height(8.dp))

            Button(onClick = {
                val n = name.trim()
                val q = qtyText.toIntOrNull() ?: 1
                if (n.isNotEmpty()) {
                    vm.addItem(n, q.coerceAtLeast(1))
                    name = ""
                    qtyText = "1"
                }
            }) {
                Text("Hozzáadás")
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(12.dp))

            Text("Lista", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items, key = { it.id }) { item ->
                    ShoppingRow(
                        item = item,
                        onEdit = {
                            editingItem = item
                            editName = item.name
                            editQtyText = item.quantity.toString()
                        },
                        onDelete = { vm.deleteItem(item) }
                    )
                }
            }
        }
    }

    if (editingItem != null) {
        AlertDialog(
            onDismissRequest = { editingItem = null },
            title = { Text("Módosítás") },
            text = {
                Column {
                    OutlinedTextField(
                        value = editName,
                        onValueChange = { editName = it },
                        label = { Text("Megnevezés") },
                        singleLine = true
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editQtyText,
                        onValueChange = { editQtyText = it },
                        label = { Text("Db") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val item = editingItem ?: return@TextButton
                    val n = editName.trim()
                    val q = editQtyText.toIntOrNull() ?: item.quantity
                    if (n.isNotEmpty()) {
                        vm.updateItem(item, n, q.coerceAtLeast(1))
                        editingItem = null
                    }
                }) { Text("Mentés") }
            },
            dismissButton = {
                TextButton(onClick = { editingItem = null }) { Text("Mégse") }
            }
        )
    }
}

@Composable
private fun ShoppingRow(
    item: ShoppingItem,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.name, style = MaterialTheme.typography.titleMedium)
                Text("Mennyiség: ${item.quantity}")
            }
            TextButton(onClick = onEdit) { Text("Módosít") }
            TextButton(onClick = onDelete) { Text("Töröl") }
        }
    }
}
