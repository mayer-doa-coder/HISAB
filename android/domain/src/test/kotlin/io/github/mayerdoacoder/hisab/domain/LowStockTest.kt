package io.github.mayerdoacoder.hisab.domain

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class LowStockTest(
    private val row: String,
) {
    @Test
    fun matchesSharedAssessment() {
        val fields = row.split(',')
        require(fields.size == 5)

        fun quantity(index: Int) = fields[index].takeIf { it.isNotEmpty() }?.toLong()

        val actual = assessLowStock(quantity(1), quantity(2), quantity(3))
        assertEquals(fields[0], LowStockAssessment.valueOf(fields[4]), actual)
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun cases(): List<String> {
            val fixture = checkNotNull(LowStockTest::class.java.getResource("/low-stock.csv"))
            val lines = fixture.readText().lines().filter { it.isNotBlank() }
            require(lines.size > 1 && lines.first() == "case,onHand,minimum,demandBeforeDelivery,expected")
            return lines.drop(1)
        }
    }
}
