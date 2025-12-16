package com.example.resepmasakan

object RecipeData {

    fun getAll(): List<Item> {
        return listOf(

            Item(
                title = "Nasi Goreng",
                ingredients =
                    "• 1 piring nasi putih\n" +
                            "• 1 butir telur\n" +
                            "• 2 siung bawang putih\n" +
                            "• 2 siung bawang merah\n" +
                            "• 1 sdm kecap manis\n" +
                            "• Garam secukupnya\n" +
                            "• Minyak goreng",
                steps =
                    "1. Haluskan bawang putih dan bawang merah.\n" +
                            "2. Panaskan minyak, tumis bumbu hingga harum.\n" +
                            "3. Masukkan telur, orak-arik hingga matang.\n" +
                            "4. Masukkan nasi dan kecap manis.\n" +
                            "5. Aduk rata, masak hingga nasi goreng matang.",
                imageRes = R.drawable.img_nasigoreng
            ),

            Item(
                title = "Soto",
                ingredients =
                    "• 100 gr daging ayam\n" +
                            "• 2 siung bawang putih\n" +
                            "• 2 siung bawang merah\n" +
                            "• 1 batang serai\n" +
                            "• 1 lembar daun salam\n" +
                            "• Garam dan merica secukupnya\n" +
                            "• Air secukupnya",
                steps =
                    "1. Rebus ayam hingga matang, lalu suwir.\n" +
                            "2. Haluskan bawang putih dan bawang merah.\n" +
                            "3. Tumis bumbu, serai, dan daun salam hingga harum.\n" +
                            "4. Masukkan tumisan ke air rebusan ayam.\n" +
                            "5. Masukkan ayam suwir, bumbui, masak hingga matang.",
                imageRes = R.drawable.img_soto
            ),

            Item(
                title = "Telur Balado",
                ingredients =
                    "• 4 butir telur ayam\n" +
                            "• 5 buah cabai merah\n" +
                            "• 2 siung bawang putih\n" +
                            "• 3 siung bawang merah\n" +
                            "• Garam dan gula secukupnya\n" +
                            "• Minyak goreng",
                steps =
                    "1. Rebus telur hingga matang, kupas kulitnya.\n" +
                            "2. Haluskan cabai, bawang putih, dan bawang merah.\n" +
                            "3. Tumis bumbu halus hingga harum.\n" +
                            "4. Masukkan telur, aduk hingga bumbu merata.\n" +
                            "5. Masak hingga bumbu meresap, lalu angkat.",
                imageRes = R.drawable.img_telurbalado
            ),

            Item(
                title = "Seblak",
                ingredients =
                    "• 100 gr kerupuk mentah\n" +
                            "• 1 butir telur\n" +
                            "• 2 siung bawang putih\n" +
                            "• 5 buah cabai rawit\n" +
                            "• 1 batang daun bawang\n" +
                            "• Garam dan penyedap secukupnya\n" +
                            "• Air secukupnya",
                steps =
                    "1. Rendam kerupuk hingga lunak.\n" +
                            "2. Haluskan bawang putih dan cabai rawit.\n" +
                            "3. Tumis bumbu hingga harum.\n" +
                            "4. Masukkan telur, orak-arik.\n" +
                            "5. Masukkan kerupuk dan air, masak hingga matang.\n" +
                            "6. Tambahkan daun bawang, aduk dan sajikan.",
                imageRes = R.drawable.img_seblak
            )
        )
    }
}