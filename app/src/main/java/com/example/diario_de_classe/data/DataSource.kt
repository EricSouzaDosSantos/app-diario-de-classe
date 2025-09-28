package com.example.diario_de_classe.data

class DataSource {
    fun loadStudents(): List<Student> {
        return listOf(
            Student("Ana Clara", "Matemática", com.example.diario_de_classe.R.drawable.ana_clara),
            Student("Bruno Silva", "História", com.example.diario_de_classe.R.drawable.bruno_silva),
            Student("Carla Souza", "Geografia", com.example.diario_de_classe.R.drawable.carla_souza),
            Student("Daniel Oliveira", "Física", com.example.diario_de_classe.R.drawable.daniel_oliveira),
            Student("Eduarda Lima", "Química", com.example.diario_de_classe.R.drawable.eduarda_lima),
            Student("Felipe Santos", "Biologia", com.example.diario_de_classe.R.drawable.felipe_santos),
            Student("Gabriela Fernandes", "Inglês", com.example.diario_de_classe.R.drawable.gabriela_fernandes),
            Student("Hugo Costa", "Artes", com.example.diario_de_classe.R.drawable.hugo_costa),
            Student("Isabela Ribeiro", "Educação Física", com.example.diario_de_classe.R.drawable.isabela_ribeiro),
            Student("João Pedro", "Sociologia", com.example.diario_de_classe.R.drawable.joao_pedro)
        )
    }
}