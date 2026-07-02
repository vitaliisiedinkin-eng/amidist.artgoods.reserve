package amidist.artgoods.reserve.ui.composable.screen.checkout

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import amidist.artgoods.reserve.R
import amidist.artgoods.reserve.data.entity.OrderEntity

@Composable
fun CheckoutDialog(
    order: OrderEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onConfirm,
        title = { Text(stringResource(R.string.skqkt_checkout_dialog_title)) },
        text = {
            Text(
                text = stringResource(R.string.skqkt_checkout_dialog_order_number, order.orderNumber) +
                        "\n\n${order.description}\n\n" +
                        stringResource(R.string.skqkt_checkout_dialog_processing_message)
            )
        },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("View History")
            }
        },
    )
}