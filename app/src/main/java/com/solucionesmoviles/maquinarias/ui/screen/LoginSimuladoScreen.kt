package com.solucionesmoviles.maquinarias.ui.screen

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.solucionesmoviles.maquinarias.ui.theme.IndustrialBlue
import com.solucionesmoviles.maquinarias.ui.theme.SurfaceBg
import com.solucionesmoviles.maquinarias.ui.viewmodel.RolUsuario

/**
 * Pantalla de Login Simulado (Selector de Rol con Permisos RBAC).
 * Adaptativa para orientación vertical/horizontal, texto ampliado y lectores de pantalla.
 */
@Composable
fun LoginSimuladoScreen(
    onSeleccionarRol: (RolUsuario) -> Unit,
    onCerrarApp: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE ||
        configuration.screenWidthDp > configuration.screenHeightDp

    if (isLandscape) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceBg)
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(0.38f)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LoginBrandHeader(compact = true)
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Seleccione su perfil para ingresar:",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().semantics { heading() }
                )
                Spacer(modifier = Modifier.height(14.dp))
                CerrarAppButton(onCerrarApp = onCerrarApp)
            }

            Column(
                modifier = Modifier
                    .weight(0.62f)
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RolUsuario.entries.forEach { rol ->
                    RolCard(
                        rol = rol,
                        icono = iconoPorRol(rol),
                        onClick = { onSeleccionarRol(rol) }
                    )
                }
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceBg)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            LoginBrandHeader(compact = false)
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Seleccione su perfil para ingresar:",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E293B),
                modifier = Modifier.fillMaxWidth().semantics { heading() }
            )

            Spacer(modifier = Modifier.height(12.dp))

            RolUsuario.entries.forEach { rol ->
                RolCard(
                    rol = rol,
                    icono = iconoPorRol(rol),
                    onClick = { onSeleccionarRol(rol) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.weight(1f, fill = true))
            Spacer(modifier = Modifier.height(12.dp))

            CerrarAppButton(onCerrarApp = onCerrarApp)
        }
    }
}

@Composable
private fun LoginBrandHeader(compact: Boolean) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = IndustrialBlue,
        modifier = Modifier.size(if (compact) 52.dp else 64.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Default.PrecisionManufacturing,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(if (compact) 28.dp else 34.dp)
            )
        }
    }

    Spacer(modifier = Modifier.height(if (compact) 10.dp else 14.dp))

    Text(
        text = "Soluciones Móviles S.A.C.",
        fontSize = if (compact) 19.sp else 21.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF0F172A),
        textAlign = TextAlign.Center,
        modifier = Modifier.semantics { heading() }
    )
    Text(
        text = "Módulo 12 · Control de Maquinarias Textiles",
        fontSize = 14.sp,
        color = Color(0xFF475569),
        textAlign = TextAlign.Center
    )
}

@Composable
private fun CerrarAppButton(onCerrarApp: () -> Unit) {
    OutlinedButton(
        onClick = onCerrarApp,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
            contentDescription = null,
            tint = Color(0xFF475569),
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Cerrar aplicación",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF475569)
        )
    }
}

@Composable
private fun RolCard(
    rol: RolUsuario,
    icono: ImageVector,
    onClick: () -> Unit
) {
    val resumenPermisos = buildString {
        append("Perfil ${rol.nombreMostrar}. ")
        append(rol.descripcionPermisos)
    }
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {
                contentDescription = "$resumenPermisos. Toque para entrar."
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, rol.badgeColor.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = rol.badgeColor.copy(alpha = 0.12f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icono,
                            contentDescription = null,
                            tint = rol.badgeColor,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = rol.nombreMostrar,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = rol.descripcionPermisos,
                        fontSize = 13.sp,
                        color = Color(0xFF475569),
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            @OptIn(ExperimentalLayoutApi::class)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                ) {
                    PermisoTag("Crear", permitido = rol.puedeCrear)
                    PermisoTag("Editar", permitido = rol.puedeModificar)
                    PermisoTag("Inactivar", permitido = rol.puedeInactivar)
                    PermisoTag("Reactivar", permitido = rol.puedeReactivar)
                    PermisoTag("Eliminar", permitido = rol.puedeEliminar)
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = rol.badgeColor
                ) {
                    Text(
                        text = "Entrar",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PermisoTag(texto: String, permitido: Boolean) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = if (permitido) Color(0xFFDCFCE7) else Color(0xFFF1F5F9)
    ) {
        Text(
            text = if (permitido) "✓ $texto" else "✕ $texto",
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (permitido) Color(0xFF166534) else Color(0xFF64748B),
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

private fun iconoPorRol(rol: RolUsuario): ImageVector = when (rol) {
    RolUsuario.ADMIN -> Icons.Default.AdminPanelSettings
    RolUsuario.GERENTE -> Icons.Default.ManageAccounts
    RolUsuario.JEFE_MANT -> Icons.Default.Build
    RolUsuario.SUPERVISOR -> Icons.Default.Engineering
    RolUsuario.AUXILIAR -> Icons.Default.Badge
}
