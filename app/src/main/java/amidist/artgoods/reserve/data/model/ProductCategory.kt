package amidist.artgoods.reserve.data.model

import androidx.annotation.StringRes
import amidist.artgoods.reserve.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    PAINTS(R.string.skqkt_category_paints),
    BRUSHES(R.string.skqkt_category_brushes),
    CANVAS(R.string.skqkt_category_canvas),
    DRAWING(R.string.skqkt_category_drawing),
    CRAFTS(R.string.skqkt_category_crafts),
    DECOR(R.string.skqkt_category_decor),
}
