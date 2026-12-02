package com.metrolist.music.ui.player

import com.metrolist.music.ui.component.collapsedAnchor
import com.metrolist.music.ui.component.dismissedAnchor
import com.metrolist.music.ui.component.expandedAnchor
import org.junit.Assert.assertEquals
import org.junit.Test

class MiniPlayerVisibilityTest {
    @Test
    fun `queue with a song shows a dismissed mini player`() {
        assertEquals(
            MiniPlayerSheetAction.SHOW,
            miniPlayerSheetAction(hasQueuedMedia = true, targetAnchor = dismissedAnchor, isDismissed = true),
        )
    }

    @Test
    fun `queue with a song shows the mini player while the sheet still heads to dismissed`() {
        // A rebuilt sheet state animating from the collapsed height down to a stale "dismissed" anchor.
        assertEquals(
            MiniPlayerSheetAction.SHOW,
            miniPlayerSheetAction(hasQueuedMedia = true, targetAnchor = dismissedAnchor, isDismissed = false),
        )
    }

    @Test
    fun `queue with a song shows the mini player stuck at the bottom`() {
        assertEquals(
            MiniPlayerSheetAction.SHOW,
            miniPlayerSheetAction(hasQueuedMedia = true, targetAnchor = collapsedAnchor, isDismissed = true),
        )
    }

    @Test
    fun `visible mini player and open full player are left alone`() {
        assertEquals(
            MiniPlayerSheetAction.NONE,
            miniPlayerSheetAction(hasQueuedMedia = true, targetAnchor = collapsedAnchor, isDismissed = false),
        )
        assertEquals(
            MiniPlayerSheetAction.NONE,
            miniPlayerSheetAction(hasQueuedMedia = true, targetAnchor = expandedAnchor, isDismissed = false),
        )
    }

    @Test
    fun `empty queue hides the mini player`() {
        assertEquals(
            MiniPlayerSheetAction.HIDE,
            miniPlayerSheetAction(hasQueuedMedia = false, targetAnchor = collapsedAnchor, isDismissed = false),
        )
        assertEquals(
            MiniPlayerSheetAction.HIDE,
            miniPlayerSheetAction(hasQueuedMedia = false, targetAnchor = expandedAnchor, isDismissed = false),
        )
    }

    @Test
    fun `empty queue with the sheet already hidden does nothing`() {
        assertEquals(
            MiniPlayerSheetAction.NONE,
            miniPlayerSheetAction(hasQueuedMedia = false, targetAnchor = dismissedAnchor, isDismissed = true),
        )
    }
}
