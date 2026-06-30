package com.example.roomsplit.domain.logic

import com.example.roomsplit.domain.model.MemberBalance
import com.example.roomsplit.domain.model.Settlement
import kotlin.math.abs
import kotlin.math.min

object SettlementEngine {
    fun minimizeDebts(
        groupId: Long,
        balances: List<MemberBalance>
    ): List<Settlement> {
        val creditors = balances.filter { it.netBalance > 0.01 }
            .map { it.memberId to it.netBalance }.toMutableList()
        val debtors = balances.filter { it.netBalance < -0.01 }
            .map { it.memberId to abs(it.netBalance) }.toMutableList()

        val settlements = mutableListOf<Settlement>()

        var cIdx = 0
        var dIdx = 0

        while (cIdx < creditors.size && dIdx < debtors.size) {
            val creditor = creditors[cIdx]
            val debtor = debtors[dIdx]

            val payment = min(creditor.second, debtor.second)
            
            if (payment > 0) {
                settlements.add(
                    Settlement(
                        groupId = groupId,
                        fromUser = debtor.first,
                        toUser = creditor.first,
                        amount = payment
                    )
                )
            }

            creditors[cIdx] = creditor.first to (creditor.second - payment)
            debtors[dIdx] = debtor.first to (debtor.second - payment)

            if (creditors[cIdx].second < 0.01) cIdx++
            if (debtors[dIdx].second < 0.01) dIdx++
        }

        return settlements
    }
}
