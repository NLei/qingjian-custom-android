package app.qingjian.inputmethod.keyboard

/**
 * 按键命中时左右边界各向外多让多少（dp）。只影响 [KeyboardView.slotAt] 的归属判定，
 * 不改 `KeySlot.bounds`：绘制、滑行解码、长按气泡仍按原几何。
 */
class HitBias(val leftDp: Float = 0f, val rightDp: Float = 0f) {
    companion object {
        val NONE = HitBias()

        /**
         * 按敲错记录定的静态偏置：想打 e 却敲成 r 23 次、反向 0 次（e 的拼音频率约是 r 的 7.5 倍）。
         * e 的右边界向外让一个键缝（`gapX` 两侧共 5dp），e/r 的分界从缝中点移到 r 的左缘；只作用于字母键。
         */
        val BY_LETTER: Map<Char, HitBias> = mapOf('e' to HitBias(rightDp = 5f))
    }
}
