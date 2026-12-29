package com.craftengine.core

/** Approximate display RGB values reused from the user's StitchCraft palette.
 * Physical drills may differ by manufacturer and batch. Codes are not a color guarantee.
 */
object DiamondDmcPalette {
    val colors = listOf(
        CraftColor("B5200", "Snow White", 0xFFFFFFFF.toInt()),
        CraftColor("310", "Black", 0xFF000000.toInt()),
        CraftColor("321", "Red", 0xFFC72B3B.toInt()),
        CraftColor("666", "Bright Red", 0xFFE31D42.toInt()),
        CraftColor("498", "Dark Red", 0xFFA7132B.toInt()),
        CraftColor("742", "Tangerine Light", 0xFFFFBF57.toInt()),
        CraftColor("740", "Tangerine", 0xFFFF8313.toInt()),
        CraftColor("444", "Lemon Dark", 0xFFFFD600.toInt()),
        CraftColor("307", "Lemon", 0xFFFDED54.toInt()),
        CraftColor("700", "Christmas Green", 0xFF07731B.toInt()),
        CraftColor("702", "Kelly Green", 0xFF47A72F.toInt()),
        CraftColor("704", "Chartreuse Bright", 0xFF9ECF34.toInt()),
        CraftColor("3846", "Turquoise Bright", 0xFF06E3E6.toInt()),
        CraftColor("995", "Electric Blue Dark", 0xFF2696B6.toInt()),
        CraftColor("996", "Electric Blue Medium", 0xFF30C2EC.toInt()),
        CraftColor("820", "Royal Blue Very Dark", 0xFF0E365C.toInt()),
        CraftColor("797", "Royal Blue", 0xFF13477D.toInt()),
        CraftColor("798", "Delft Blue Dark", 0xFF466A8E.toInt()),
        CraftColor("799", "Delft Blue Medium", 0xFF748EB6.toInt()),
        CraftColor("208", "Lavender Very Dark", 0xFF835B8B.toInt()),
        CraftColor("209", "Lavender Dark", 0xFFA37BA7.toInt()),
        CraftColor("210", "Lavender Medium", 0xFFC39FC3.toInt()),
        CraftColor("211", "Lavender Light", 0xFFE3CBE3.toInt()),
        CraftColor("550", "Violet Very Dark", 0xFF5C184E.toInt()),
        CraftColor("552", "Violet Medium", 0xFF803A6B.toInt()),
        CraftColor("554", "Violet Light", 0xFFDBB3CB.toInt()),
        CraftColor("600", "Cranberry Very Dark", 0xFFCD2F63.toInt()),
        CraftColor("602", "Cranberry Medium", 0xFFE24874.toInt()),
        CraftColor("604", "Cranberry Light", 0xFFEA6B92.toInt()),
        CraftColor("818", "Baby Pink", 0xFFFFDFD9.toInt()),
        CraftColor("938", "Coffee Brown Ultra Dark", 0xFF361F0E.toInt()),
        CraftColor("801", "Coffee Brown Dark", 0xFF653919.toInt()),
        CraftColor("434", "Brown Light", 0xFF985E33.toInt()),
        CraftColor("436", "Tan", 0xFFCB9051.toInt()),
        CraftColor("437", "Tan Light", 0xFFE4BB8E.toInt()),
        CraftColor("3865", "Winter White", 0xFFF9F7F1.toInt()),
        CraftColor("762", "Pearl Gray Very Light", 0xFFECECEC.toInt()),
        CraftColor("415", "Pearl Gray", 0xFFD3D3D6.toInt()),
        CraftColor("318", "Steel Gray Light", 0xFFABABAB.toInt()),
        CraftColor("414", "Steel Gray Dark", 0xFF8C8C8C.toInt()),
        CraftColor("3799", "Pewter Gray Very Dark", 0xFF424242.toInt()),
        CraftColor("934", "Avocado Green Black", 0xFF313919.toInt()),
        CraftColor("936", "Avocado Green Very Dark", 0xFF4C5826.toInt()),
        CraftColor("937", "Avocado Green Medium", 0xFF627133.toInt()),
        CraftColor("3345", "Hunter Green Dark", 0xFF1B5915.toInt()),
        CraftColor("3347", "Yellow Green Medium", 0xFF71935C.toInt()),
        CraftColor("3348", "Yellow Green Light", 0xFFCCD9B1.toInt()),
        CraftColor("3852", "Straw Very Dark", 0xFFCD9D37.toInt()),
        CraftColor("3854", "Autumn Gold Medium", 0xFFF2AF68.toInt()),
        CraftColor("3776", "Mahogany Light", 0xFFCF7939.toInt()),
        CraftColor("3777", "Terra Cotta Very Dark", 0xFF863022.toInt()),
        CraftColor("758", "Terra Cotta Very Light", 0xFFEEAA9B.toInt()),
        CraftColor("945", "Tawny", 0xFFFBD5BB.toInt()),
        CraftColor("948", "Peach Very Light", 0xFFFEE7DA.toInt()),
        CraftColor("3841", "Baby Blue Pale", 0xFFCDDFED.toInt()),
        CraftColor("3755", "Baby Blue", 0xFF93B4CE.toInt()),
        CraftColor("3756", "Baby Blue Ultra Very Light", 0xFFEEFCFC.toInt()),
        CraftColor("932", "Antique Blue Light", 0xFFA2B5C6.toInt()),
        CraftColor("931", "Antique Blue Medium", 0xFF6A859E.toInt()),
        CraftColor("930", "Antique Blue Dark", 0xFF455C71.toInt()),
        CraftColor("3768", "Gray Green Dark", 0xFF657F7F.toInt()),
        CraftColor("927", "Gray Green Light", 0xFFBDCBCB.toInt()),
        CraftColor("928", "Gray Green Very Light", 0xFFDDE3E3.toInt())
    )

    /** Map the adaptive palette to real thread/drill codes and merge duplicate matches. */
    fun map(grid: CraftGrid): CraftGrid {
        val matcher = PaletteEngine.matcher(colors)
        val chosen = grid.palette.map { matcher.nearest(it.argb) }
        val used = chosen.distinct()
        val indices = used.withIndex().associate { it.value to it.index }
        return grid.copy(palette = used.map { colors[it] }, cells = grid.cells.map {
            it.copy(colorIndex = indices.getValue(chosen[it.colorIndex]))
        })
    }
}
