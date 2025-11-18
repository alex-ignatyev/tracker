package ru.mikhailgorbach.data.model.response.attribute

data class AttributesResponse(val data: Data) {

    data class Data(val attributes: List<AttributeResponse>) {

        data class AttributeResponse(
            val key: String,
            val type: AttributeType,
            val value: String
        ) {

            enum class AttributeType {
                LONG,
                STRING,
                FLOAT,
                INT,
                DOUBLE,
                BOOLEAN
            }
        }
    }
}