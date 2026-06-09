package solutions.CHK

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CheckoutSolutionTest {
    private val checkout = CheckoutSolution()

    @Test
    fun emptyBasketReturnsZero() {
        assertEquals(0, checkout.checkout(""))
    }

    @Test
    fun singleItemsAtUnitPrice() {
        assertEquals(50, checkout.checkout("A"))
        assertEquals(30, checkout.checkout("B"))
        assertEquals(20, checkout.checkout("C"))
        assertEquals(15, checkout.checkout("D"))
        assertEquals(40, checkout.checkout("E"))
        assertEquals(10, checkout.checkout("F"))
        assertEquals(20, checkout.checkout("G"))
        assertEquals(10, checkout.checkout("H"))
        assertEquals(35, checkout.checkout("I"))
    }

    @Test
    fun appliesMultiBuyOffers() {
        assertEquals(130, checkout.checkout("AAA"))
        assertEquals(45, checkout.checkout("BB"))
    }

    @Test
    fun appliesOffersWithRemainder() {
        assertEquals(180, checkout.checkout("AAAA"))
        assertEquals(75, checkout.checkout("BBB"))
    }

    @Test
    fun mixedBasket() {
        assertEquals(175, checkout.checkout("AAABB"))
        assertEquals(115, checkout.checkout("ABCD"))
    }

    @Test
    fun illegalInputReturnsMinusOne() {
        assertEquals(-1, checkout.checkout("a"))
        assertEquals(-1, checkout.checkout("AB@"))
    }

    @Test
    fun appliesFiveAForTwoHundredOffer() {
        assertEquals(200, checkout.checkout("AAAAA"))
    }

    @Test
    fun picksOptimalMixOfAOffers() {
        assertEquals(300, checkout.checkout("AAAAAAA"))
        assertEquals(330, checkout.checkout("AAAAAAAA"))
    }

    @Test
    fun appliesTwoEGetBFreeOffer() {
        assertEquals(80, checkout.checkout("EE"))
        assertEquals(80, checkout.checkout("EEB"))
    }

    @Test
    fun freeBAndPaidBInteraction() {
        assertEquals(110, checkout.checkout("EEBB"))
    }

    @Test
    fun appliesTwoFGetOneFFreeOffer() {
        assertEquals(20, checkout.checkout("FFF"))
        assertEquals(30, checkout.checkout("FFFF"))
        assertEquals(40, checkout.checkout("FFFFFF"))
    }

    @Test
    fun appliesNewProductBundles() {
        assertEquals(45, checkout.checkout("HHHHH"))
        assertEquals(120, checkout.checkout("KK"))
        assertEquals(200, checkout.checkout("PPPPP"))
        assertEquals(80, checkout.checkout("QQQ"))
        assertEquals(90, checkout.checkout("VV"))
        assertEquals(21, checkout.checkout("Z"))
    }

    @Test
    fun appliesGroupBundleOffer() {
        assertEquals(45, checkout.checkout("STX"))
        assertEquals(45, checkout.checkout("SSS"))
        assertEquals(40, checkout.checkout("ST"))
        assertEquals(65, checkout.checkout("SSZZ"))
        assertEquals(82, checkout.checkout("STXYZ"))
    }

    @Test
    fun appliesCrossItemOffersForNewProducts() {
        assertEquals(120, checkout.checkout("NNNM"))
        assertEquals(150, checkout.checkout("RRRQ"))
    }

    @Test
    fun appliesThreeUGetOneUFreeOffer() {
        assertEquals(120, checkout.checkout("UUU"))
        assertEquals(120, checkout.checkout("UUUU"))
        assertEquals(160, checkout.checkout("UUUUU"))
        assertEquals(240, checkout.checkout("UUUUUUUU"))
    }
}

