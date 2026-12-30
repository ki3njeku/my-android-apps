package com.example.countriesquiz
import android.content.Context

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
        val countryCapitals = listOf(
            "Andorra la Vella", "Abu Dhabi", "Kabul", "Saint John's", "The Valley",
            "Tirana", "Yerevan", "Luanda", "", "Buenos Aires", "Pago Pago", "Vienna",
            "Canberra", "Oranjestad", "Mariehamn", "Baku", "Sarajevo", "Bridgetown",
            "Dhaka", "Brussels", "Ouagadougou", "Sofia", "Manama", "Gitega", "Porto-Novo",
            "Gustavia", "Hamilton", "Bandar Seri Begawan", "Sucre", "Kralendijk",
            "Brasília", "Nassau", "Thimphu", "", "Gaborone", "Minsk", "Belmopan",
            "Ottawa", "West Island", "Kinshasa", "Bangui", "Brazzaville", "Bern", "Yamoussoukro",
            "Avarua", "Santiago", "Yaoundé", "Beijing", "Bogotá", "San José", "Havana",
            "Praia", "Willemstad", "Flying Fish Cove", "Nicosia", "Prague", "Berlin",
            "Djibouti", "Copenhagen", "Roseau", "Santo Domingo", "Algiers", "Quito",
            "Tallinn", "Cairo", "El Aaiún", "Asmara", "Madrid", "Addis Ababa", "Helsinki",
            "Suva", "Stanley", "Palikir", "Tórshavn", "Paris", "Libreville",
            "Cardiff", "London", "Belfast", "Edinburgh", "Saint George's", "Tbilisi",
            "Cayenne", "Saint Peter Port", "Accra", "Gibraltar", "Nuuk", "Banjul", "Conakry",
            "Basse-Terre", "Malabo", "Athens", "King Edward Point",
            "Guatemala City", "Hagåtña", "Bissau", "Georgetown", "Hong Kong", "",
            "Tegucigalpa", "Zagreb", "Port-au-Prince", "Budapest", "Jakarta", "Dublin", "Jerusalem",
            "Douglas", "New Delhi", "Diego Garcia", "Baghdad", "Tehran", "Reykjavík",
            "Rome", "Saint Helier", "Kingston", "Amman", "Tokyo", "Nairobi", "Bishkek", "Phnom Penh",
            "Tarawa", "Moroni", "Basseterre", "Pyongyang", "Seoul",
            "Kuwait City", "George Town", "Astana", "Vientiane", "Beirut", "Castries",
            "Vaduz", "Sri Jayawardenepura Kotte", "Monrovia", "Maseru", "Vilnius", "Luxembourg",
            "Riga", "Tripoli", "Rabat", "Monaco", "Chișinău", "Podgorica", "Marigot",
            "Antananarivo", "Majuro", "Skopje", "Bamako", "Naypyidaw", "Ulaanbaatar",
            "Macao", "Saipan", "Fort-de-France", "Nouakchott", "Brades",
            "Valletta", "Port Louis", "Malé", "Lilongwe", "Mexico City", "Kuala Lumpur", "Maputo",
            "Windhoek", "Nouméa", "Niamey", "Kingston", "Abuja", "Managua",
            "Amsterdam", "Oslo", "Kathmandu", "Yaren", "Alofi", "Wellington", "Muscat", "Panama City",
            "Lima", "Papeete", "Port Moresby", "Manila", "Islamabad", "Warsaw",
            "Saint-Pierre", "Adamstown", "San Juan", "Ramallah", "Lisbon",
            "Ngerulmud", "Asunción", "Doha", "Saint-Denis", "Bucharest", "Belgrade", "Moscow", "Kigali",
            "Riyadh", "Honiara", "Victoria", "Khartoum", "Stockholm", "Singapore",
            "Jamestown", "Ljubljana", "Longyearbyen",
            "Bratislava", "Freetown", "San Marino", "Dakar", "Mogadishu", "Paramaribo",
            "Juba", "São Tomé", "San Salvador", "Philipsburg",
            "Damascus", "Mbabane", "Cockburn Town", "N'Djamena", "Port-aux-Français",
            "Lomé", "Bangkok", "Dushanbe", "", "Dili", "Ashgabat",
            "Tunis", "Nukuʻalofa", "Ankara", "Port of Spain", "Funafuti", "Taipei",
            "Dodoma", "Kyiv", "Kampala", "",
            "Washington, D.C.", "Montevideo", "Tashkent", "Vatican City",
            "Kingstown", "Caracas", "Road Town",
            "Charlotte Amalie", "Hanoi", "Port Vila", "Mata-Utu", "Apia",
            "Pristina", "Sana'a", "Mamoudzou", "Pretoria", "Lusaka", "Harare"
        )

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
        val capitals = listOf(
            "Millie rock"
        )
    }
}

data class Country(val name: String, val flagId: Int, val capital: String)

