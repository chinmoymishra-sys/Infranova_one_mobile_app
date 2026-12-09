package com.infranova.one.core.designsystem.components.feedback

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.infranova.one.core.localization.resources.Res
import com.infranova.one.core.localization.resources.loading
import org.jetbrains.compose.resources.stringResource

@Composable
fun LoadingIndicator(modifier: Modifier = Modifier) {
    val description = stringResource(Res.string.loading)
    CircularProgressIndicator(modifier.semantics { contentDescription = description })
}
