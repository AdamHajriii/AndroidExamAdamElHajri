package com.example.tunisiaheritagequest.data

import com.example.tunisiaheritagequest.model.Category
import com.example.tunisiaheritagequest.model.Question

object QuestionRepository {

    val questions: List<Question> = listOf(

        // Roman Heritage - 10 questions
        Question(
            id = 1,
            category = Category.Roman,
            imageName = "el_jem_amphitheatre",
            source = "Wikimedia Commons",
            prompt = "What is the name of this monument?",
            options = listOf(
                "Amphitheatre of El Jem",
                "Dougga Theatre",
                "Carthage Baths",
                "Bulla Regia Villas"
            ),
            correctIndex = 0,
            explanation = "The Amphitheatre of El Jem is one of the best preserved Roman amphitheatres in the world."
        ),

        Question(
            id = 2,
            category = Category.Roman,
            imageName = "dougga_capitol",
            source = "Wikimedia Commons",
            prompt = "Which Roman site contains this Capitol temple?",
            options = listOf(
                "Utica",
                "Dougga",
                "Sbeitla",
                "Carthage"
            ),
            correctIndex = 1,
            explanation = "Dougga is a major Roman archaeological site in northern Tunisia."
        ),

        Question(
            id = 3,
            category = Category.Roman,
            imageName = "antonine_baths_carthage",
            source = "Wikimedia Commons",
            prompt = "This image shows the remains of which Roman complex?",
            options = listOf(
                "El Jem Arena",
                "Zaghouan Aqueduct",
                "Antonine Baths",
                "Sbeitla Forum"
            ),
            correctIndex = 2,
            explanation = "The Antonine Baths were a large Roman bath complex in ancient Carthage."
        ),

        Question(
            id = 4,
            category = Category.Roman,
            imageName = "sbeitla_capitol",
            source = "Wikimedia Commons",
            prompt = "Which site is famous for three Roman temples standing side by side?",
            options = listOf(
                "Bulla Regia",
                "Thuburbo Majus",
                "Kerkouane",
                "Sbeitla"
            ),
            correctIndex = 3,
            explanation = "Sbeitla, ancient Sufetula, is known for its Roman forum and three temples."
        ),

        Question(
            id = 5,
            category = Category.Roman,
            imageName = "bulla_regia_house",
            source = "Wikimedia Commons",
            prompt = "What makes Bulla Regia especially famous?",
            options = listOf(
                "Underground Roman houses",
                "A giant lighthouse",
                "A Punic naval port",
                "A medieval minaret"
            ),
            correctIndex = 0,
            explanation = "Bulla Regia is famous for underground Roman villas decorated with mosaics."
        ),

        Question(
            id = 6,
            category = Category.Roman,
            imageName = "thuburbo_majus",
            source = "Wikimedia Commons",
            prompt = "Which Roman city is shown here?",
            options = listOf(
                "Mahdia",
                "Thuburbo Majus",
                "Kairouan",
                "Tataouine"
            ),
            correctIndex = 1,
            explanation = "Thuburbo Majus contains temples, baths, and a forum from the Roman period."
        ),

        Question(
            id = 7,
            category = Category.Roman,
            imageName = "zaghouan_aqueduct",
            source = "Wikimedia Commons",
            prompt = "What was the purpose of this Roman structure?",
            options = listOf(
                "Defending the city",
                "Hosting games",
                "Carrying water",
                "Storing grain"
            ),
            correctIndex = 2,
            explanation = "The Zaghouan aqueduct carried water toward Carthage."
        ),

        Question(
            id = 8,
            category = Category.Roman,
            imageName = "makthar_arch",
            source = "Wikimedia Commons",
            prompt = "This Roman archaeological site is located in which town?",
            options = listOf(
                "Sousse",
                "Tozeur",
                "Nabeul",
                "Makthar"
            ),
            correctIndex = 3,
            explanation = "Makthar preserves important Roman remains, including arches and baths."
        ),

        Question(
            id = 9,
            category = Category.Roman,
            imageName = "dougga_theatre",
            source = "Wikimedia Commons",
            prompt = "What type of Roman building is this?",
            options = listOf(
                "Aqueduct",
                "Theatre",
                "Amphitheatre",
                "Basilica"
            ),
            correctIndex = 1,
            explanation = "Roman theatres were used for performances and public entertainment."
        ),

        Question(
            id = 10,
            category = Category.Roman,
            imageName = "carthage_roman_villas",
            source = "Wikimedia Commons",
            prompt = "These remains belong to which ancient city?",
            options = listOf(
                "El Kef",
                "Gafsa",
                "Ancient Carthage",
                "Gabes"
            ),
            correctIndex = 2,
            explanation = "Carthage became a major Roman city after the Punic period."
        ),


        // Islamic Heritage - 10 questions
        Question(
            id = 11,
            category = Category.Islamic,
            imageName = "great_mosque_kairouan",
            source = "Wikimedia Commons",
            prompt = "What is the name of this mosque?",
            options = listOf(
                "Great Mosque of Kairouan",
                "Zitouna Mosque",
                "Sidi Mahrez Mosque",
                "Bourguiba Mosque"
            ),
            correctIndex = 0,
            explanation = "The Great Mosque of Kairouan is one of the oldest and most important mosques in North Africa."
        ),

        Question(
            id = 12,
            category = Category.Islamic,
            imageName = "zitouna_mosque",
            source = "Wikimedia Commons",
            prompt = "This mosque is located in which city?",
            options = listOf(
                "Kairouan",
                "Tunis",
                "Sfax",
                "Mahdia"
            ),
            correctIndex = 1,
            explanation = "Zitouna Mosque is located in the medina of Tunis."
        ),

        Question(
            id = 13,
            category = Category.Islamic,
            imageName = "ribat_monastir",
            source = "Wikimedia Commons",
            prompt = "What is this historic Islamic fortress called?",
            options = listOf(
                "Kasbah of Tunis",
                "Fort of Kelibia",
                "Ribat of Monastir",
                "Borj El Kebir"
            ),
            correctIndex = 2,
            explanation = "The Ribat of Monastir is a defensive and religious monument on the coast."
        ),

        Question(
            id = 14,
            category = Category.Islamic,
            imageName = "ribat_sousse",
            source = "Wikimedia Commons",
            prompt = "This ribat is found in which Tunisian city?",
            options = listOf(
                "Bizerte",
                "Hammamet",
                "Tabarka",
                "Sousse"
            ),
            correctIndex = 3,
            explanation = "The Ribat of Sousse is part of the city’s important Islamic heritage."
        ),

        Question(
            id = 15,
            category = Category.Islamic,
            imageName = "medina_tunis",
            source = "Wikimedia Commons",
            prompt = "What historic urban area is shown here?",
            options = listOf(
                "Medina of Tunis",
                "Roman Dougga",
                "Punic Kerkouane",
                "Oasis of Tozeur"
            ),
            correctIndex = 0,
            explanation = "The Medina of Tunis contains mosques, souks, madrasas, and traditional houses."
        ),

        Question(
            id = 16,
            category = Category.Islamic,
            imageName = "zaouia_sidi_sahbi",
            source = "Wikimedia Commons",
            prompt = "Which monument in Kairouan is also known as the Barber's Mosque?",
            options = listOf(
                "Zitouna Mosque",
                "Zaouia of Sidi Sahbi",
                "Ribat of Sousse",
                "Kasbah Mosque"
            ),
            correctIndex = 1,
            explanation = "The Zaouia of Sidi Sahbi is associated with a companion of the Prophet."
        ),

        Question(
            id = 17,
            category = Category.Islamic,
            imageName = "mahdia_skifa_kahla",
            source = "Wikimedia Commons",
            prompt = "What is the famous fortified gate of Mahdia called?",
            options = listOf(
                "Bab Bhar",
                "Bab Saadoun",
                "Skifa Kahla",
                "Bab Jedid"
            ),
            correctIndex = 2,
            explanation = "Skifa Kahla is a monumental fortified entrance in Mahdia."
        ),

        Question(
            id = 18,
            category = Category.Islamic,
            imageName = "kasbah_mosque_tunis",
            source = "Wikimedia Commons",
            prompt = "Which Tunis monument is shown here?",
            options = listOf(
                "El Jem Mosque",
                "Sidi Bou Said Palace",
                "Dougga Temple",
                "Kasbah Mosque"
            ),
            correctIndex = 3,
            explanation = "Kasbah Mosque is an important historic mosque in Tunis."
        ),

        Question(
            id = 19,
            category = Category.Islamic,
            imageName = "sidi_mahrez_mosque",
            source = "Wikimedia Commons",
            prompt = "This Ottoman-style mosque is named after whom?",
            options = listOf(
                "Ibn Khaldun",
                "Sidi Mahrez",
                "Hannibal",
                "Saint Augustine"
            ),
            correctIndex = 1,
            explanation = "Sidi Mahrez Mosque is known for its Ottoman influence and domes."
        ),

        Question(
            id = 20,
            category = Category.Islamic,
            imageName = "kairouan_basins",
            source = "Wikimedia Commons",
            prompt = "What are these historic water structures in Kairouan called?",
            options = listOf(
                "Antonine Baths",
                "Punic Ports",
                "Aghlabid Basins",
                "Roman Cisterns of Dougga"
            ),
            correctIndex = 2,
            explanation = "The Aghlabid Basins stored water and show advanced engineering in medieval Kairouan."
        )
    )

    fun getQuestions(category: Category): List<Question> {
        return questions.filter { it.category == category }
    }
}