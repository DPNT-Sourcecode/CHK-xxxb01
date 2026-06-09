package solutions.CHK

class CheckoutSolution {
    fun checkout(skus: String): Int {
        if (skus.isEmpty()) return 0

        val counts = mutableMapOf<Char, Int>()
        for (sku in skus) {
            if (sku !in CATALOG) return -1
            counts.merge(sku, 1, Int::plus)
        }

        val freeCounts = applyCrossItemOffers(counts)

        var total = 0
        for ((sku, count) in counts) {
            val item = CATALOG[sku]!!
            val free = freeCounts.getOrDefault(sku, 0)
            val paid = count - free
            val bundleOffers = item.offers.filterIsInstance<BundleOffer>()
            total += if (bundleOffers.isNotEmpty()) {
                bundlePrice(paid, item.unitPrice, bundleOffers)
            } else {
                paid * item.unitPrice
            }
        }
        return total
    }

    private fun applyCrossItemOffers(counts: MutableMap<Char, Int>): Map<Char, Int> {
        val freeCounts = mutableMapOf<Char, Int>()
        for ((sku, item) in CATALOG) {
            val count = counts.getOrDefault(sku, 0)
            for (offer in item.offers.filterIsInstance<BuyNGetOtherFree>()) {
                val groups = count / offer.requiredQty
                if (groups == 0) continue
                val available = counts.getOrDefault(offer.freeSku, 0) - freeCounts.getOrDefault(offer.freeSku, 0)
                val free = minOf(groups * offer.freeQty, available)
                if (free > 0) {
                    freeCounts.merge(offer.freeSku, free, Int::plus)
                }
            }
        }
        return freeCounts
    }

    private fun bundlePrice(count: Int, unitPrice: Int, offers: List<BundleOffer>): Int {
        if (count == 0) return 0
        var best = count * unitPrice
        for (offer in offers) {
            if (count >= offer.quantity) {
                best = minOf(best, offer.price + bundlePrice(count - offer.quantity, unitPrice, offers))
            }
        }
        return best
    }

    private data class Sku(val unitPrice: Int, val offers: List<Offer> = emptyList())

    private sealed interface Offer
    private data class BundleOffer(val quantity: Int, val price: Int) : Offer
    private data class BuyNGetOtherFree(
        val requiredQty: Int,
        val freeSku: Char,
        val freeQty: Int,
    ) : Offer

    companion object {
        private val CATALOG = mapOf(
            'A' to Sku(50, listOf(BundleOffer(3, 130), BundleOffer(5, 200))),
            'B' to Sku(30, listOf(BundleOffer(2, 45))),
            'C' to Sku(20),
            'D' to Sku(15),
            'E' to Sku(40, listOf(BuyNGetOtherFree(2, 'B', 1))),
            'F' to Sku(10, listOf(BundleOffer(3, 20))),
            'G' to Sku(20),
            'H' to Sku(10, listOf(BundleOffer(5, 45), BundleOffer(10, 80))),
            'I' to Sku(35),
            'J' to Sku(60),
            'K' to Sku(80, listOf(BundleOffer(2, 150))),
            'L' to Sku(90),
            'M' to Sku(15),
            'N' to Sku(40, listOf(BuyNGetOtherFree(3, 'M', 1))),
            'O' to Sku(10),
            'P' to Sku(50, listOf(BundleOffer(5, 200))),
            'Q' to Sku(30, listOf(BundleOffer(3, 80))),
            'R' to Sku(50, listOf(BuyNGetOtherFree(3, 'Q', 1))),
            'S' to Sku(30),
            'T' to Sku(20),
            'U' to Sku(40, listOf(BundleOffer(3, 80))),
            'V' to Sku(50, listOf(BundleOffer(2, 90), BundleOffer(3, 130))),
            'W' to Sku(20),
            'X' to Sku(90),
            'Y' to Sku(10),
            'Z' to Sku(50),
        )
    }
}


