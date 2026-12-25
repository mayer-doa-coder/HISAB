package io.github.mayerdoacoder.hisab.preview

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import io.github.mayerdoacoder.hisab.R
import io.github.mayerdoacoder.hisab.domain.formatCount
import io.github.mayerdoacoder.hisab.domain.formatTaka
import io.github.mayerdoacoder.hisab.ui.components.PrimaryButton
import io.github.mayerdoacoder.hisab.ui.components.SecondaryButton
import io.github.mayerdoacoder.hisab.ui.components.switchLanguageAction
import io.github.mayerdoacoder.hisab.ui.shop.ScreenColumn
import io.github.mayerdoacoder.hisab.ui.theme.HisabText

@Composable
internal fun SampleCheckout(
    day: SampleDay,
    onDraft: (Draft) -> Unit,
    onStep: (Step) -> Unit,
    onConfirm: (Boolean) -> Unit,
    onExit: () -> Unit,
) {
    val draft = day.draft
    val bn = booleanResource(R.bool.bangla_digits)
    Box(Modifier.imePadding()) {
        key(day.step, draft != null) {
            ScreenColumn {
                HisabText(stringResource(R.string.sample_shop_name), style = MaterialTheme.typography.bodyMedium)
                when (day.step) {
                    Step.EDIT ->
                        if (draft == null) {
                            Title(stringResource(R.string.sample_pick_product))
                            SampleCard {
                                HisabText(stringResource(R.string.sample_packets, formatCount(day.remaining, bn)))
                                HisabText(stringResource(R.string.sample_packet_price, formatTaka(PRICE_POISHA, bn)))
                                PrimaryButton(
                                    SAMPLE_PRODUCT,
                                    { onDraft(Draft(quantity = formatCount(1, bn))) },
                                    enabled = day.remaining > 0,
                                    icon = R.drawable.ic_add,
                                )
                                if (day.remaining == 0) HisabText(stringResource(R.string.sample_sold_out))
                            }
                        } else {
                            SaleForm(draft, day.remaining, onDraft, onStep)
                        }
                    Step.CUSTOMER -> {
                        Title(stringResource(R.string.sample_pick_customer))
                        Customer.entries.forEach { customer ->
                            SecondaryButton(
                                customer.label,
                                { onDraft(requireNotNull(draft).copy(customer = customer)) },
                                Modifier.testTag(customer.id),
                            )
                        }
                        SecondaryButton(stringResource(R.string.go_back), { onStep(Step.EDIT) })
                    }
                    Step.REVIEW -> {
                        Title(stringResource(R.string.sample_review))
                        val sale = requireNotNull(draft?.validated(day.remaining))
                        SaleSummary(sale)
                        sale.customer?.let { customer ->
                            HisabText(
                                stringResource(R.string.sample_owes, customer.label, formatTaka(sale.baki, bn)),
                                style = MaterialTheme.typography.bodyLarge,
                            )
                        }
                        PrimaryButton(stringResource(R.string.sample_confirm), { onConfirm(false) }, icon = R.drawable.ic_check)
                        SecondaryButton(stringResource(R.string.sample_edit), { onStep(Step.EDIT) })
                        SecondaryButton(stringResource(R.string.sample_fail), { onConfirm(true) })
                    }
                    Step.FAILED -> {
                        StatusLine(R.drawable.ic_warning, stringResource(R.string.sample_failure), true)
                        PrimaryButton(stringResource(R.string.sample_review), { onStep(Step.REVIEW) })
                    }
                    Step.RECEIPT -> {
                        StatusLine(R.drawable.ic_check, stringResource(R.string.sample_saved))
                        SaleSummary(day.sales.last())
                        SyncStatus(day)
                        PrimaryButton(stringResource(R.string.sample_done), onExit)
                    }
                }
                if (day.step != Step.RECEIPT) SecondaryButton(stringResource(R.string.sample_cancel), onExit)
                SecondaryButton(
                    stringResource(R.string.change_language, stringResource(R.string.switch_language)),
                    switchLanguageAction(),
                )
            }
        }
    }
}

