package com.hereliesaz.blusnu.data

import android.content.Context
import com.hereliesaz.aznavrail.updates.AzUpdateChecker
import com.hereliesaz.aznavrail.updates.AzUpdateResult
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/** Shared update discovery, preserving the existing post-disclaimer launch prompt. */
class AppUpdateChecker(private val context: Context) {
    /** Stable signed releases and signed rolling prereleases; local debug builds are skipped. */
    suspend fun getLatestVersionIfNewer(): AzUpdateResult.Available? =
        suspendCancellableCoroutine { continuation ->
            AzUpdateChecker.query(context, "HereLiesAz/BluSnu", includePrereleases = true) { result ->
                if (continuation.isActive) continuation.resume(result as? AzUpdateResult.Available)
            }
        }
}
