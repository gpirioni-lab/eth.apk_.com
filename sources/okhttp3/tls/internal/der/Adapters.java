package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.net.ProtocolException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.ByteString;

/* compiled from: Adapters.kt */
public final class Adapters {
    private static final DerAdapter<AnyValue> ANY_VALUE;
    private static final BasicDerAdapter<BitString> BIT_STRING;
    private static final BasicDerAdapter<Boolean> BOOLEAN;
    private static final BasicDerAdapter<Long> GENERALIZED_TIME;
    private static final BasicDerAdapter<String> IA5_STRING;
    public static final Adapters INSTANCE = new Adapters();
    private static final BasicDerAdapter<BigInteger> INTEGER_AS_BIG_INTEGER;
    private static final BasicDerAdapter<Long> INTEGER_AS_LONG = new BasicDerAdapter("INTEGER", 0, 2, new Adapters$INTEGER_AS_LONG$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
    private static final BasicDerAdapter<Unit> NULL;
    private static final BasicDerAdapter<String> OBJECT_IDENTIFIER;
    private static final BasicDerAdapter<ByteString> OCTET_STRING;
    private static final BasicDerAdapter<String> PRINTABLE_STRING;
    private static final BasicDerAdapter<Long> UTC_TIME;
    private static final BasicDerAdapter<String> UTF8_STRING;
    private static final List<Pair> defaultAnyChoices;

    private Adapters() {
    }

    static {
        BasicDerAdapter basicDerAdapter = new BasicDerAdapter("BOOLEAN", 0, 1, new Adapters$BOOLEAN$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        BOOLEAN = basicDerAdapter;
        BasicDerAdapter basicDerAdapter2 = new BasicDerAdapter("INTEGER", 0, 2, new Adapters$INTEGER_AS_BIG_INTEGER$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        INTEGER_AS_BIG_INTEGER = basicDerAdapter2;
        BasicDerAdapter basicDerAdapter3 = new BasicDerAdapter("BIT STRING", 0, 3, new Adapters$BIT_STRING$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        BIT_STRING = basicDerAdapter3;
        BasicDerAdapter basicDerAdapter4 = new BasicDerAdapter("OCTET STRING", 0, 4, new Adapters$OCTET_STRING$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        OCTET_STRING = basicDerAdapter4;
        BasicDerAdapter basicDerAdapter5 = new BasicDerAdapter("NULL", 0, 5, new Adapters$NULL$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        NULL = basicDerAdapter5;
        BasicDerAdapter basicDerAdapter6 = new BasicDerAdapter("OBJECT IDENTIFIER", 0, 6, new Adapters$OBJECT_IDENTIFIER$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        OBJECT_IDENTIFIER = basicDerAdapter6;
        BasicDerAdapter basicDerAdapter7 = new BasicDerAdapter("UTF8", 0, 12, new Adapters$UTF8_STRING$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        UTF8_STRING = basicDerAdapter7;
        BasicDerAdapter basicDerAdapter8 = new BasicDerAdapter("PRINTABLE STRING", 0, 19, new Adapters$PRINTABLE_STRING$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        PRINTABLE_STRING = basicDerAdapter8;
        BasicDerAdapter basicDerAdapter9 = new BasicDerAdapter("IA5 STRING", 0, 22, new Adapters$IA5_STRING$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        IA5_STRING = basicDerAdapter9;
        BasicDerAdapter basicDerAdapter10 = new BasicDerAdapter("UTC TIME", 0, 23, new Adapters$UTC_TIME$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        UTC_TIME = basicDerAdapter10;
        BasicDerAdapter basicDerAdapter11 = new BasicDerAdapter("GENERALIZED TIME", 0, 24, new Adapters$GENERALIZED_TIME$1(), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
        GENERALIZED_TIME = basicDerAdapter11;
        Adapters$ANY_VALUE$1 adapters$ANY_VALUE$1 = new Adapters$ANY_VALUE$1();
        ANY_VALUE = adapters$ANY_VALUE$1;
        Class<Void> cls = Void.class;
        defaultAnyChoices = CollectionsKt__CollectionsKt.listOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(Boolean.TYPE), basicDerAdapter), TuplesKt.to(Reflection.getOrCreateKotlinClass(BigInteger.class), basicDerAdapter2), TuplesKt.to(Reflection.getOrCreateKotlinClass(BitString.class), basicDerAdapter3), TuplesKt.to(Reflection.getOrCreateKotlinClass(ByteString.class), basicDerAdapter4), TuplesKt.to(Reflection.getOrCreateKotlinClass(Unit.class), basicDerAdapter5), TuplesKt.to(Reflection.getOrCreateKotlinClass(cls), basicDerAdapter6), TuplesKt.to(Reflection.getOrCreateKotlinClass(cls), basicDerAdapter7), TuplesKt.to(Reflection.getOrCreateKotlinClass(String.class), basicDerAdapter8), TuplesKt.to(Reflection.getOrCreateKotlinClass(cls), basicDerAdapter9), TuplesKt.to(Reflection.getOrCreateKotlinClass(cls), basicDerAdapter10), TuplesKt.to(Reflection.getOrCreateKotlinClass(Long.TYPE), basicDerAdapter11), TuplesKt.to(Reflection.getOrCreateKotlinClass(AnyValue.class), adapters$ANY_VALUE$1));
    }

    public final BasicDerAdapter<Boolean> getBOOLEAN() {
        return BOOLEAN;
    }

    public final BasicDerAdapter<Long> getINTEGER_AS_LONG() {
        return INTEGER_AS_LONG;
    }

    public final BasicDerAdapter<BigInteger> getINTEGER_AS_BIG_INTEGER() {
        return INTEGER_AS_BIG_INTEGER;
    }

    public final BasicDerAdapter<BitString> getBIT_STRING() {
        return BIT_STRING;
    }

    public final BasicDerAdapter<ByteString> getOCTET_STRING() {
        return OCTET_STRING;
    }

    public final BasicDerAdapter<Unit> getNULL() {
        return NULL;
    }

    public final BasicDerAdapter<String> getOBJECT_IDENTIFIER() {
        return OBJECT_IDENTIFIER;
    }

    public final BasicDerAdapter<String> getUTF8_STRING() {
        return UTF8_STRING;
    }

    public final BasicDerAdapter<String> getPRINTABLE_STRING() {
        return PRINTABLE_STRING;
    }

    public final BasicDerAdapter<String> getIA5_STRING() {
        return IA5_STRING;
    }

    public final BasicDerAdapter<Long> getUTC_TIME() {
        return UTC_TIME;
    }

    public final long parseUtcTime$okhttp_tls(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
        try {
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException unused) {
            throw new ProtocolException(Intrinsics.stringPlus("Failed to parse UTCTime ", str));
        }
    }

    public final String formatUtcTime$okhttp_tls(long j) {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.set2DigitYearStart(new Date(-631152000000L));
        String format = simpleDateFormat.format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(format, "dateFormat.format(date)");
        return format;
    }

    public final BasicDerAdapter<Long> getGENERALIZED_TIME() {
        return GENERALIZED_TIME;
    }

    public final DerAdapter<AnyValue> getANY_VALUE() {
        return ANY_VALUE;
    }

    public final long parseGeneralizedTime$okhttp_tls(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        try {
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException unused) {
            throw new ProtocolException(Intrinsics.stringPlus("Failed to parse GeneralizedTime ", str));
        }
    }

    public final String formatGeneralizedTime$okhttp_tls(long j) {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        String format = simpleDateFormat.format(Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(format, "dateFormat.format(date)");
        return format;
    }

    public final <T> BasicDerAdapter<T> sequence(String str, DerAdapter<?>[] derAdapterArr, Function1 function1, Function1 function12) {
        DerAdapter<?>[] derAdapterArr2 = derAdapterArr;
        Function1 function13 = function1;
        Function1 function14 = function12;
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(derAdapterArr2, "members");
        Intrinsics.checkNotNullParameter(function13, "decompose");
        Intrinsics.checkNotNullParameter(function14, "construct");
        return new BasicDerAdapter(str2, 0, 16, new Adapters$sequence$codec$1(derAdapterArr2, function14, function13), false, (Object) null, false, 112, (DefaultConstructorMarker) null);
    }

    public final DerAdapter<Pair> choice(DerAdapter<?>... derAdapterArr) {
        Intrinsics.checkNotNullParameter(derAdapterArr, "choices");
        return new Adapters$choice$1(derAdapterArr);
    }

    public final DerAdapter<Object> usingTypeHint(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "chooser");
        return new Adapters$usingTypeHint$1(function1);
    }

    public static /* synthetic */ DerAdapter any$default(Adapters adapters, Pair[] pairArr, boolean z, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            Object[] array = defaultAnyChoices.toArray(new Pair[0]);
            if (array != null) {
                pairArr = (Pair[]) array;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return adapters.any(pairArr, z, obj);
    }

    public final DerAdapter<Object> any(Pair[] pairArr, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(pairArr, "choices");
        return new Adapters$any$1(z, obj, pairArr);
    }
}
