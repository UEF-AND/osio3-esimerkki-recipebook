package com.example.recipebook.data

import com.example.recipebook.R

/** Muutama valmis resepti, joilla tietokanta täytetään ensimmäisellä käynnistyksellä. */
object SampleData {
    val recipes = listOf(
        Recipe(
            name = "Lihapullat",
            timeRequired = 45,
            imageId = R.drawable.meatballs,
            mainText = "Sekoita jauheliha, kananmuna ja korppujauhot. " +
                "Mausta suolalla ja pippurilla, pyörittele pulliksi ja " +
                "paista pannulla kauniin ruskeiksi."
        ),
        Recipe(
            name = "Suklaabrownie",
            timeRequired = 60,
            imageId = R.drawable.brownie,
            mainText = "Sulata suklaa ja voi. Vatkaa munat ja sokeri, " +
                "yhdistä suklaaseen ja lisää jauhot. Kaada vuokaan ja " +
                "paista 180 asteessa noin 25 minuuttia."
        )
    )
}
