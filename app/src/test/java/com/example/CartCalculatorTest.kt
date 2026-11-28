package com.example

import com.example.domain.model.CandleId
import com.example.domain.model.CartCalculator
import com.example.domain.model.LuminarCatalog
import com.example.ui.state.CheckoutFormState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CartCalculatorTest {

    @Test
    fun emptyCart_returnsZeroTotals() {
        val summary = CartCalculator.calculate(emptyMap(), null)
        assertTrue(summary.isEmpty)
        assertEquals(0, summary.totalUnits)
        assertEquals(0, summary.productsTotalCop)
        assertEquals(0, summary.collectionDiscountCop)
        assertNull(summary.shippingFeeCop)
    }

    @Test
    fun fiveOfSameAroma_doesNotApplyCollectionDiscount() {
        val summary = CartCalculator.calculate(
            quantities = mapOf(CandleId.MAR to 5),
            shippingFeeCop = null
        )
        assertEquals(5, summary.totalUnits)
        assertEquals(75_000, summary.grossSubtotalCop)
        assertEquals(0, summary.completeCollectionsCount)
        assertEquals(0, summary.collectionDiscountCop)
        assertEquals(75_000, summary.productsTotalCop)
        assertFalse(summary.hasCompleteCollection)
    }

    @Test
    fun fourDistinctPlusOneDuplicate_doesNotApplyCollectionDiscount() {
        val summary = CartCalculator.calculate(
            quantities = mapOf(
                CandleId.CITRICOS to 2,
                CandleId.LAVANDA_Y_VAINILLA to 1,
                CandleId.MAR to 1,
                CandleId.FLOR_DE_LOTO to 1
            ),
            shippingFeeCop = 12_000
        )
        assertEquals(5, summary.totalUnits)
        assertEquals(75_000, summary.grossSubtotalCop)
        assertEquals(0, summary.completeCollectionsCount)
        assertEquals(0, summary.collectionDiscountCop)
        assertEquals(75_000, summary.productsTotalCop)
        assertEquals(12_000, summary.shippingFeeCop)
        assertEquals(87_000, summary.grandTotalCop)
    }

    @Test
    fun completeCollection_appliesExactFiveThousandDiscount() {
        val allFive = CandleId.entries.associateWith { 1 }
        val summary = CartCalculator.calculate(allFive, shippingFeeCop = null)

        assertEquals(5, summary.totalUnits)
        assertEquals(LuminarCatalog.COLLECTION_REGULAR_PRICE_COP, summary.grossSubtotalCop)
        assertEquals(1, summary.completeCollectionsCount)
        assertEquals(LuminarCatalog.COLLECTION_DISCOUNT_COP, summary.collectionDiscountCop)
        assertEquals(LuminarCatalog.COLLECTION_PROMO_PRICE_COP, summary.productsTotalCop)
        assertTrue(summary.hasCompleteCollection)
    }

    @Test
    fun twoCompleteCollectionsPlusOneExtra_calculatesExactDiscount() {
        val quantities = mapOf(
            CandleId.CITRICOS to 2,
            CandleId.LAVANDA_Y_VAINILLA to 2,
            CandleId.MAR to 2,
            CandleId.FLOR_DE_LOTO to 2,
            CandleId.BOSQUE to 3
        )
        val summary = CartCalculator.calculate(quantities, shippingFeeCop = 10_000)

        assertEquals(11, summary.totalUnits)
        assertEquals(165_000, summary.grossSubtotalCop)
        assertEquals(2, summary.completeCollectionsCount)
        assertEquals(10_000, summary.collectionDiscountCop)
        assertEquals(155_000, summary.productsTotalCop)
        assertEquals(165_000, summary.grandTotalCop)
    }

    @Test
    fun dedicationNormalization_handlesDisabledAndCustomFreeText() {
        val disabled = CheckoutFormState(
            isGiftDedicationEnabled = false,
            dedicationTo = "Sofía",
            dedicationMessage = "Feliz cumpleaños"
        )
        assertNull(disabled.normalizedDedicationOrNull())

        val blankEnabled = CheckoutFormState(
            isGiftDedicationEnabled = true,
            dedicationTo = "   ",
            dedicationMessage = "   ",
            dedicationFrom = ""
        )
        assertNull(blankEnabled.normalizedDedicationOrNull())

        val custom = CheckoutFormState(
            isGiftDedicationEnabled = true,
            dedicationTo = "  Sofía  ",
            dedicationMessage = "  Gracias por tu amistad  ",
            dedicationFrom = "  Mateo "
        )
        val result = custom.normalizedDedicationOrNull()
        assertNotNull(result)
        assertEquals("Sofía", result?.to)
        assertEquals("Gracias por tu amistad", result?.message)
        assertEquals("Mateo", result?.from)
    }

    @Test
    fun officialStoryAndDefaultDedication_matchBrandRequirements() {
        assertEquals(6, LuminarCatalog.officialStoryParagraphs.size)
        assertTrue(LuminarCatalog.officialStoryParagraphs.first().startsWith("LUMINAR nació en Pasto, Nariño"))
        assertEquals("LUMINAR: todo cambia, algo permanece.", LuminarCatalog.officialStoryParagraphs.last())
        assertTrue(LuminarCatalog.DEFAULT_DEDICATION_MESSAGE.contains("Que esta vela ilumine tus días"))
    }
}
