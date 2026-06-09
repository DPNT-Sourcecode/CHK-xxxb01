package solutions.CHK

class CheckoutSolution {
    fun checkout(skus: String): Int {
        if (skus.isEmpty()) return 0

        val counts = mutableMapOf<Char, Int>()
        for (sku in skus) {
            if (sku !in CATALOG) return -1
            counts.merge(sku, 1, Int::plus)
        }

        return counts.entries.sumOf { (sku, count) ->
            priceFor(count, CATALOG[sku]!!)
        }
    }

    private fun priceFor(count: Int, sku: Sku): Int {
        if (sku.offers.isEmpty()) return count * sku.unitPrice

        val offer = sku.offers.maxBy { it.quantity }
        val offerGroups = count / offer.quantity
        val remainder = count % offer.quantity
        return offerGroups * offer.price + remainder * sku.unitPrice
    }

    private data class Sku(val unitPrice: Int, val offers: List<Offer> = emptyList())
    private data class Offer(val quantity: Int, val price: Int)

    companion object {
        private val CATALOG = mapOf(
            'A' to Sku(50, listOf(Offer(3, 130))),
            'B' to Sku(30, listOf(Offer(2, 45))),
            'C' to Sku(20),
            'D' to Sku(15),
        )
    }
}
