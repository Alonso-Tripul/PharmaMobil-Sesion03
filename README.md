# PharmaMobil - Sesión 03

Proyecto Android Studio/Kotlin Multiplatform basado en la guía práctica de la Sesión 03.

## Qué incluye
- Módulo `shared` con código común de Compose Multiplatform.
- Modelo `Producto` en `domain/model/Producto.kt`.
- Pantalla `ProductoScreen` en `presentation/producto/ProductoScreen.kt`.
- Formulario con Nombre, Precio y Stock.
- Gestión de estado con `remember` y `mutableStateOf`.
- Validaciones solicitadas por la guía.
- Aplicación Android (`androidApp`) que abre directamente la pantalla del formulario.

## Abrir en Android Studio
1. Descomprime el ZIP.
2. Android Studio > Open.
3. Selecciona la carpeta `PharmaMobil_Sesion03`.
4. Espera el Gradle Sync.
5. Ejecuta la configuración `androidApp` en un emulador o celular.

## Casos de prueba
- Paracetamol 500 mg / 8.50 / 100 -> Producto registrado correctamente.
- Nombre vacío -> Ingrese nombre del producto.
- Precio `abc` -> Ingrese precio válido.
- Stock `-10` -> El stock no puede ser negativo.
