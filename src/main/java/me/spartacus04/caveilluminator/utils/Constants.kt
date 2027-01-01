package me.spartacus04.caveilluminator.utils
import java.net.URI
import java.net.URL
import java.util.UUID

object Constants {
    // https://minesk.in/0e1403bf558447c5a20024510aee23a8

    const val TEXTURE_VALUE = "ewogICJ0aW1lc3RhbXAiIDogMTc4NTA4NTgwMjA0NiwKICAicHJvZmlsZUlkIiA6ICI3MWU4ODU5ODVkOGM0ZDg2ODMxODYxNDU1NjE3MDY2YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJKb3NoeV9XYXNoeSIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9mYTMxOWZhMWU4YzhkNmFjMTE0ZjMyYzgxMjA1Yzg0YjNkMzQyOTNlN2VlN2RiNGExZDM0ZmU1N2YwMTJiZGU2IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
    val TEXTURE_URL : URL =
        URI("https://textures.minecraft.net/texture/fa319fa1e8c8d6ac114f32c81205c84b3d34293e7ee7db4a1d34fe57f012bde6").toURL()
    val ILLUMINATOR_PROFILE_UUID = UUID.fromString("f47ac10b-58cc-4372-a567-0e02b2c3d479")!!
}