package com.example.proyecto_2_di.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

/*
enunciado
    2. Desarrolla una aplicación de lista de tareas utilizando Jetpack Compose. La aplicación debe
    cumplir con los siguientes requisitos:
    1. Interfaz de Tareas:
    • Muestra una lista de tareas pendientes y completadas, cada una representada en una
    tarjeta (Card).
    • Incluye un indicador visual de prioridad (BadgeBox) en cada tarjeta, que refleje si
    la tarea es de prioridad alta, media o baja.
    • Separa visualmente las tareas pendientes de las completadas utilizando un separador
    (Divider).
    2. Interactividad:
    • Cada tarea debe incluir un menú desplegable (DropdownMenu) con las siguientes
    opciones:
    • Marcar como completada: Permite al usuario marcar la tarea como
    completada o revertirla a pendiente.
    • Cambiar prioridad: Da la opción de cambiar la prioridad de la tarea entre
    alta, media y baja.
 */




// clases , una tarea tiene cosas por lo que hago su clase y un enum para los tipos de prioridades
// que hay como en java
enum class Prioridad {
    ALTA, MEDIA, BAJA
}
data class Tarea (
    var nombre_tarea : String,
    var completada : Boolean,
    var prioridad : Prioridad

){
    // tengo problemas con q cuado cambio su estado en comletada , no
    // sem cmabia en la lista en si por lo q las coas no se cmabia , aunqeu se
    // me vcambie el color no se me cambia dentro de la lista creo tampoco
    var completadaEstado by mutableStateOf(completada)
    var prioridadEstado by mutableStateOf(prioridad)

}

@Composable
fun myPantallaEjercico2() {

    // me hago una lista de tareas con una cuantas
    /* val lista_de_tareas = ArrayList<Tarea>()
     lista_de_tareas.add(Tarea("tarea 1", false, Prioridad.ALTA))
     lista_de_tareas.add(Tarea("tarea 2", false, Prioridad.MEDIA))
     lista_de_tareas.add(Tarea("tarea 3", false, Prioridad.BAJA))
     lista_de_tareas.add(Tarea("tarea 4", false, Prioridad.ALTA))
     lista_de_tareas.add(Tarea("tarea 5", false, Prioridad.MEDIA))

     PQ NO SE PUEDE HACER ASIN : Cada vez que el composable se vuelva a ejecutar:
     se crea una lista nueva
     pierdes los cambios
     tareas marcadas como completadas vuelven a falso
     prioridades vuelven a las iniciales . BUENO CREO QUE SE PUEDE SI PASO LA LISTA POR PAREMTROS PERO ES MAS COLLAÑAZO TODO , MEJOR ESTO
 */


    // ahaora que tengo mis tareas me piden : Muestra una lista de tareas pendientes y completadas, cada una representada en una
    //tarjeta (Card). POR LO QUE VOY HACER ESQUE ME CREO UN CARD PARA LA COMPLETADAS Y OTRA PARA LA NO COMPLETADAS

    // en cada card metere una funcion si es completada pues completad y si es no completas no completas ,
    // estas funciones recibiran un arraylist para ver si es completada o no y creara un arraylist de su correspondiente para luego ayudamre
    // de eso y que se vean en el card


    val listaTareas = remember {
        mutableStateListOf(
            Tarea("Tarea 1", true, Prioridad.ALTA),
            Tarea("Tarea 2", false, Prioridad.MEDIA),
            Tarea("Tarea 3", true, Prioridad.BAJA),
            Tarea("Tarea 4", false, Prioridad.ALTA),
            Tarea("Tarea 5", false, Prioridad.MEDIA)
        )
    }
    /* PARA Q NO SE ME OLVIDE EL MUTABLE EN EL LIST>
    Detecta cuando: añades elementos , eliminas elementos , reemplazas elementos. ES DECIR CUALQUIER COSA Q MODIFICQUES ,
    POR LO QUE AL FINAL SI PODRIA HABERLO HECHO CON UNA LISTA SIMPLE PQ ME PENSABA QUE EL PROBLEMA DE CAMBIAAR ENTRE CARDS ERA CON
    ESTO PERO ES UNA TONTERIA , YA AL HACER MUTABLE ESOS DOS ELELEMTNOS SE RECOMPONE LO NECESARIO PARA QUE FUNCIONE
    AL HACERLA CON ESTO ( REMEMBER) SOLO HACE QUE NO SE ME CREEE CADA VEZ QUE RECOMPONGA LA PANTALLA
     */




    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
// CARD PARA COMPLETA Y CARD PARA LAS PENDIENTES
        // CARD DE COMPLETADAS
        Text("Tareas Completadas", modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Red),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                for (tarea in listaTareas) {
                    if (tarea.completadaEstado) { // cuando este hecha
                        MostrarTarea(tarea)
                    }
                }
            }
        }
    // dvisor
        Divider(color = Color.Gray, thickness = 2.dp, modifier = Modifier.padding(vertical = 16.dp))

        // CARD DE PENDIENTESSS
        Text("Tareas PendienteSD", modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Blue),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                for (tarea in listaTareas) {
                    if (!tarea.completadaEstado) { // cuendo no este hechas
                        MostrarTarea(tarea)
                    }
                }
            }
        }
    }
}

@Composable
fun MostrarTarea(tarea: Tarea) {




    var menuAbierto by remember { mutableStateOf(false) }

    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        val colorPrioridad = when (tarea.prioridadEstado) {
            Prioridad.ALTA -> Color.Red
            Prioridad.MEDIA -> Color.Yellow
            Prioridad.BAJA -> Color.Green
        }

        Badge(containerColor = colorPrioridad, modifier = Modifier.padding(end = 8.dp)) {
            Text(tarea.prioridadEstado.name)
        }

        Text(tarea.nombre_tarea, modifier = Modifier.weight(1f))

        // botonm
        IconButton(onClick = { menuAbierto = true }) {
            Text("⋮")
        }

        DropdownMenu(expanded = menuAbierto,
            onDismissRequest = { menuAbierto = false })
        {
            DropdownMenuItem(text = { Text("CAMBIAR SU ESTADO AL OTRO") }, onClick = {
                tarea.completadaEstado = !tarea.completadaEstado
                menuAbierto = false
            })

            DropdownMenuItem(text = {
                Text("Prioridad ALTAA") }, onClick =

                {
                tarea.prioridadEstado = Prioridad.ALTA
                menuAbierto = false
            })

            DropdownMenuItem(text = { Text("Prioridad MEDIA") }, onClick = {
                tarea.prioridadEstado = Prioridad.MEDIA


                menuAbierto = false
            })

            DropdownMenuItem(text = {
                Text("Prioridad BAJA") }
                , onClick = {
                tarea.prioridadEstado = Prioridad.BAJA

                menuAbierto = false
            })
        }
    }

    Divider(thickness = 1.dp, color = Color.Gray)
}

