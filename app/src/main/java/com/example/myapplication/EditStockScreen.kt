package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EditStockScreen(
    productId: Int,
    viewModel: StockViewModel,
    onBack: () -> Unit
) {
    val producto = viewModel.obtenerProducto(productId)

    if (producto == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Producto no encontrado")
            Button(onClick = onBack) {
                Text("Volver")
            }
        }
        return
    }

    var currentStock by remember { mutableIntStateOf(producto.stockActual) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = producto.nombre, style = MaterialTheme.typography.headlineMedium)
        Text(text = producto.descripcion, style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(text = "Stock Actual", style = MaterialTheme.typography.labelLarge)
        Text(text = currentStock.toString(), style = MaterialTheme.typography.displayLarge)

        Row(
            horizontalArrangement = Arrangement.spacedBy(32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = { if (currentStock > 0) currentStock-- },
                enabled = currentStock > 0
            ) {
                Text("-1", style = MaterialTheme.typography.titleLarge)
            }
            
            Button(
                onClick = { currentStock++ }
            ) {
                Text("+1", style = MaterialTheme.typography.titleLarge)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                viewModel.actualizarStock(productId, currentStock)
                onBack()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar y Volver")
        }
    }
}
