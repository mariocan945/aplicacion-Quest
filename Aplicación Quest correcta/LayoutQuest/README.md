# Layout Quest — Misiones de Compose

## Objetivo

Consolidar **Box/Row/Column**, **Modifier** y **ConstraintLayout** diseñando una app sencilla pero evaluable sin código dado.

## Contexto narrativo

Eres el equipo de UI de una app de “Rutas Espaciales”. Debes construir 4 pantallas para desbloquear la misión final.

## Reglas rápidas

* **Sin** copiar layouts de internet.
* Cada misión otorga **puntos** y una **insignia**.

## Política de uso de IA
* **Se penaliza el uso de soluciones externas sin citación.**
* **Se permite el uso de IA con citación y una reflexión obligatoria** sobre qué se pidió, qué respondió la IA y qué decisiones tomó el alumno.


## Entregables

* **App Compose** con 4 pantallas y navegación básica.
* **Capturas** + breve **README** explicando decisiones de layout y *modifiers*.

---

## Misión 1 — “Hangar” (8 pts, Insignia: Fundamentos)

Construye una pantalla con:

* **Row** superior con logo a la izquierda y un contador a la derecha (*placeholders*).
* **Box** central que ocupa el resto con texto centrado “Preparando nave…”.
* **Column** inferior con dos botones separados por **Spacer**.

**Requisitos:** `Modifier.fillMaxSize()`, `Arrangement.SpaceBetween`, `Alignment` correcto, `padding`, `weight(1f)` para el `Box`.

---

## Misión 2 — “Cabina” (10 pts, Insignia: Modifiers)

Crea una tarjeta (**Card**) con:

* **Avatar circular**, nombre del piloto y rol, alineados con **Row + Spacer**.
* **Descripción** con `maxLines` y `overflow`.
* Botón **“Armar”** que se **expande al ancho** disponible.

**Requisitos:** `clip`, `size`, `background`, `padding`, `fillMaxWidth`, `testTag` en elementos clave.

---

## Misión 3 — “Carga útil” (12 pts, Insignia: Responsive)

Galería **2×N** que cambia a **3×N** cuando el ancho ≥ **600dp**.

**Requisitos:** `BoxWithConstraints` o **WindowSizeClass**, `LazyVerticalGrid`, `aspectRatio`, `contentPadding`.
**Bonus +2:** animación simple de aparición con `animate*` o `animateItemPlacement`.

---

## Misión 4 — “Acoplamiento” (15 pts, Insignia: Constraint)

Pantalla con **ConstraintLayout**:

* **Imagen central** (la nave).
* **Panel status** anclado arriba a la derecha.
* **Botón “Acoplar”** anclado a la parte baja, centrado horizontal.
* **Indicadores (chips)** encadenados bajo la imagen.

**Requisitos:** `createRefs`, `linkTo`, `constrainAs`, cadenas **horizontales o verticales**.

---

## Misión Final — “Control de misión” (5 pts, Insignia: Accesibilidad)

**Checklist de accesibilidad:**

* `contentDescription` en imágenes.
* **Contraste** suficiente.
* **Tamaños táctiles** ≥ 48dp.
* **Navegación** clara.
* Soporte de **dynamic type** razonable.

Entrega evidencia con **capturas** y **notas**.


# Estructura + `build.gradle.kts` 

## Estructura sugerida de carpetas

```
app/
  src/main/java/com/ifcd61/layoutquest/
    MainActivity.kt
    nav/AppNav.kt
    ui/HangarScreen.kt
    ui/CabinaScreen.kt
    ui/CargaUtilScreen.kt
    ui/AcoplamientoScreen.kt
    ui/ControlMisionScreen.kt
```

## `build.gradle.kts` (Módulo `:app`)

> Nota: ajusta versiones a las estables de tu entorno. Usa el BOM de Compose para simplificar.

```kotlin
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example/layoutquest"
    compileSdk = 35 // Ajusta a tu SDK disponible

    defaultConfig {
        applicationId = "com.example.layoutquest"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures { compose = true }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14" // Ajusta a tu versión de Compose Compiler
    }

    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    // BOM: alinea versiones de artefactos Compose
    implementation(platform("androidx.compose:compose-bom:2024.10.01")) // Actualiza a la última estable

    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // Navegación en Compose
    implementation("androidx.navigation:navigation-compose:2.8.3")

    // ConstraintLayout para Compose
    implementation("androidx.constraintlayout:constraintlayout-compose:1.1.0")

    debugImplementation("androidx.compose.ui:ui-tooling")
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.10.01"))
}
```