class CountryFlagMap {
    companion object {
        val flagLocations = listOf(
            "@drawable/ad", "@drawable/ae", "@drawable/af", "@drawable/ag", "@drawable/ai",
            "@drawable/al", "@drawable/am", "@drawable/ao", "@drawable/aq", "@drawable/ar",
            "@drawable/as", "@drawable/at", "@drawable/au", "@drawable/aw", "@drawable/ax",
            "@drawable/az", "@drawable/ba", "@drawable/bb", "@drawable/bd", "@drawable/be",
            "@drawable/bf", "@drawable/bg", "@drawable/bh", "@drawable/bi", "@drawable/bj",
            "@drawable/bl", "@drawable/bm", "@drawable/bn", "@drawable/bo", "@drawable/bq",
            "@drawable/br", "@drawable/bs", "@drawable/bt", "@drawable/bv", "@drawable/bw",
            "@drawable/by", "@drawable/bz", "@drawable/ca", "@drawable/cc", "@drawable/cd",
            "@drawable/cf", "@drawable/cg", "@drawable/ch", "@drawable/ci", "@drawable/ck",
            "@drawable/cl", "@drawable/cm", "@drawable/cn", "@drawable/co", "@drawable/cr",
            "@drawable/cu", "@drawable/cv", "@drawable/cw", "@drawable/cx", "@drawable/cy",
            "@drawable/cz", "@drawable/de", "@drawable/dj", "@drawable/dk", "@drawable/dm",
            "@drawable/resource_do", "@drawable/dz", "@drawable/ec", "@drawable/ee", "@drawable/eg",
            "@drawable/eh", "@drawable/er", "@drawable/es", "@drawable/et", "@drawable/fi",
            "@drawable/fj", "@drawable/fk", "@drawable/fm", "@drawable/fo", "@drawable/fr",
            "@drawable/ga", "@drawable/uil", "@drawable/gb", "@drawable/nir", "@drawable/sct",
            "@drawable/gd", "@drawable/ge", "@drawable/gf", "@drawable/gg", "@drawable/gh",
            "@drawable/gi", "@drawable/gl", "@drawable/gm", "@drawable/gn", "@drawable/gp",
            "@drawable/gq", "@drawable/gr", "@drawable/gs", "@drawable/gt", "@drawable/gu",
            "@drawable/gw", "@drawable/gy", "@drawable/hk", "@drawable/hm", "@drawable/hn",
            "@drawable/hr", "@drawable/ht", "@drawable/hu", "@drawable/id", "@drawable/ie",
            "@drawable/il", "@drawable/im", "@drawable/in", "@drawable/io", "@drawable/iq",
            "@drawable/ir", "@drawable/is", "@drawable/it", "@drawable/je", "@drawable/jm",
            "@drawable/jo", "@drawable/jp", "@drawable/ke", "@drawable/kg", "@drawable/kh",
            "@drawable/ki", "@drawable/km", "@drawable/kn", "@drawable/kp", "@drawable/kr",
            "@drawable/kw", "@drawable/ky", "@drawable/kz", "@drawable/la", "@drawable/lb",
            "@drawable/lc", "@drawable/li", "@drawable/lk", "@drawable/lr", "@drawable/ls",
            "@drawable/lt", "@drawable/lu", "@drawable/lv", "@drawable/ly", "@drawable/ma",
            "@drawable/mc", "@drawable/md", "@drawable/me", "@drawable/mf", "@drawable/mg",
            "@drawable/mh", "@drawable/mk", "@drawable/ml", "@drawable/mm", "@drawable/mn",
            "@drawable/mo", "@drawable/mp", "@drawable/mq", "@drawable/mr", "@drawable/ms",
            "@drawable/mt", "@drawable/mu", "@drawable/mv", "@drawable/mw", "@drawable/mx",
            "@drawable/my", "@drawable/mz", "@drawable/na", "@drawable/nc", "@drawable/ne",
            "@drawable/nf", "@drawable/ng", "@drawable/ni", "@drawable/nl", "@drawable/no",
            "@drawable/np", "@drawable/nr", "@drawable/nu", "@drawable/nz", "@drawable/om",
            "@drawable/pa", "@drawable/pe", "@drawable/pf", "@drawable/pg", "@drawable/ph",
            "@drawable/pk", "@drawable/pl", "@drawable/pm", "@drawable/pn", "@drawable/pr",
            "@drawable/ps", "@drawable/pt", "@drawable/pw", "@drawable/py", "@drawable/qa",
            "@drawable/re", "@drawable/ro", "@drawable/rs", "@drawable/ru", "@drawable/rw",
            "@drawable/sa", "@drawable/sb", "@drawable/sc", "@drawable/sd", "@drawable/se",
            "@drawable/sg", "@drawable/sh", "@drawable/si", "@drawable/sj", "@drawable/sk",
            "@drawable/sl", "@drawable/sm", "@drawable/sn", "@drawable/so", "@drawable/sr",
            "@drawable/ss", "@drawable/st", "@drawable/sv", "@drawable/sx", "@drawable/sy",
            "@drawable/sz", "@drawable/tc", "@drawable/td", "@drawable/tf", "@drawable/tg",
            "@drawable/th", "@drawable/tj", "@drawable/tk", "@drawable/tl", "@drawable/tm",
            "@drawable/tn", "@drawable/to", "@drawable/tr", "@drawable/tt", "@drawable/tv",
            "@drawable/tw", "@drawable/tz", "@drawable/ua", "@drawable/ug", "@drawable/um",
            "@drawable/us", "@drawable/uy", "@drawable/uz", "@drawable/va", "@drawable/vc",
            "@drawable/ve", "@drawable/vg", "@drawable/vi", "@drawable/vn", "@drawable/vu",
            "@drawable/wf", "@drawable/ws", "@drawable/xk", "@drawable/ye", "@drawable/yt",
            "@drawable/za", "@drawable/zm", "@drawable/zw"
        )

        val initialCountryMap: Map<String, Array<String>> = flagLocations.indices.associate { index ->
            flagLocations[index] to arrayOf(
                CountryNameObj.countryNames[index],
                CountryNameObj.countryCapitals[index]
            )
        }

        val countryMap: Map<String, Array<String>> = initialCountryMap.filter { (_, info) ->
            info[1].isNotBlank()
        }

        val countryArray: Array<Array<String>> = countryMap.entries.map { (flag, info) ->
            arrayOf(flag, info[0], info[1])
        }.toTypedArray()
    }
}

