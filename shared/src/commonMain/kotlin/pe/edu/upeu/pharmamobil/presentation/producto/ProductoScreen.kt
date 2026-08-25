package pe.edu.upeu.pharmamobil.presentation.producto

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.edu.upeu.pharmamobil.domain.model.Producto

@Composable
fun ProductoScreen() {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("Complete los datos del producto") }
    var ultimoProducto by remember { mutableStateOf<Producto?>(null) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "PHARMAMOBIL",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Registro de Producto",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del producto") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = stock,
                    onValueChange = { stock = it },
                    label = { Text("Stock") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val nombreLimpio = nombre.trim()
                        val precioNumero = precio.replace(',', '.').toDoubleOrNull()
                        val stockNumero = stock.toIntOrNull()

                        when {
                            nombreLimpio.isEmpty() -> {
                                mensaje = "Ingrese nombre del producto"
                                ultimoProducto = null
                            }

                            precioNumero == null || precioNumero <= 0.0 -> {
                                mensaje = "Ingrese precio válido"
                                ultimoProducto = null
                            }

                            stockNumero == null -> {
                                mensaje = "Ingrese stock válido"
                                ultimoProducto = null
                            }

                            stockNumero < 0 -> {
                                mensaje = "El stock no puede ser negativo"
                                ultimoProducto = null
                            }

                            else -> {
                                val producto = Producto(
                                    id = 1L,
                                    nombre = nombreLimpio,
                                    precio = precioNumero,
                                    stock = stockNumero
                                )
                                ultimoProducto = producto
                                mensaje = "Producto registrado correctamente"
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("REGISTRAR")
                }

                Text(
                    text = "Mensaje del sistema",
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = mensaje)

                ultimoProducto?.let { producto ->
                    Text(
                        text = "${producto.nombre} | S/ ${producto.precio} | Stock: ${producto.stock}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
