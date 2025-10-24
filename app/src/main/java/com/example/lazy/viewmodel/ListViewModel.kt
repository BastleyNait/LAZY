package com.example.lazy.viewmodel

import androidx.lifecycle.ViewModel
import com.example.lazy.data.ListItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListViewModel : ViewModel() {
    
    // Lista base de 10 elementos
    private val baseItems = listOf(
        ListItem(1, "Producto A", "Descripción detallada del producto A"),
        ListItem(2, "Producto B", "Descripción detallada del producto B"),
        ListItem(3, "Tarea Importante", "Completar el proyecto antes del viernes"),
        ListItem(4, "Reunión Equipo", "Reunión semanal con el equipo de desarrollo"),
        ListItem(5, "Compras", "Comprar ingredientes para la cena"),
        ListItem(6, "Ejercicio", "Rutina de ejercicios de 30 minutos"),
        ListItem(7, "Lectura", "Leer capítulo 5 del libro de programación"),
        ListItem(8, "Llamada Cliente", "Contactar al cliente sobre el proyecto"),
        ListItem(9, "Documentación", "Actualizar la documentación del código"),
        ListItem(10, "Backup", "Realizar backup de los archivos importantes")
    )
    
    private val _items = MutableStateFlow<List<ListItem>>(baseItems)
    val items: StateFlow<List<ListItem>> = _items.asStateFlow()
    
    private val _nombre = MutableStateFlow("")
    val nombre: StateFlow<String> = _nombre.asStateFlow()
    
    private val _descripcion = MutableStateFlow("")
    val descripcion: StateFlow<String> = _descripcion.asStateFlow()
    
    private val _idBusqueda = MutableStateFlow("")
    val idBusqueda: StateFlow<String> = _idBusqueda.asStateFlow()
    
    private val _editingItemId = MutableStateFlow<Int?>(null)
    val editingItemId: StateFlow<Int?> = _editingItemId.asStateFlow()
    
    private var nextId = 11 // Empezar desde 11 ya que tenemos 10 elementos base
    
    fun updateNombre(newNombre: String) {
        _nombre.value = newNombre
    }
    
    fun updateDescripcion(newDescripcion: String) {
        _descripcion.value = newDescripcion
    }
    
    fun updateIdBusqueda(newId: String) {
        _idBusqueda.value = newId
    }
    
    fun buscarYEditarPorId() {
        val id = _idBusqueda.value.toIntOrNull()
        if (id != null) {
            val item = _items.value.find { it.id == id }
            if (item != null) {
                _editingItemId.value = item.id
                _nombre.value = item.nombre
                _descripcion.value = item.descripcion
            }
        }
    }
    
    fun addItem() {
        if (_nombre.value.isNotBlank() && _descripcion.value.isNotBlank()) {
            val newItem = ListItem(
                id = nextId++,
                nombre = _nombre.value,
                descripcion = _descripcion.value
            )
            _items.value = _items.value + newItem
            clearForm()
        }
    }
    
    fun editItem(item: ListItem) {
        _editingItemId.value = item.id
        _nombre.value = item.nombre
        _descripcion.value = item.descripcion
    }
    
    fun updateItem() {
        val editingId = _editingItemId.value
        if (editingId != null && _nombre.value.isNotBlank() && _descripcion.value.isNotBlank()) {
            _items.value = _items.value.map { item ->
                if (item.id == editingId) {
                    item.copy(
                        nombre = _nombre.value,
                        descripcion = _descripcion.value
                    )
                } else {
                    item
                }
            }
            clearForm()
        }
    }
    
    fun deleteItem(itemId: Int) {
        _items.value = _items.value.filter { it.id != itemId }
        if (_editingItemId.value == itemId) {
            clearForm()
        }
    }
    
    private fun clearForm() {
        _nombre.value = ""
        _descripcion.value = ""
        _idBusqueda.value = ""
        _editingItemId.value = null
    }
    
    fun cancelEdit() {
        clearForm()
    }
}