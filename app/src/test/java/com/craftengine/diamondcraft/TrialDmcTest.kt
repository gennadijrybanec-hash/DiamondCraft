package com.craftengine.diamondcraft

import com.craftengine.core.*
import org.junit.Assert.*
import org.junit.Test

class TrialDmcTest {
    @Test fun accessEndsAfter72HoursUnlessPurchased() {
        val start = TrialClock(TrialAccess.DURATION, 1000L, 1000L)
        val before = start.advance(1000L + TrialAccess.DURATION - 1L, 1000L + TrialAccess.DURATION - 1L)
        assertTrue(ProAccess.allowed(false, before.remaining))
        val end = before.advance(1000L + TrialAccess.DURATION, 1000L + TrialAccess.DURATION)
        assertEquals(0L, end.remaining)
        assertFalse(ProAccess.allowed(false, end.remaining))
        assertTrue(ProAccess.allowed(true, end.remaining))
        assertEquals(0L, end.advance(10L, 20L).remaining)
    }
    @Test fun clockRollbackDoesNotReturnTime() {
        val start = TrialClock(TrialAccess.DURATION, 5000L, 1000L)
        assertEquals(TrialAccess.DURATION - 1000L, start.advance(100L, 2000L).remaining)
    }
    @Test fun mapToCodesAndMergeDuplicatesPreservingProgress() {
        val source = CraftGrid(3, 1, listOf(CraftColor("#000000", "RGB", 0xff000000.toInt()),
            CraftColor("#000001", "RGB", 0xff000001.toInt()), CraftColor("#FFFFFF", "RGB", 0xffffffff.toInt())),
            listOf(CraftCell(0, completed = true), CraftCell(1), CraftCell(2)))
        val mapped = DiamondDmcPalette.map(source)
        assertEquals(2, mapped.palette.size)
        assertEquals("310", mapped.palette[mapped.cells[0].colorIndex].id)
        assertEquals(mapped.cells[0].colorIndex, mapped.cells[1].colorIndex)
        assertTrue(mapped.cells[0].completed)
        assertEquals(3, mapped.activeCount())
        assertEquals(1, mapped.completedCount())
    }
    @Test fun bagsAndProjectRoundtrip() {
        val p = CraftProject("test", "Test", CraftMode.DIAMOND_PAINTING,
            CraftGrid(10, 10, listOf(CraftColor("310", "Black", 0xff000000.toInt())),
                List(100) { CraftCell(0) }), 100L)
        val estimate = DiamondMaterialEngine.estimate(p.grid, DiamondMaterialOptions(reservePercent = 10, drillsPerBag = 100))
        assertEquals(100, estimate.totalExactDrills)
        assertEquals(2, estimate.totalBags)
        assertEquals(100, estimate.drillsPerBag)
        val encoded = ProjectCodec.encode(p)
        assertEquals(p, ProjectCodec.decode(encoded))
        assertEquals("Test", ProjectCodec.summary(encoded.lineSequence().take(6).toList()).name)
    }
}
