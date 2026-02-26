package dto

data class BibliotecaDTO(
    val llibres: List<LlibreDTO>,
    val lectors: List<LectorDTO>,
    val prestecs: List<PrestecDTO>
)