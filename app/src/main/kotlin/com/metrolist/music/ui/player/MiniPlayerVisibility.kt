package com.metrolist.music.ui.player

import com.metrolist.music.ui.component.dismissedAnchor

enum class MiniPlayerSheetAction { SHOW, HIDE, NONE }

/**
 * Decides what the player sheet must do so that the mini player matches the playback queue:
 * visible whenever the queue holds a song, hidden only when the queue is empty.
 *
 * [targetAnchor] is where the sheet was last sent and [isDismissed] where it is now; both are
 * checked because a rebuilt sheet can be moving towards a stale position.
 */
fun miniPlayerSheetAction(
    hasQueuedMedia: Boolean,
    targetAnchor: Int,
    isDismissed: Boolean,
): MiniPlayerSheetAction {
    val headingToHidden = targetAnchor == dismissedAnchor || isDismissed
    val fullyHidden = targetAnchor == dismissedAnchor && isDismissed
    return when {
        hasQueuedMedia && headingToHidden -> MiniPlayerSheetAction.SHOW
        !hasQueuedMedia && !fullyHidden -> MiniPlayerSheetAction.HIDE
        else -> MiniPlayerSheetAction.NONE
    }
}
