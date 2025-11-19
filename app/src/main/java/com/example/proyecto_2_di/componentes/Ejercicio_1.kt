package com.example.proyecto_2_di.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun myFuncionEjecutadora() {

    // la estrucutra que tenia pensadas era , unos botones que llamarra una funcion fun
    // que tenia todas las cosas del dialog por loq necesitaba 5 clases y me quedaba
    // muy largo tenindo que comprobar el estado de cada clase
    // Pantalla principal ERA ALGO ASIN
    //├─  - Estados: showDialog1, showDialog2, ... showDialog5
    //├─ Botones: uno para cada diálogo
    //│
    //└─ IF para mostrar cada diálogo
    //   ├─ if(showDialog1) Dialog1(onClose = ::cerrarDialogo1)
    //   ├─ if(showDialog2) Dialog2(onClose = ::cerrarDialogo2)
    //   └─ ...
    // , o como lo tengo ahaora q
    // es mejor
    // que lo tengo todo en un when para cada dialogo de 1 al 5 en el when ejecuto un alrt dialgo
    // esto esta mejor pero si me piden alertdialgo largos y compeljos y pocos
    // es mejro el de arriba pq lo tengo todo mas legigle y ordenador y no se lia todo y queda el progrma con
    // un millon de linea sin que se entienda nada

    // VARIABLES
    var showDialog by remember { mutableStateOf(0) } // 0 AL 5 , 0 ES NADA
    var message_que_aveces_me_piden by remember { mutableStateOf("NADA") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(20.dp)) {

        // el campo de texto        // E TENDIO Q PONERLE UN WEIGHT 1F A TODO PQ COMO EN COLUM SU DISPOSICION ES EN
        // ALTURA PUES EL WEIHT AFECTA SOLO EN ALTURA POR LO QUE SI QUITO EL WEIGHT SE QUEDAN PEQUEÑOS
        Text("Mensaje : $message_que_aveces_me_piden", modifier = Modifier.fillMaxWidth().weight(1f))

        Button(
            onClick = { showDialog = 1 }, modifier = Modifier.fillMaxWidth().weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            border = BorderStroke(2.dp, Color.White)
        )
        {
            Text("Dialogo 1 : Alerta de Confirmacion de Accion")

        }

        Button(
            onClick = { showDialog = 2 }, modifier = Modifier.fillMaxWidth().weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            border = BorderStroke(2.dp, Color.White)
        )
        {
            Text("Dialogo 2 : Alerta de Eliminacion Permanente")

        }

        Button(
            onClick = { showDialog = 3 }, modifier = Modifier.fillMaxWidth().weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            border = BorderStroke(2.dp, Color.White)
        )
        {
            Text("Dialogo 3 : Alerta de Informacion Importante")

        }

        Button(
            onClick = { showDialog = 4 }, modifier = Modifier.fillMaxWidth().weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            border = BorderStroke(2.dp, Color.White)
        )
        {
            Text("Dialogo 4 : Alerta de Autenticación Requerida")

        }

        Button(
            onClick = { showDialog = 5 }, modifier = Modifier.fillMaxWidth().weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            border = BorderStroke(2.dp, Color.White)
        )
        {
            Text("Dialogo 5 : Alerta de Error Critico")

        }


    }

    // AQUI PODRIA HACERLO CON EL BASIALERTIDIALGO PERO ESTE HAY QUE PERSONALIZARLO
    // MUCHO Y ME QUEDA LARGUISIMO , LO QUE ME PIDEN ES CON ALERT ADEMAS ES MAS CORTO Y
    // Y SIMPLE PARA QUE LO QUE LO VOY USAR ME VIENE MEJRO
    when (showDialog) {
        1 -> AlertDialog(
            onDismissRequest = { showDialog = 0 },
            title = { Text("Confirmación de Acción") },
            text = { Text("¿Estás seguro de que deseas continuar con esta acción?") },
            confirmButton = {
                Button(onClick = {
                    message_que_aveces_me_piden = "Acción Confirmada"
                    showDialog = 0
                }) {
                    Text("Sí")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = 0
                        message_que_aveces_me_piden = "NADA"}
                ) {
                    Text("No")
                }
            }
        )

        2 -> AlertDialog(
            onDismissRequest = { showDialog = 0 },
            title = { Text("Eliminarrr elemento") },
            text = { Text("Esta acción es irreversible. ¿Deseas eliminar este elemento?") },
            confirmButton = {
                Button(onClick = {
                    message_que_aveces_me_piden = "Eliminacion exitosoa"
                    showDialog = 0
                }) {

                    Text("Elimisdnar")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = 0
                        message_que_aveces_me_piden = "NADA"}
                ) {
                    Text("Cancelar")
                }
            }
        )

        3 -> AlertDialog(
            onDismissRequest = { showDialog = 0 },
            title = { Text("Aviso importante") },
            text = { Text("Recuerda que los cambios realizados no se pueden deshacer") },
            confirmButton = {
                Button(onClick = {
                    message_que_aveces_me_piden = "entendido del boton 3"
                    showDialog = 0
                }) { Text("ENTENDIO") }
            },

            )


        4 -> AlertDialog(
            onDismissRequest = { showDialog = 0 },
            title = { Text("REQUIERE AUTENCACCION") },
            text = { Text("Para continuar, necesitas autenticarte de nuevo") },
            confirmButton = {
                Button(onClick = {
                    message_que_aveces_me_piden = "Usuaurio autenticado"
                    showDialog = 0
                }) {
                    Text("ENTENDIO")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = 0
                        message_que_aveces_me_piden = "NADA"}
                ) {
                    Text("Cancelaarr")
                }


            }
        )

        5 -> AlertDialog(
            onDismissRequest = { showDialog = 0 },
            title = { Text("Error critico") },
            text = { Text("Se ha producido un error crítico. ¿Deseas intentar nuevamente?") },
            confirmButton = {
                Button(onClick = {
                    message_que_aveces_me_piden = "Ontento de reintento"
                    showDialog = 0
                }) {
                    Text("REINTETAR")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = 0
                        message_que_aveces_me_piden = "NADA"}
                ) {
                    Text("Cancelaarr")
                }


            }
        )


    }

}





