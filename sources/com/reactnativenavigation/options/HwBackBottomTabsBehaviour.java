package com.reactnativenavigation.options;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: HardwareBackButtonOptions.kt */
public abstract class HwBackBottomTabsBehaviour {
    private static final String BEHAVIOUR_EXIT = "exit";
    private static final String BEHAVIOUR_FIRST = "first";
    private static final String BEHAVIOUR_PREV = "previous";
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    private HwBackBottomTabsBehaviour() {
    }

    public /* synthetic */ HwBackBottomTabsBehaviour(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public boolean hasValue() {
        return true;
    }

    /* compiled from: HardwareBackButtonOptions.kt */
    public static final class Undefined extends HwBackBottomTabsBehaviour {
        public static final Undefined INSTANCE = new Undefined();

        public boolean hasValue() {
            return false;
        }

        private Undefined() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: HardwareBackButtonOptions.kt */
    public static final class Exit extends HwBackBottomTabsBehaviour {
        public static final Exit INSTANCE = new Exit();

        private Exit() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: HardwareBackButtonOptions.kt */
    public static final class PrevSelection extends HwBackBottomTabsBehaviour {
        public static final PrevSelection INSTANCE = new PrevSelection();

        private PrevSelection() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: HardwareBackButtonOptions.kt */
    public static final class JumpToFirst extends HwBackBottomTabsBehaviour {
        public static final JumpToFirst INSTANCE = new JumpToFirst();

        private JumpToFirst() {
            super((DefaultConstructorMarker) null);
        }
    }

    /* compiled from: HardwareBackButtonOptions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HwBackBottomTabsBehaviour fromString(String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1273775369) {
                    if (hashCode != 3127582) {
                        if (hashCode == 97440432 && str.equals(HwBackBottomTabsBehaviour.BEHAVIOUR_FIRST)) {
                            return JumpToFirst.INSTANCE;
                        }
                    } else if (str.equals(HwBackBottomTabsBehaviour.BEHAVIOUR_EXIT)) {
                        return Exit.INSTANCE;
                    }
                } else if (str.equals(HwBackBottomTabsBehaviour.BEHAVIOUR_PREV)) {
                    return PrevSelection.INSTANCE;
                }
            }
            return Undefined.INSTANCE;
        }
    }
}
