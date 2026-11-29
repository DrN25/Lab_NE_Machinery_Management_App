package com.solucionesmoviles.maquinarias.ui.screen

import android.content.res.Configuration
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.solucionesmoviles.maquinarias.ui.theme.*
import com.solucionesmoviles.maquinarias.ui.viewmodel.CatalogoReferencia
import com.solucionesmoviles.maquinarias.ui.viewmodel.DialogoConfirmacion
import com.solucionesmoviles.maquinarias.ui.viewmodel.ModuloTipo
import com.solucionesmoviles.maquinarias.ui.viewmodel.RegistroItem
import com.solucionesmoviles.maquinarias.ui.viewmodel.RolUsuario

@Composable
fun SalirButton(
    primaryColor: Color,
    texto: String = "Salir",
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.2.dp, primaryColor.copy(alpha = 0.45f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = Color(0xFFF8FAFC),
            contentColor = primaryColor
        ),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
        modifier = Modifier
            .heightIn(min = 42.dp)
            .semantics { contentDescription = texto }
    ) {
        Text(
            text = texto,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
fun FiltroChipItem(
    texto: String,
    seleccionado: Boolean,
    primaryColor: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (seleccionado) primaryColor else Color.White,
        border = if (seleccionado) null else BorderStroke(1.dp, CardBorder),
        shadowElevation = if (seleccionado) 1.dp else 0.dp,
        modifier = Modifier
            .heightIn(min = 40.dp)
            .clickable(role = Role.Tab, onClick = onClick)
            .semantics {
                contentDescription = "Filtro $texto, ${if (seleccionado) "seleccionado" else "no seleccionado"}"
            }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
        ) {
            Text(
                text = texto,
                color = if (seleccionado) Color.White else Color(0xFF475569),
                fontSize = 13.sp,
                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Composable
fun EstadoPillBadge(
    estado: String,
    completo: Boolean = false
) {
    val (fondo, texto, etiqueta) = when (estado) {
        "A" -> Triple(StatusActiveBg, StatusActiveText, if (completo) "A · Activo" else "A")
        "I" -> Triple(StatusInactiveBg, StatusInactiveText, if (completo) "I · Inactivo" else "I")
        else -> Triple(StatusDeletedBg, StatusDeletedText, if (completo) "* · Eliminado" else "*")
    }
    val descripcionAccesible = when (estado) {
        "A" -> "Estado Activo"
        "I" -> "Estado Inactivo"
        else -> "Estado Eliminado"
    }
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = fondo,
        modifier = Modifier
            .widthIn(min = 34.dp)
            .semantics { contentDescription = descripcionAccesible }
    ) {
        Text(
            text = etiqueta,
            color = texto,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun BottomActionPanel(
    seleccionada: RegistroItem,
    modulo: ModuloTipo,
    rol: RolUsuario,
    onSalirPanel: () -> Unit,
    onModificar: () -> Unit,
    onInactivar: () -> Unit,
    onReactivar: () -> Unit,
    onEliminar: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE ||
        configuration.screenWidthDp > configuration.screenHeightDp
    val fontScale = LocalDensity.current.fontScale
    val maxPanelHeight = (configuration.screenHeightDp * if (isLandscape) 0.70f else 0.55f).dp

    Surface(
        modifier = Modifier
            .widthIn(max = 680.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        color = Color.White,
        shadowElevation = 16.dp,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier
                .heightIn(max = maxPanelHeight)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = if (isLandscape) 8.dp else 12.dp)
                .navigationBarsPadding()
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(40.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFCBD5E1))
            )

            Spacer(modifier = Modifier.height(if (isLandscape) 6.dp else 8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = modulo.containerColor,
                        modifier = Modifier.widthIn(min = 42.dp)
                    ) {
                        Text(
                            text = seleccionada.codigo,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = modulo.primaryColor,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    EstadoPillBadge(seleccionada.estadoRegistro, completo = true)
                }
                SalirButton(
                    primaryColor = modulo.primaryColor,
                    texto = "Salir",
                    onClick = onSalirPanel
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = seleccionada.nombre,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF0F172A),
                maxLines = if (isLandscape) 1 else 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))

            when (seleccionada.estadoRegistro) {
                "A" -> {
                    val accionesActivas = listOfNotNull(
                        if (rol.puedeModificar) Triple("Modificar", "primary", onModificar) else null,
                        if (rol.puedeInactivar) Triple("Inactivar", "amber", onInactivar) else null,
                        if (rol.puedeEliminar) Triple("Eliminar", "red", onEliminar) else null
                    )
                    if (accionesActivas.isEmpty()) {
                        ReadOnlyPanelNotice("Solo lectura: el perfil ${rol.nombreMostrar} solo puede consultar y crear nuevos registros.")
                    } else {
                        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                            val usarFlow = maxWidth < 340.dp || (fontScale >= 1.25f && accionesActivas.size >= 3)
                            if (usarFlow) {
                                @OptIn(ExperimentalLayoutApi::class)
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    accionesActivas.forEach { (label, style, action) ->
                                        ActionPanelButton(
                                            label = label,
                                            style = style,
                                            modulo = modulo,
                                            modifier = Modifier.widthIn(min = 110.dp).heightIn(min = 48.dp),
                                            onClick = action
                                        )
                                    }
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    accionesActivas.forEach { (label, style, action) ->
                                        ActionPanelButton(
                                            label = label,
                                            style = style,
                                            modulo = modulo,
                                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                                            onClick = action
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Regla estricta: Inactivo ('I') o Eliminado ('*') NO se puede modificar ni eliminar/inactivar, SOLO Reactivar
                "I", "*" -> {
                    if (rol.puedeReactivar) {
                        Button(
                            onClick = onReactivar,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = StatusActiveBg,
                                contentColor = StatusActiveText
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Reactivar", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        ReadOnlyPanelNotice("Solo lectura: el perfil ${rol.nombreMostrar} no puede reactivar registros.")
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionPanelButton(
    label: String,
    style: String,
    modulo: ModuloTipo,
    modifier: Modifier,
    onClick: () -> Unit
) {
    when (style) {
        "primary" -> Button(
            onClick = onClick,
            modifier = modifier,
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = modulo.containerColor,
                contentColor = modulo.primaryColor
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
        "amber" -> OutlinedButton(
            onClick = onClick,
            modifier = modifier,
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusInactiveText),
            border = BorderStroke(1.2.dp, Color(0xFFF59E0B)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
        else -> OutlinedButton(
            onClick = onClick,
            modifier = modifier,
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = StatusDeletedText),
            border = BorderStroke(1.2.dp, Color(0xFFEF4444)),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun ReadOnlyPanelNotice(mensaje: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color(0xFFF1F5F9),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = mensaje,
            fontSize = 12.sp,
            color = Color(0xFF475569),
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Composable
fun ConfirmacionModalOverlay(
    dialogo: DialogoConfirmacion?,
    primaryColor: Color,
    onDescartar: () -> Unit,
    onConfirmarInactivar: (String, ModuloTipo) -> Unit,
    onConfirmarEliminar: (String, ModuloTipo) -> Unit,
    onConfirmarReactivar: (String, ModuloTipo) -> Unit,
    onConfirmarSalir: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val maxDialogHeight = (configuration.screenHeightDp * 0.86f).dp

    AnimatedVisibility(
        visible = dialogo != null,
        enter = fadeIn(),
        exit = fadeOut()
    ) {
        dialogo?.let { dlg ->
            val (titulo, cuerpo, confirmColor, onConfirm) = when (dlg) {
                is DialogoConfirmacion.Inactivar -> Quadruple(
                    "¿Inactivar ${dlg.modulo.singular}?",
                    "¿Está seguro de pasar a estado Inactivo (I) ${dlg.modulo.articuloSingular} Cód. ${dlg.item.codigo} \"${dlg.item.nombre}\"?\n\nNo aparecerá disponible para nuevas asignaciones.",
                    Color(0xFFD97706)
                ) { onConfirmarInactivar(dlg.item.codigo, dlg.modulo) }

                is DialogoConfirmacion.Eliminar -> Quadruple(
                    "¿Eliminar ${dlg.modulo.singular}?",
                    "¿Está seguro de marcar como eliminada (*) ${dlg.modulo.articuloSingular} Cód. ${dlg.item.codigo} \"${dlg.item.nombre}\"?\n\nSe aplicará un borrado lógico para conservar el historial del sistema.",
                    Color(0xFFDC2626)
                ) { onConfirmarEliminar(dlg.item.codigo, dlg.modulo) }

                is DialogoConfirmacion.Reactivar -> Quadruple(
                    "¿Reactivar ${dlg.modulo.singular}?",
                    "¿Desea reactivar ${dlg.modulo.articuloSingular} Cód. ${dlg.item.codigo} \"${dlg.item.nombre}\" y restaurar su estado a Activo (A)?",
                    Color(0xFF16A34A)
                ) { onConfirmarReactivar(dlg.item.codigo, dlg.modulo) }

                is DialogoConfirmacion.Salir -> Quadruple(
                    "¿Cerrar sesión actual?",
                    "Regresará a la pantalla de selección de rol para ingresar con otro perfil.",
                    primaryColor
                ) { onConfirmarSalir() }
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.55f))
                    .safeDrawingPadding()
                    .clickable(onClickLabel = "Cerrar diálogo") { onDescartar() },
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .widthIn(max = 460.dp)
                        .heightIn(max = maxDialogHeight)
                        .padding(12.dp)
                        .clickable(enabled = false) {},
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    shadowElevation = 24.dp
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .padding(22.dp)
                    ) {
                        Text(
                            text = titulo,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F172A),
                            modifier = Modifier.semantics { heading() }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = cuerpo,
                            fontSize = 15.sp,
                            color = Color(0xFF475569),
                            lineHeight = 22.sp
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        @OptIn(ExperimentalLayoutApi::class)
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onDescartar,
                                modifier = Modifier.heightIn(min = 48.dp),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                            ) {
                                Text("Cancelar", color = Color(0xFF475569), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            }
                            Button(
                                onClick = onConfirm,
                                modifier = Modifier.heightIn(min = 48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = confirmColor),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text("Confirmar", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

/**
 * Pantalla modal de consulta y selección de registros referenciales activos ('A'),
 * ordenados numéricamente por código y adaptados a modo horizontal y accesibilidad.
 */
@Composable
fun ReferencialLookupDialog(
    titulo: String,
    items: List<CatalogoReferencia>,
    codigoSeleccionado: String,
    primaryColor: Color,
    containerColor: Color,
    onSeleccionar: (CatalogoReferencia) -> Unit,
    onCancelar: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE ||
        configuration.screenWidthDp > configuration.screenHeightDp
    val minHeight = if (isLandscape) 220.dp else 360.dp
    val maxHeight = (configuration.screenHeightDp * 0.88f).dp

    var busqueda by rememberSaveable { mutableStateOf("") }
    val filtrados = remember(items, busqueda) {
        if (busqueda.isBlank()) items
        else items.filter {
            it.nombre.contains(busqueda, ignoreCase = true) ||
                it.codigo.contains(busqueda, ignoreCase = true)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f))
            .safeDrawingPadding()
            .imePadding()
            .clickable(onClickLabel = "Cerrar selector") { onCancelar() },
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 540.dp)
                .heightIn(min = minHeight, max = maxHeight)
                .padding(vertical = 8.dp)
                .clickable(enabled = false) {},
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            shadowElevation = 24.dp
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = titulo,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F172A),
                    modifier = Modifier.semantics { heading() }
                )
                Text(
                    text = "Solo registros activos (A), ordenados por código",
                    fontSize = 12.sp,
                    color = Color(0xFF64748B)
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = busqueda,
                    onValueChange = { busqueda = it },
                    placeholder = { Text("Filtrar por nombre o código...", fontSize = 14.sp, color = Color(0xFF64748B)) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF64748B)) },
                    trailingIcon = {
                        if (busqueda.isNotEmpty()) {
                            IconButton(onClick = { busqueda = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Limpiar búsqueda")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primaryColor,
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedPlaceholderColor = Color(0xFF94A3B8),
                        unfocusedPlaceholderColor = Color(0xFF64748B)
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (filtrados.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false)
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay registros activos disponibles",
                            fontSize = 14.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filtrados, key = { it.codigo }) { ref ->
                            val selected = ref.codigo == codigoSeleccionado
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) containerColor else Color(0xFFF8FAFC),
                                border = BorderStroke(
                                    width = if (selected) 1.5.dp else 1.dp,
                                    color = if (selected) primaryColor else CardBorder
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .clickable(role = Role.RadioButton) { onSeleccionar(ref) }
                                    .semantics(mergeDescendants = true) {
                                        contentDescription = "Código ${ref.codigo}, ${ref.nombre}, ${if (selected) "seleccionado" else "no seleccionado"}"
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (selected) primaryColor else Color(0xFFE2E8F0),
                                            modifier = Modifier.widthIn(min = 42.dp)
                                        ) {
                                            Text(
                                                text = ref.codigo,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (selected) Color.White else Color(0xFF334155),
                                                textAlign = TextAlign.Center,
                                                maxLines = 1,
                                                softWrap = false,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                        Text(
                                            text = ref.nombre,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color(0xFF0F172A)
                                        )
                                    }
                                    if (selected) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Seleccionado",
                                            tint = primaryColor
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onCancelar,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1))
                ) {
                    Text("Cancelar", fontWeight = FontWeight.SemiBold, color = Color(0xFF334155), fontSize = 15.sp)
                }
            }
        }
    }
}
