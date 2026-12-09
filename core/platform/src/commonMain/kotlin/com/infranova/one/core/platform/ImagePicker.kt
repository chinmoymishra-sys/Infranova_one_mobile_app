package com.infranova.one.core.platform

class ImagePicker(
    private val filePicker: FilePicker,
) {
    suspend fun pick(): PickedFile? = filePicker.pick(listOf("image/*"))
}
