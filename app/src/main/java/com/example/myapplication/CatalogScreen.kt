package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    operarioName: String,
    viewModel: StockViewModel,
    onProductClick: (Int) -> Unit,
    onViewReport: () -> Unit
) {
    var showCriticalOnly by remember { mutableStateOf(false) }

    val productList = if (showCriticalOnly) {
        viewModel.filtrarStockCritico()
    } else {
        viewModel.productos
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Operario: $operarioName") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onViewReport) {
                Icon(Icons.Default.Assessment, contentDescription = "Ver Reporte")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { showCriticalOnly = false },
                    modifier = Modifier.weight(1f),
                    colors = if (!showCriticalOnly) ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors()
                ) {
                    Text("Ver Todo")
                }
                Button(
                    onClick = { showCriticalOnly = true },
                    modifier = Modifier.weight(1f),
                    colors = if (showCriticalOnly) ButtonDefaults.buttonColors() else ButtonDefaults.filledTonalButtonColors()
                ) {
                    Text("Stock Crítico")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(productList) { producto ->
                    ProductCard(producto = producto, onClick = { onProductClick(producto.id) })
                }
            }
        }
    }
}

@Composable
fun ProductCard(producto: Producto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = producto.nombre, style = MaterialTheme.typography.titleLarge)
            Text(text = "Precio: $${producto.precio}", style = MaterialTheme.typography.bodyMedium)
            Text(
                text = "Stock: ${producto.stockActual}",
                color = if (producto.stockActual < 5) Color.Red else Color.Unspecified,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
