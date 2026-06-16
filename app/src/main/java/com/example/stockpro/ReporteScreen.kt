import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun ReporteScreen(
    vm: StockViewModel,
    navController: NavController
){

    val total =
        vm.calcularValorTotalInventario()

    val stockCero =
        vm.totalStockCero()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ){

        Text(
            "Capital Invertido Total",
            fontSize = 30.sp
        )

        Text(
            "$$total",
            fontSize = 40.sp,
            color = Color.Blue
        )

        Spacer(
            Modifier.height(20.dp)
        )

        Text(
            "Productos sin stock: $stockCero"
        )

        Spacer(
            Modifier.height(20.dp)
        )

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {

            Text("Volver")
        }
    }
}
