package eramo.resultgate.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import eramo.resultgate.data.remote.dto.products.common.AllImagesDto

@Entity(tableName = "all_images")
data class AllImagesEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,  // Auto-generated primary key

    @ColumnInfo(name = "img_id")
    val imgId: String? = null,  // Can be nullable now

    @ColumnInfo(name = "product_id_fk")
    var productIdFk: String? = null,


    @ColumnInfo(name = "image")
    var image: String? = null,

    @ColumnInfo(name = "created")
    var created: String? = null,

    @ColumnInfo(name = "user_id")
    var userId: String? = null,

    @ColumnInfo(name = "alt")
    var alt: String? = null,
) {
    fun toAllImagesDto(): AllImagesDto {
        return AllImagesDto(
            imgId = imgId,
            productIdFk = productIdFk,
            image = image,
            created = created,
            userId = userId,
            alt = alt
        )
    }
}