@Composable
private fun Title(text: String) {
    HisabText(text, Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
}

@Composable
private fun SaleForm(
    draft: Draft,
    available: Int,
    onDraft: (Draft) -> Unit,
    onStep: (Step) -> Unit,
) {
    val bn = booleanResource(R.bool.bangla_digits)
    val count = draft.packets
    val total = draft.total
    val difference = draft.difference
    SampleCard {
        Title(SAMPLE_PRODUCT)
        HisabText(stringResource(R.string.sample_packet_price, formatTaka(PRICE_POISHA, bn)))
        NumberField(
            "packets",
            stringResource(R.string.sample_quantity),
            draft.quantity,
            if (count == null || count > available) stringResource(R.string.sample_quantity_error, formatCount(available, bn)) else null,
            whole = true,
        ) { onDraft(draft.copy(quantity = it)) }
        if (total != null && count != null && count <= available) AmountRow(stringResource(R.string.sample_total), total)
    }
    SampleCard {
        NumberField(
            "cash",
            stringResource(R.string.sample_cash_input),
            draft.cashText,
            if (draft.cashText.isNotEmpty() && draft.cash == null) stringResource(R.string.sample_cash_error) else null,
        ) { onDraft(draft.copy(cashText = it)) }
        if (draft.bakiText != null) {
            NumberField(
                "baki",
                stringResource(R.string.sample_baki_input),
                draft.bakiText,
                if ((draft.baki ?: 0L) == 0L) stringResource(R.string.sample_baki_error) else null,
            ) { onDraft(draft.copy(bakiText = it)) }
            SecondaryButton(
                draft.customer?.label ?: stringResource(R.string.sample_pick_customer),
                { onStep(Step.CUSTOMER) },
                icon = R.drawable.ic_baki,
            )
            SecondaryButton(stringResource(R.string.sample_remove_baki), { onDraft(draft.copy(bakiText = null, customer = null)) })
        }
        if (difference != null && count != null && count <= available && difference != 0L) {
            val message =
                when {
                    difference < 0 -> R.string.sample_excess
                    draft.bakiText != null -> R.string.sample_short
                    else -> R.string.sample_left
                }
            val amount = formatTaka(kotlin.math.abs(difference), bn)
            val mismatch = difference < 0 || draft.bakiText != null
            StatusLine(
                if (mismatch) R.drawable.ic_warning else R.drawable.ic_info,
                stringResource(message, amount),
                mismatch,
            )
            if (difference > 0 && draft.bakiText == null) {
                SecondaryButton(
                    stringResource(R.string.sample_use_baki, amount),
                    { onDraft(draft.copy(bakiText = amount.removePrefix("৳"))) },
                    icon = R.drawable.ic_baki,
                )
            }
        }
    }
    PrimaryButton(
        stringResource(R.string.sample_review),
        { onStep(Step.REVIEW) },
        enabled = draft.validated(available) != null,
    )
}

@Composable
private fun NumberField(
    tag: String,
    label: String,
    value: String,
    problem: String?,
    whole: Boolean = false,
    onChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        // Keep invalid pastes visibly invalid without putting unbounded text in saved state.
        onValueChange = { onChange(it.take(32)) },
        modifier = Modifier.fillMaxWidth().testTag(tag).semantics { if (problem != null) error(problem) },
        label = { HisabText(label) },
        isError = problem != null,
        singleLine = true,
        keyboardOptions =
            KeyboardOptions(
                keyboardType = if (whole) KeyboardType.Number else KeyboardType.Decimal,
                imeAction = ImeAction.Done,
            ),
    )
    if (problem != null) StatusLine(R.drawable.ic_warning, problem, true)
}

@Composable
internal fun SaleSummary(
    sale: SampleSale,
    product: String = SAMPLE_PRODUCT,
) {
    SampleCard {
        Title(product)
        HisabText(stringResource(R.string.sample_packet_count, formatCount(sale.packets, booleanResource(R.bool.bangla_digits))))
        sale.customer?.let { HisabText(it.label) }
        HorizontalDivider()
        AmountRow(stringResource(R.string.sample_cash), sale.cash)
        AmountRow(stringResource(R.string.tab_baki), sale.baki)
        HorizontalDivider()
        AmountRow(stringResource(R.string.sample_total), sale.total)
    }
}
