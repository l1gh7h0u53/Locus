package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.selectableGroup
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.i18n.LanguageResolver
import com.example.i18n.LanguageSearchFilter
import com.example.i18n.LocaleContextWrapper
import kotlinx.coroutines.delay
import java.util.Locale

/**
 * Searchable, alphabetically sorted modal dialog allowing the user to pick any of the
 * 28 supported offline UI languages.
 *
 * Languages are sorted alphabetically using locale-aware [java.text.Collator] rules for the
 * currently selected UI language ([currentLanguage]), and the live search bar filters across
 * localized names, native endonyms, English names, and canonical ISO/BCP-47 codes.
 *
 * @param visible Whether the language selection dialog is currently shown.
 * @param currentLanguage Currently active language tag (e.g., `"en"`, `"fa"`, `"zh-TW"`).
 * @param forceRtl When `true`, forces Right-to-Left layout direction for localization debugging.
 * @param searchDebounceMillis Debounce delay in milliseconds before applying non-empty search filters.
 * @param onDismiss Invoked when the user closes or dismisses the dialog without selecting.
 * @param onSelectLanguage Invoked with the canonical language code chosen by the user.
 */
@Composable
fun LanguageSelectionDialog(
    visible: Boolean,
    currentLanguage: String,
    forceRtl: Boolean = false,
    searchDebounceMillis: Long = LanguageSearchFilter.DEFAULT_DEBOUNCE_MS,
    onDismiss: () -> Unit,
    onSelectLanguage: (String) -> Unit
) {
    if (!visible) return

    val baseContext = LocalContext.current
    val activeLangNormalized = remember(currentLanguage) {
        LanguageResolver.normalizeLanguageCode(currentLanguage)
    }
    val localizedContext = remember(activeLangNormalized, forceRtl, baseContext) {
        try {
            LocaleContextWrapper.wrap(baseContext, activeLangNormalized, forceRtl = forceRtl)
        } catch (_: Throwable) {
            baseContext
        }
    }
    val dialogLayoutDir = if (forceRtl || LanguageResolver.isRtl(activeLangNormalized)) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }

    var languageSearchQuery by remember { mutableStateOf("") }
    var debouncedQuery by remember { mutableStateOf("") }
    var suppressInjectionMatches by remember { mutableStateOf(false) }
    var debouncedSuppress by remember { mutableStateOf(false) }

    val sortedLanguages = remember(activeLangNormalized) {
        LanguageResolver.getSortedLanguagesForLocale(activeLangNormalized)
    }
    val searchIndex = remember(sortedLanguages, activeLangNormalized) {
        LanguageSearchFilter.buildIndex(sortedLanguages, activeLangNormalized)
    }

    // Debounce non-empty queries to prevent unnecessary filtering during rapid typing;
    // clearing the input resets immediately so the full list snaps back cleanly.
    LaunchedEffect(languageSearchQuery, suppressInjectionMatches, searchDebounceMillis) {
        if (languageSearchQuery.isBlank()) {
            debouncedQuery = ""
            debouncedSuppress = false
        } else {
            if (searchDebounceMillis > 0L) {
                delay(searchDebounceMillis)
            }
            debouncedQuery = languageSearchQuery
            debouncedSuppress = suppressInjectionMatches
        }
    }

    val filteredEntries = remember(searchIndex, debouncedQuery, debouncedSuppress) {
        LanguageSearchFilter.filterEntries(
            entries = searchIndex,
            query = debouncedQuery,
            suppressMatches = debouncedSuppress
        )
    }
    val listState = rememberLazyListState()
    LaunchedEffect(debouncedQuery, debouncedSuppress) {
        if (filteredEntries.isNotEmpty()) {
            listState.scrollToItem(0)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        CompositionLocalProvider(
            LocalContext provides localizedContext,
            LocalConfiguration provides localizedContext.resources.configuration,
            LocalLayoutDirection provides dialogLayoutDir
        ) {
        val languagePaneTitle = stringResource(R.string.a11y_language_dialog_pane)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .widthIn(max = 520.dp)
                .semantics { paneTitle = languagePaneTitle }
                .testTag("language_selection_dialog"),
            shape = RoundedCornerShape(28.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.select_language_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .animateRtlDirectionSlide()
                            .semantics { heading() }
                    )
                    Text(
                        text = stringResource(R.string.languages_count_label, sortedLanguages.size),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.animateRtlDirectionSlide()
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = languageSearchQuery,
                    onValueChange = { rawInput ->
                        val sanitized = LanguageSearchFilter.sanitizeInput(rawInput)
                        val isInjection = LanguageSearchFilter.containsInjectionAttempt(rawInput) ||
                            LanguageSearchFilter.containsInjectionAttempt(sanitized)
                        suppressInjectionMatches = isInjection
                        languageSearchQuery = sanitized
                        if (sanitized.isBlank()) {
                            debouncedQuery = ""
                            debouncedSuppress = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("language_search_input"),
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_language_placeholder),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(R.string.search_action)
                        )
                    },
                    trailingIcon = {
                        if (languageSearchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = {
                                    languageSearchQuery = ""
                                    debouncedQuery = ""
                                    suppressInjectionMatches = false
                                    debouncedSuppress = false
                                },
                                modifier = Modifier.testTag("clear_language_search_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = stringResource(R.string.clear_search_action)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (filteredEntries.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.no_language_found),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .semantics { selectableGroup() }
                            .testTag("language_list")
                    ) {
                        items(filteredEntries, key = { it.info.code }) { entry ->
                            val langInfo = entry.info
                            val isSelected = activeLangNormalized == langInfo.code
                            val localizedName = entry.localizedName
                            val isoDetails = stringResource(
                                R.string.iso_label,
                                langInfo.code.uppercase(Locale.US),
                                langInfo.dir.uppercase(Locale.US)
                            )
                            val subtitleText = if (!langInfo.name.equals(localizedName, ignoreCase = true)) {
                                "${langInfo.name} • $isoDetails"
                            } else {
                                isoDetails
                            }
                            val langStateDesc = if (isSelected) {
                                stringResource(R.string.a11y_tip_rate_selected)
                            } else {
                                stringResource(R.string.a11y_tip_rate_unselected)
                            }

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .heightIn(min = 48.dp)
                                    .testTag("language_option_${langInfo.code}")
                                    .clickable(
                                        role = Role.RadioButton,
                                        onClickLabel = localizedName
                                    ) {
                                        onSelectLanguage(langInfo.code)
                                    }
                                    .semantics {
                                        selected = isSelected
                                        stateDescription = langStateDesc
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    }
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val itemTextAlign = rememberAnimatedRtlHorizontalAlignment()
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .animateRtlDirectionSlide(),
                                        horizontalAlignment = itemTextAlign
                                    ) {
                                        Text(
                                            text = localizedName,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = subtitleText,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = stringResource(R.string.selected_language_desc),
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = onDismiss,
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Text(stringResource(R.string.close_button))
                    }
                }
            }
        }
        }
    }
}
