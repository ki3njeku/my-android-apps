package com.example.countriesquiz
import android.content.Context
import android.graphics.drawable.Drawable

class Constants{
    companion object{
        const val KEY1 = "NAIROBI"
        const val KEY2 = "KUALA LUMPUR"
        const val KEY3 = "GUADALAJARA"
        const val KEY4 = "SINALOA"
        const val KEY5 = "BRISBANE"
        const val KEY6 = "MISKA MOOSKA MOUSE KA TOOLS"
        const val KEY7 = "SWIPER NO SWIPING!"
        const val KEY8 = "YOU HAVE FAILED THIS CITY"
    }
}
class Countries{
    companion object{
        fun loadDrawableIds(context: Context): IntArray {
            val typedArray = context.resources.obtainTypedArray(R.array.country_array)
            val drawableIds = IntArray(typedArray.length()) { i ->
                typedArray.getResourceId(i, 0)
            }
            typedArray.recycle()
            return drawableIds
        }
    }
}

class CountryNameObj{
    companion object{
        val countryNames = listOf(
            "Andorra", "United Arab Emirates", "Afghanistan", "Antigua and Barbuda", "Anguilla",
            "Albania", "Armenia", "Angola", "Antarctica", "Argentina", "American Samoa", "Austria",
            "Australia", "Aruba", "Åland Islands", "Azerbaijan", "Bosnia and Herzegovina", "Barbados",
            "Bangladesh", "Belgium", "Burkina Faso", "Bulgaria", "Bahrain", "Burundi", "Benin",
            "Saint Barthélemy", "Bermuda", "Brunei", "Bolivia", "Bonaire, Sint Eustatius and Saba",
            "Brazil", "Bahamas", "Bhutan", "Bouvet Island", "Botswana", "Belarus", "Belize",
            "Canada", "Cocos (Keeling) Islands", "Congo (Democratic Republic of the)",
            "Central African Republic", "Congo (Republic of the)", "Switzerland", "Côte d'Ivoire",
            "Cook Islands", "Chile", "Cameroon", "China", "Colombia", "Costa Rica", "Cuba",
            "Cabo Verde", "Curaçao", "Christmas Island", "Cyprus", "Czechia", "Germany",
            "Djibouti", "Denmark", "Dominica", "Dominican Republic", "Algeria", "Ecuador",
            "Estonia", "Egypt", "Western Sahara", "Eritrea", "Spain", "Ethiopia", "Finland",
            "Fiji", "Falkland Islands", "Micronesia", "Faroe Islands", "France", "Gabon",
            "Wales", "United Kingdom", "Northern Ireland", "Scotland", "Grenada", "Georgia",
            "French Guiana", "Guernsey", "Ghana", "Gibraltar", "Greenland", "Gambia", "Guinea",
            "Guadeloupe", "Equatorial Guinea", "Greece", "South Georgia and the South Sandwich Islands",
            "Guatemala", "Guam", "Guinea-Bissau", "Guyana", "Hong Kong", "Heard Island and McDonald Islands",
            "Honduras", "Croatia", "Haiti", "Hungary", "Indonesia", "Ireland", "Israel",
            "Isle of Man", "India", "British Indian Ocean Territory", "Iraq", "Iran", "Iceland",
            "Italy", "Jersey", "Jamaica", "Jordan", "Japan", "Kenya", "Kyrgyzstan", "Cambodia",
            "Kiribati", "Comoros", "Saint Kitts and Nevis", "Korea (North)", "Korea (South)",
            "Kuwait", "Cayman Islands", "Kazakhstan", "Laos", "Lebanon", "Saint Lucia",
            "Liechtenstein", "Sri Lanka", "Liberia", "Lesotho", "Lithuania", "Luxembourg",
            "Latvia", "Libya", "Morocco", "Monaco", "Moldova", "Montenegro", "Saint Martin (French part)",
            "Madagascar", "Marshall Islands", "North Macedonia", "Mali", "Myanmar", "Mongolia",
            "Macao", "Northern Mariana Islands", "Martinique", "Mauritania", "Montserrat",
            "Malta", "Mauritius", "Maldives", "Malawi", "Mexico", "Malaysia", "Mozambique",
            "Namibia", "New Caledonia", "Niger", "Norfolk Island", "Nigeria", "Nicaragua",
            "Netherlands", "Norway", "Nepal", "Nauru", "Niue", "New Zealand", "Oman", "Panama",
            "Peru", "French Polynesia", "Papua New Guinea", "Philippines", "Pakistan", "Poland",
            "Saint Pierre and Miquelon", "Pitcairn", "Puerto Rico", "Palestine", "Portugal",
            "Palau", "Paraguay", "Qatar", "Réunion", "Romania", "Serbia", "Russia", "Rwanda",
            "Saudi Arabia", "Solomon Islands", "Seychelles", "Sudan", "Sweden", "Singapore",
            "Saint Helena, Ascension and Tristan da Cunha", "Slovenia", "Svalbard and Jan Mayen",
            "Slovakia", "Sierra Leone", "San Marino", "Senegal", "Somalia", "Suriname",
            "South Sudan", "Sao Tome and Principe", "El Salvador", "Sint Maarten (Dutch part)",
            "Syria", "Eswatini", "Turks and Caicos Islands", "Chad", "French Southern Territories",
            "Togo", "Thailand", "Tajikistan", "Tokelau", "Timor-Leste", "Turkmenistan",
            "Tunisia", "Tonga", "Türkiye", "Trinidad and Tobago", "Tuvalu", "Taiwan",
            "Tanzania", "Ukraine", "Uganda", "United States Minor Outlying Islands",
            "United States of America", "Uruguay", "Uzbekistan", "Holy See (Vatican City)",
            "Saint Vincent and the Grenadines", "Venezuela", "Virgin Islands (British)",
            "Virgin Islands (U.S.)", "Vietnam", "Vanuatu", "Wallis and Futuna", "Samoa",
            "Kosovo", "Yemen", "Mayotte", "South Africa", "Zambia", "Zimbabwe"
        )
    }
}

data class Country(val name: String, val flagId: Int)
