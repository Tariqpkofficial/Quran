package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.EasyControlsIconAction
import com.example.ui.viewmodel.QuranViewModel
import com.example.ui.viewmodel.ScreenDestination
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ZakatScreen(
    viewModel: QuranViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val preferences by viewModel.appPreferences.collectAsState()
    val goldGrams by viewModel.zakatGoldGrams.collectAsState()
    val goldKarat by viewModel.zakatGoldKarat.collectAsState()
    val silverGrams by viewModel.zakatSilverGrams.collectAsState()
    val cash by viewModel.zakatCash.collectAsState()
    val investments by viewModel.zakatInvestments.collectAsState()
    val debts by viewModel.zakatDebts.collectAsState()
    val currency by viewModel.zakatCurrency.collectAsState()
    val customGoldRate by viewModel.zakatCustomGoldRate.collectAsState()
    val customSilverRate by viewModel.zakatCustomSilverRate.collectAsState()

    val calculation = remember(
        goldGrams, goldKarat, silverGrams, cash, investments, debts, currency,
        customGoldRate, customSilverRate, preferences.nisabStandard
    ) {
        viewModel.calculateZakat()
    }

    val currencyList = listOf("USD", "EUR", "GBP", "SAR", "AED", "PKR", "IDR", "TRY")
    val karatList = listOf(24, 22, 18)
    val nisabStandards = listOf("Gold (87.48g)", "Silver (612.36g)")

    val formatCurrency = { amount: Double ->
        val formatter = NumberFormat.getNumberInstance(Locale.US).apply {
            maximumFractionDigits = 2
            minimumFractionDigits = 2
        }
        "${formatter.format(amount)} $currency"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("zakat_screen")
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.navigateBack() },
                    modifier = Modifier.testTag("zakat_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Zakat Calculator",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "حَاسِبَةُ الزَّكَاة • 2.5% Wealth Purification",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = {
                        viewModel.updateZakatInputs(
                            gold = "0", karat = 24, silver = "0",
                            cash = "0", investments = "0", debts = "0",
                            customGoldRate = "", customSilverRate = ""
                        )
                    }
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Reset", tint = MaterialTheme.colorScheme.primary)
                }
                EasyControlsIconAction(
                    onClick = { viewModel.setQuickManageVisible(true) },
                    testTag = "zakat_easy_controls_button"
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 840.dp)
                .align(Alignment.CenterHorizontally)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 3 Easy Steps Helper Banner
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "3 Easy Steps: 1) Pick your currency & Nisab  •  2) Enter Gold, Silver, Cash & Debts  •  3) See 2.5% Zakat instantly above.",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }

            // Currency & Nisab Standard Selector
            Column {
                Text(
                    text = "Currency & Nisab Standard",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    currencyList.forEach { curr ->
                        FilterChip(
                            selected = currency == curr,
                            onClick = { viewModel.updateZakatInputs(currency = curr) },
                            label = { Text(curr, fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            shape = RoundedCornerShape(10.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    nisabStandards.forEach { std ->
                        FilterChip(
                            selected = preferences.nisabStandard == std,
                            onClick = { viewModel.setZakatNisabStandard(std) },
                            label = { Text("Nisab: $std", style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("nisab_${std.take(4)}")
                        )
                    }
                }
            }

            // Results Card Hero
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .testTag("zakat_summary_card"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    if (calculation.isEligible) Color(0xFF1B5E20).copy(alpha = 0.12f)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                    MaterialTheme.colorScheme.surface
                                )
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total Zakat Payable (2.5%)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (calculation.isEligible) Color(0xFF2E7D32) else MaterialTheme.colorScheme.outline
                            ) {
                                Text(
                                    text = if (calculation.isEligible) "Nisab Met" else "Below Nisab",
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = formatCurrency(calculation.zakatPayable),
                            style = MaterialTheme.typography.headlineLarge.copy(fontSize = 32.sp),
                            fontWeight = FontWeight.ExtraBold,
                            color = if (calculation.isEligible) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Net Zakatable Wealth", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(formatCurrency(calculation.netZakatable), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Nisab (${calculation.nisabStandardLabel})", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(formatCurrency(calculation.nisabThreshold), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val summary = buildString {
                                        append("Zakat Summary (${calculation.nisabStandardLabel})\n")
                                        append("Gold Value: ${formatCurrency(calculation.goldValue)}\n")
                                        append("Silver Value: ${formatCurrency(calculation.silverValue)}\n")
                                        append("Cash & Investments: ${formatCurrency(calculation.cashAndInvestments)}\n")
                                        append("Deductible Debts: ${formatCurrency(calculation.totalLiabilities)}\n")
                                        append("Net Zakatable Wealth: ${formatCurrency(calculation.netZakatable)}\n")
                                        append("Nisab Threshold: ${formatCurrency(calculation.nisabThreshold)}\n")
                                        append("Zakat Payable (2.5%): ${formatCurrency(calculation.zakatPayable)}")
                                    }
                                    val sendIntent = Intent().apply {
                                        action = Intent.ACTION_SEND
                                        putExtra(Intent.EXTRA_TEXT, summary)
                                        type = "text/plain"
                                    }
                                    context.startActivity(Intent.createChooser(sendIntent, "Share Zakat Calculation"))
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Share Report", style = MaterialTheme.typography.labelMedium)
                            }

                            if (calculation.isEligible) {
                                Button(
                                    onClick = { viewModel.navigateTo(ScreenDestination.DONATION) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("pay_zakat_button"),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Filled.Favorite, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Pay Zakat", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium)
                                }
                            }
                        }
                    }
                }
            }

            // Asset Inputs Section
            Text(
                text = "1. Gold & Silver Assets",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Gold Holdings (Grams & Purity)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        karatList.forEach { k ->
                            FilterChip(
                                selected = goldKarat == k,
                                onClick = { viewModel.updateZakatInputs(karat = k) },
                                label = { Text("${k}K") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = if (goldGrams == "0") "" else goldGrams,
                            onValueChange = { viewModel.updateZakatInputs(gold = it.ifBlank { "0" }) },
                            modifier = Modifier.weight(1f),
                            label = { Text("Gold (grams)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                        OutlinedTextField(
                            value = customGoldRate,
                            onValueChange = { viewModel.updateZakatInputs(customGoldRate = it) },
                            modifier = Modifier.weight(1f),
                            label = { Text("24K Rate/g ($currency)") },
                            placeholder = { Text("Auto") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Silver Holdings (Grams)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = if (silverGrams == "0") "" else silverGrams,
                            onValueChange = { viewModel.updateZakatInputs(silver = it.ifBlank { "0" }) },
                            modifier = Modifier.weight(1f),
                            label = { Text("Silver (grams)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                        OutlinedTextField(
                            value = customSilverRate,
                            onValueChange = { viewModel.updateZakatInputs(customSilverRate = it) },
                            modifier = Modifier.weight(1f),
                            label = { Text("Silver Rate/g ($currency)") },
                            placeholder = { Text("Auto") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            Text(
                text = "2. Cash, Bank Accounts & Investments",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            OutlinedTextField(
                value = if (cash == "0") "" else cash,
                onValueChange = { viewModel.updateZakatInputs(cash = it.ifBlank { "0" }) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("zakat_cash_input"),
                label = { Text("Cash in Hand & Bank Accounts ($currency)") },
                leadingIcon = { Icon(Icons.Filled.AccountBalance, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(100, 500, 1000, 5000).forEach { delta ->
                    FilterChip(
                        selected = false,
                        onClick = {
                            val currentVal = cash.toDoubleOrNull() ?: 0.0
                            val updated = currentVal + delta
                            val formatted = if (updated % 1.0 == 0.0) updated.toLong().toString() else updated.toString()
                            viewModel.updateZakatInputs(cash = formatted)
                        },
                        label = { Text("+$delta", style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.testTag("zakat_cash_plus_$delta")
                    )
                }
                FilterChip(
                    selected = false,
                    onClick = { viewModel.updateZakatInputs(cash = "0") },
                    label = { Text("Clear Cash", style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.testTag("zakat_cash_clear")
                )
            }

            OutlinedTextField(
                value = if (investments == "0") "" else investments,
                onValueChange = { viewModel.updateZakatInputs(investments = it.ifBlank { "0" }) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Business Stock, Shares & Crypto ($currency)") },
                leadingIcon = { Icon(Icons.Filled.MonetizationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Text(
                text = "3. Deductible Liabilities & Debts",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.error
            )

            OutlinedTextField(
                value = if (debts == "0") "" else debts,
                onValueChange = { viewModel.updateZakatInputs(debts = it.ifBlank { "0" }) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Immediate Debts & Bills Due ($currency)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(Icons.Filled.Info, contentDescription = null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Quranic Foundation (Surah At-Tawbah 9:60)",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "“Zakah expenditures are only for the poor and for the needy and for those employed to collect it and for bringing hearts together and for freeing captives and for those in debt and for the cause of Allah and for the traveler...”",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
