package eramo.resultgate.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "MyFavouriteEntity")
data class MyFavouriteEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "dbId")
    var dbId: Int = 0,

    @ColumnInfo(name = "productId")
    var productId: Int? = null,

    @ColumnInfo(name = "product_name")
    var productName: String? = null,

    @ColumnInfo(name = "category_name")
    var categoryName: String? = null,

    @ColumnInfo(name = "image_url")
    var imageUrl: String? = null,

    @ColumnInfo(name = "model_number")
    var modelNumber: String? = null,

    @ColumnInfo(name = "price")
    var price: Float? = null,

    @ColumnInfo(name = "fake_price")
    var fakePrice: Float? = null,

    @ColumnInfo(name = "is_new") // في الجدول يفضل نخليها is_new
    var newFlag: Int? = null,   // ← خليته non-nullable + default value

    @ColumnInfo(name = "profit_percent")
    var profitPercent: Int? = null,
)
