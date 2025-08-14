package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.MetadataRepo;
import java.util.Arrays;

final class EmojiProcessor {
    private final int[] mEmojiAsDefaultStyleExceptions;
    private EmojiCompat.GlyphChecker mGlyphChecker;
    private final MetadataRepo mMetadataRepo;
    private final EmojiCompat.SpanFactory mSpanFactory;
    private final boolean mUseEmojiAsDefaultStyle;

    private static boolean hasInvalidSelection(int i, int i2) {
        return i == -1 || i2 == -1 || i != i2;
    }

    EmojiProcessor(MetadataRepo metadataRepo, EmojiCompat.SpanFactory spanFactory, EmojiCompat.GlyphChecker glyphChecker, boolean z, int[] iArr) {
        this.mSpanFactory = spanFactory;
        this.mMetadataRepo = metadataRepo;
        this.mGlyphChecker = glyphChecker;
        this.mUseEmojiAsDefaultStyle = z;
        this.mEmojiAsDefaultStyleExceptions = iArr;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0046 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0062 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0122  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence process(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof androidx.emoji2.text.SpannableBuilder
            if (r0 == 0) goto L_0x000a
            r1 = r11
            androidx.emoji2.text.SpannableBuilder r1 = (androidx.emoji2.text.SpannableBuilder) r1
            r1.beginBatchEdit()
        L_0x000a:
            java.lang.Class<androidx.emoji2.text.EmojiSpan> r1 = androidx.emoji2.text.EmojiSpan.class
            if (r0 != 0) goto L_0x002c
            boolean r2 = r11 instanceof android.text.Spannable     // Catch:{ all -> 0x0129 }
            if (r2 == 0) goto L_0x0013
            goto L_0x002c
        L_0x0013:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch:{ all -> 0x0129 }
            if (r2 == 0) goto L_0x002a
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch:{ all -> 0x0129 }
            int r3 = r12 + -1
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r1)     // Catch:{ all -> 0x0129 }
            if (r2 > r13) goto L_0x002a
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable r2 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable     // Catch:{ all -> 0x0129 }
            r2.<init>((java.lang.CharSequence) r11)     // Catch:{ all -> 0x0129 }
            goto L_0x0034
        L_0x002a:
            r2 = 0
            goto L_0x0034
        L_0x002c:
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable r2 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable     // Catch:{ all -> 0x0129 }
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch:{ all -> 0x0129 }
            r2.<init>((android.text.Spannable) r3)     // Catch:{ all -> 0x0129 }
        L_0x0034:
            r3 = 0
            if (r2 == 0) goto L_0x0060
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r1)     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.EmojiSpan[] r4 = (androidx.emoji2.text.EmojiSpan[]) r4     // Catch:{ all -> 0x0129 }
            if (r4 == 0) goto L_0x0060
            int r5 = r4.length     // Catch:{ all -> 0x0129 }
            if (r5 <= 0) goto L_0x0060
            int r5 = r4.length     // Catch:{ all -> 0x0129 }
            r6 = r3
        L_0x0044:
            if (r6 >= r5) goto L_0x0060
            r7 = r4[r6]     // Catch:{ all -> 0x0129 }
            int r8 = r2.getSpanStart(r7)     // Catch:{ all -> 0x0129 }
            int r9 = r2.getSpanEnd(r7)     // Catch:{ all -> 0x0129 }
            if (r8 == r13) goto L_0x0055
            r2.removeSpan(r7)     // Catch:{ all -> 0x0129 }
        L_0x0055:
            int r12 = java.lang.Math.min(r8, r12)     // Catch:{ all -> 0x0129 }
            int r13 = java.lang.Math.max(r9, r13)     // Catch:{ all -> 0x0129 }
            int r6 = r6 + 1
            goto L_0x0044
        L_0x0060:
            if (r12 == r13) goto L_0x0120
            int r4 = r11.length()     // Catch:{ all -> 0x0129 }
            if (r12 < r4) goto L_0x006a
            goto L_0x0120
        L_0x006a:
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r4) goto L_0x007d
            if (r2 == 0) goto L_0x007d
            int r4 = r2.length()     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r1 = r2.getSpans(r3, r4, r1)     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.EmojiSpan[] r1 = (androidx.emoji2.text.EmojiSpan[]) r1     // Catch:{ all -> 0x0129 }
            int r1 = r1.length     // Catch:{ all -> 0x0129 }
            int r14 = r14 - r1
        L_0x007d:
            androidx.emoji2.text.EmojiProcessor$ProcessorSm r1 = new androidx.emoji2.text.EmojiProcessor$ProcessorSm     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.MetadataRepo r4 = r10.mMetadataRepo     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.MetadataRepo$Node r4 = r4.getRootNode()     // Catch:{ all -> 0x0129 }
            boolean r5 = r10.mUseEmojiAsDefaultStyle     // Catch:{ all -> 0x0129 }
            int[] r6 = r10.mEmojiAsDefaultStyleExceptions     // Catch:{ all -> 0x0129 }
            r1.<init>(r4, r5, r6)     // Catch:{ all -> 0x0129 }
            int r4 = java.lang.Character.codePointAt(r11, r12)     // Catch:{ all -> 0x0129 }
            r5 = r4
            r4 = r3
            r3 = r2
        L_0x0093:
            r2 = r12
        L_0x0094:
            if (r12 >= r13) goto L_0x00e6
            if (r4 >= r14) goto L_0x00e6
            int r6 = r1.check(r5)     // Catch:{ all -> 0x0129 }
            r7 = 1
            if (r6 == r7) goto L_0x00d4
            r7 = 2
            if (r6 == r7) goto L_0x00c8
            r7 = 3
            if (r6 == r7) goto L_0x00a6
            goto L_0x0094
        L_0x00a6:
            if (r15 != 0) goto L_0x00b2
            androidx.emoji2.text.EmojiMetadata r6 = r1.getFlushMetadata()     // Catch:{ all -> 0x0129 }
            boolean r6 = r10.hasGlyph(r11, r2, r12, r6)     // Catch:{ all -> 0x0129 }
            if (r6 != 0) goto L_0x0093
        L_0x00b2:
            if (r3 != 0) goto L_0x00be
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable r3 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable     // Catch:{ all -> 0x0129 }
            android.text.SpannableString r6 = new android.text.SpannableString     // Catch:{ all -> 0x0129 }
            r6.<init>(r11)     // Catch:{ all -> 0x0129 }
            r3.<init>((android.text.Spannable) r6)     // Catch:{ all -> 0x0129 }
        L_0x00be:
            androidx.emoji2.text.EmojiMetadata r6 = r1.getFlushMetadata()     // Catch:{ all -> 0x0129 }
            r10.addEmoji(r3, r6, r2, r12)     // Catch:{ all -> 0x0129 }
            int r4 = r4 + 1
            goto L_0x0093
        L_0x00c8:
            int r6 = java.lang.Character.charCount(r5)     // Catch:{ all -> 0x0129 }
            int r12 = r12 + r6
            if (r12 >= r13) goto L_0x0094
            int r5 = java.lang.Character.codePointAt(r11, r12)     // Catch:{ all -> 0x0129 }
            goto L_0x0094
        L_0x00d4:
            int r12 = java.lang.Character.codePointAt(r11, r2)     // Catch:{ all -> 0x0129 }
            int r12 = java.lang.Character.charCount(r12)     // Catch:{ all -> 0x0129 }
            int r2 = r2 + r12
            if (r2 >= r13) goto L_0x00e4
            int r12 = java.lang.Character.codePointAt(r11, r2)     // Catch:{ all -> 0x0129 }
            r5 = r12
        L_0x00e4:
            r12 = r2
            goto L_0x0094
        L_0x00e6:
            boolean r13 = r1.isInFlushableState()     // Catch:{ all -> 0x0129 }
            if (r13 == 0) goto L_0x0109
            if (r4 >= r14) goto L_0x0109
            if (r15 != 0) goto L_0x00fa
            androidx.emoji2.text.EmojiMetadata r13 = r1.getCurrentMetadata()     // Catch:{ all -> 0x0129 }
            boolean r13 = r10.hasGlyph(r11, r2, r12, r13)     // Catch:{ all -> 0x0129 }
            if (r13 != 0) goto L_0x0109
        L_0x00fa:
            if (r3 != 0) goto L_0x0102
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable r13 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable     // Catch:{ all -> 0x0129 }
            r13.<init>((java.lang.CharSequence) r11)     // Catch:{ all -> 0x0129 }
            r3 = r13
        L_0x0102:
            androidx.emoji2.text.EmojiMetadata r13 = r1.getCurrentMetadata()     // Catch:{ all -> 0x0129 }
            r10.addEmoji(r3, r13, r2, r12)     // Catch:{ all -> 0x0129 }
        L_0x0109:
            if (r3 == 0) goto L_0x0117
            android.text.Spannable r12 = r3.getUnwrappedSpannable()     // Catch:{ all -> 0x0129 }
            if (r0 == 0) goto L_0x0116
            androidx.emoji2.text.SpannableBuilder r11 = (androidx.emoji2.text.SpannableBuilder) r11
            r11.endBatchEdit()
        L_0x0116:
            return r12
        L_0x0117:
            if (r0 == 0) goto L_0x011f
            r12 = r11
            androidx.emoji2.text.SpannableBuilder r12 = (androidx.emoji2.text.SpannableBuilder) r12
            r12.endBatchEdit()
        L_0x011f:
            return r11
        L_0x0120:
            if (r0 == 0) goto L_0x0128
            r12 = r11
            androidx.emoji2.text.SpannableBuilder r12 = (androidx.emoji2.text.SpannableBuilder) r12
            r12.endBatchEdit()
        L_0x0128:
            return r11
        L_0x0129:
            r12 = move-exception
            if (r0 == 0) goto L_0x0131
            androidx.emoji2.text.SpannableBuilder r11 = (androidx.emoji2.text.SpannableBuilder) r11
            r11.endBatchEdit()
        L_0x0131:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.EmojiProcessor.process(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    static boolean handleOnKeyDown(Editable editable, int i, KeyEvent keyEvent) {
        boolean z;
        if (i != 67) {
            z = i != 112 ? false : delete(editable, keyEvent, true);
        } else {
            z = delete(editable, keyEvent, false);
        }
        if (!z) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private static boolean delete(Editable editable, KeyEvent keyEvent, boolean z) {
        EmojiSpan[] emojiSpanArr;
        if (hasModifiers(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!hasInvalidSelection(selectionStart, selectionEnd) && (emojiSpanArr = (EmojiSpan[]) editable.getSpans(selectionStart, selectionEnd, EmojiSpan.class)) != null && emojiSpanArr.length > 0) {
            int length = emojiSpanArr.length;
            int i = 0;
            while (i < length) {
                EmojiSpan emojiSpan = emojiSpanArr[i];
                int spanStart = editable.getSpanStart(emojiSpan);
                int spanEnd = editable.getSpanEnd(emojiSpan);
                if ((!z || spanStart != selectionStart) && ((z || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean handleDeleteSurroundingText(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int i3;
        int i4;
        if (editable != null && inputConnection != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (hasInvalidSelection(selectionStart, selectionEnd)) {
                return false;
            }
            if (z) {
                i4 = CodepointIndexFinder.findIndexBackward(editable, selectionStart, Math.max(i, 0));
                i3 = CodepointIndexFinder.findIndexForward(editable, selectionEnd, Math.max(i2, 0));
                if (i4 == -1 || i3 == -1) {
                    return false;
                }
            } else {
                i4 = Math.max(selectionStart - i, 0);
                i3 = Math.min(selectionEnd + i2, editable.length());
            }
            EmojiSpan[] emojiSpanArr = (EmojiSpan[]) editable.getSpans(i4, i3, EmojiSpan.class);
            if (emojiSpanArr != null && emojiSpanArr.length > 0) {
                for (EmojiSpan emojiSpan : emojiSpanArr) {
                    int spanStart = editable.getSpanStart(emojiSpan);
                    int spanEnd = editable.getSpanEnd(emojiSpan);
                    i4 = Math.min(spanStart, i4);
                    i3 = Math.max(spanEnd, i3);
                }
                int max = Math.max(i4, 0);
                int min = Math.min(i3, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max, min);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    private static boolean hasModifiers(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void addEmoji(Spannable spannable, EmojiMetadata emojiMetadata, int i, int i2) {
        spannable.setSpan(this.mSpanFactory.createSpan(emojiMetadata), i, i2, 33);
    }

    private boolean hasGlyph(CharSequence charSequence, int i, int i2, EmojiMetadata emojiMetadata) {
        if (emojiMetadata.getHasGlyph() == 0) {
            emojiMetadata.setHasGlyph(this.mGlyphChecker.hasGlyph(charSequence, i, i2, emojiMetadata.getSdkAdded()));
        }
        return emojiMetadata.getHasGlyph() == 2;
    }

    static final class ProcessorSm {
        private int mCurrentDepth;
        private MetadataRepo.Node mCurrentNode;
        private final int[] mEmojiAsDefaultStyleExceptions;
        private MetadataRepo.Node mFlushNode;
        private int mLastCodepoint;
        private final MetadataRepo.Node mRootNode;
        private int mState = 1;
        private final boolean mUseEmojiAsDefaultStyle;

        private static boolean isEmojiStyle(int i) {
            return i == 65039;
        }

        private static boolean isTextStyle(int i) {
            return i == 65038;
        }

        ProcessorSm(MetadataRepo.Node node, boolean z, int[] iArr) {
            this.mRootNode = node;
            this.mCurrentNode = node;
            this.mUseEmojiAsDefaultStyle = z;
            this.mEmojiAsDefaultStyleExceptions = iArr;
        }

        /* access modifiers changed from: package-private */
        public int check(int i) {
            MetadataRepo.Node node = this.mCurrentNode.get(i);
            int i2 = 2;
            if (this.mState != 2) {
                if (node == null) {
                    i2 = reset();
                } else {
                    this.mState = 2;
                    this.mCurrentNode = node;
                    this.mCurrentDepth = 1;
                }
            } else if (node != null) {
                this.mCurrentNode = node;
                this.mCurrentDepth++;
            } else if (isTextStyle(i)) {
                i2 = reset();
            } else if (!isEmojiStyle(i)) {
                if (this.mCurrentNode.getData() != null) {
                    i2 = 3;
                    if (this.mCurrentDepth != 1) {
                        this.mFlushNode = this.mCurrentNode;
                        reset();
                    } else if (shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                        this.mFlushNode = this.mCurrentNode;
                        reset();
                    } else {
                        i2 = reset();
                    }
                } else {
                    i2 = reset();
                }
            }
            this.mLastCodepoint = i;
            return i2;
        }

        private int reset() {
            this.mState = 1;
            this.mCurrentNode = this.mRootNode;
            this.mCurrentDepth = 0;
            return 1;
        }

        /* access modifiers changed from: package-private */
        public EmojiMetadata getFlushMetadata() {
            return this.mFlushNode.getData();
        }

        /* access modifiers changed from: package-private */
        public EmojiMetadata getCurrentMetadata() {
            return this.mCurrentNode.getData();
        }

        /* access modifiers changed from: package-private */
        public boolean isInFlushableState() {
            if (this.mState != 2 || this.mCurrentNode.getData() == null || (this.mCurrentDepth <= 1 && !shouldUseEmojiPresentationStyleForSingleCodepoint())) {
                return false;
            }
            return true;
        }

        private boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
            if (this.mCurrentNode.getData().isDefaultEmoji() || isEmojiStyle(this.mLastCodepoint)) {
                return true;
            }
            if (this.mUseEmojiAsDefaultStyle) {
                if (this.mEmojiAsDefaultStyleExceptions == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.mEmojiAsDefaultStyleExceptions, this.mCurrentNode.getData().getCodepointAt(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final class CodepointIndexFinder {
        static int findIndexBackward(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    i--;
                    if (i < 0) {
                        return z ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i2--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i2--;
                    } else if (Character.isHighSurrogate(charAt)) {
                        return -1;
                    } else {
                        z = true;
                    }
                }
                return i;
            }
        }

        static int findIndexForward(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    if (r7 < length) {
                        char charAt = charSequence.charAt(r7);
                        if (z) {
                            if (!Character.isLowSurrogate(charAt)) {
                                return -1;
                            }
                            i2--;
                            i = r7 + 1;
                        } else if (!Character.isSurrogate(charAt)) {
                            i2--;
                            r7++;
                        } else if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        } else {
                            r7++;
                            z = true;
                        }
                    } else if (z) {
                        return -1;
                    } else {
                        return length;
                    }
                }
                return r7;
            }
        }
    }
}
