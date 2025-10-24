# LAZY - Aplicación Android con LazyColumn y Actualización en Tiempo Real

**INTEGANTES**
-Chirinos Negrón Sebastian Arley 
-Cuadros Amanqui Joe Jhonny

## 📋 Descripción del Proyecto

Esta aplicación Android demuestra el uso de **LazyColumn** con **actualización en tiempo real** utilizando **Jetpack Compose** y **StateFlow**. La aplicación permite agregar, editar y eliminar elementos de una lista, con actualizaciones inmediatas en la interfaz de usuario sin necesidad de perder el foco o re-renderizar manualmente.

## 🎯 Características Principales

- ✅ **LazyColumn** para renderizado eficiente de listas
- ✅ **Actualización en tiempo real** mediante StateFlow
- ✅ **Formulario dinámico** que cambia entre modo "Agregar" y "Editar"
- ✅ **Identificación por ID** para modificaciones precisas
- ✅ **Interfaz elegante** con Material Design 3
- ✅ **Gestión de estado reactiva** con ViewModel

## 🏗️ Arquitectura de la Solución

### 1. **Modelo de Datos** (`ListItem.kt`)
```kotlin
data class ListItem(
    val id: Int,
    val nombre: String,
    val descripcion: String
)
```

### 2. **ViewModel con StateFlow** (`ListViewModel.kt`)
El ViewModel maneja todo el estado de la aplicación usando StateFlow para reactividad:

- **`_items`**: Lista de elementos (MutableStateFlow)
- **`_nombre`** y **`_descripcion`**: Campos del formulario
- **`_editingItemId`**: ID del elemento en edición (null si está agregando)

#### Funciones Principales:
- `addItem()`: Agrega nuevo elemento
- `editItem()`: Carga elemento para edición
- `updateItem()`: Actualiza elemento existente por ID
- `deleteItem()`: Elimina elemento por ID
- `clearForm()`: Limpia formulario y cancela edición

### 3. **Interfaz de Usuario** (`MainActivity.kt`)

#### Componentes Principales:

##### **Formulario Superior**
- Campos de texto reactivos conectados al ViewModel
- Botones dinámicos (Agregar/Actualizar/Cancelar)
- Título que cambia según el modo (Agregar/Modificar)

##### **LazyColumn**
- Renderizado eficiente de elementos
- Key única por ID para optimización
- Indicador visual del elemento en edición
- Botones de acción (Editar/Eliminar) por elemento

## 🔄 Flujo de Actualización en Tiempo Real

### Problema Resuelto
El problema original era que las modificaciones no se reflejaban hasta que el elemento perdía el foco. Nuestra solución:

1. **StateFlow Reactivo**: Cada cambio en el ViewModel emite automáticamente
2. **Observación Continua**: La UI observa los StateFlow con `collectAsState()`
3. **Identificación por ID**: Las actualizaciones se realizan por ID específico
4. **Re-composición Automática**: Compose re-renderiza solo los elementos afectados

### Flujo de Edición:
```
1. Usuario presiona "Editar" → editItem(item)
2. ViewModel actualiza _editingItemId y campos del formulario
3. UI se re-compone automáticamente mostrando modo edición
4. Usuario modifica campos → updateNombre/updateDescripcion
5. Usuario presiona "Actualizar" → updateItem()
6. ViewModel actualiza la lista por ID
7. UI se actualiza instantáneamente
```

## 🎨 Características de UI/UX

### **Indicadores Visuales**
- **Elemento en edición**: Fondo destacado con color primario
- **Contador de elementos**: Muestra total en tiempo real
- **Estados de botones**: Habilitados solo con datos válidos
- **Iconos intuitivos**: Edit y Delete con colores semánticos

### **Responsividad**
- **Formulario adaptativo**: Cambia entre modos sin parpadeos
- **Animaciones suaves**: Transiciones naturales de Compose
- **Feedback inmediato**: Cambios visibles al instante

## 📱 Dependencias Utilizadas

```kotlin
// ViewModel y Lifecycle
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// Material Icons
implementation("androidx.compose.material:material-icons-extended:1.5.4")

// Compose BOM (Bill of Materials)
implementation(platform(libs.androidx.compose.bom))
implementation(libs.androidx.compose.ui)
implementation(libs.androidx.compose.material3)
```

## 🔧 Configuración del Proyecto

### Requisitos:
- **Android Studio**: Flamingo o superior
- **Kotlin**: 1.8+
- **Compose**: 1.5+
- **Min SDK**: 24
- **Target SDK**: 36

### Instalación:
1. Clonar el repositorio
2. Abrir en Android Studio
3. Sync del proyecto
4. Ejecutar en dispositivo/emulador

## 💡 Conceptos Técnicos Implementados

### **1. Manejo de Estado Reactivo**
- **StateFlow**: Para emisión de estados
- **collectAsState()**: Para observación en Compose
- **Unidirectional Data Flow**: Flujo de datos en una dirección

### **2. Optimización de Rendimiento**
- **LazyColumn**: Renderizado bajo demanda
- **Key única**: Evita re-composiciones innecesarias
- **Remember**: Optimización de re-composiciones

### **3. Arquitectura MVVM**
- **Separación de responsabilidades**
- **ViewModel**: Lógica de negocio
- **Compose**: Solo presentación
- **Data Class**: Modelo inmutable

## 🎯 Casos de Uso Cubiertos

1. **Agregar Elemento**: Formulario limpio → Llenar campos → Agregar
2. **Editar Elemento**: Seleccionar elemento → Modificar → Actualizar
3. **Cancelar Edición**: Durante edición → Cancelar → Volver a modo agregar
4. **Eliminar Elemento**: Cualquier momento → Confirmar eliminación
5. **Validación**: Campos vacíos → Botones deshabilitados

## 🔍 Detalles de Implementación

### **Gestión de IDs**
```kotlin
private var nextId = 1
// Auto-incremento para IDs únicos
```

### **Actualización por ID**
```kotlin
_items.value = _items.value.map { item ->
    if (item.id == editingId) {
        item.copy(nombre = _nombre.value, descripcion = _descripcion.value)
    } else {
        item
    }
}
```

### **Indicador Visual de Edición**
```kotlin
colors = CardDefaults.cardColors(
    containerColor = if (isEditing) 
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
    else MaterialTheme.colorScheme.surface
)
```

## 🚀 Ventajas de la Solución

1. **Tiempo Real**: Sin delays ni necesidad de refresh manual
2. **Eficiencia**: Solo re-renderiza elementos afectados
3. **UX Intuitiva**: Feedback visual inmediato
4. **Escalabilidad**: Arquitectura preparada para crecimiento
5. **Mantenibilidad**: Código limpio y bien estructurado
6. **Performance**: Optimizado para listas grandes

## 📈 Posibles Mejoras Futuras

- **Persistencia**: Base de datos local (Room)
- **Animaciones**: Transiciones más elaboradas
- **Búsqueda**: Filtrado de elementos
- **Ordenamiento**: Múltiples criterios
- **Validaciones**: Más robustas
- **Temas**: Modo oscuro/claro

## 🎓 Conceptos de Android Demostrados

- **Jetpack Compose**: UI declarativa moderna
- **StateFlow**: Manejo de estado reactivo
- **ViewModel**: Arquitectura MVVM
- **Material Design 3**: Diseño moderno
- **LazyColumn**: Listas eficientes
- **Kotlin Coroutines**: Programación asíncrona

---

**Desarrollado con ❤️ usando Jetpack Compose y las mejores prácticas de Android**