package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$startSearchForLocalPairingPeers$1 extends Lambda implements Function0 {
    public static final NetworkManager$startSearchForLocalPairingPeers$1 INSTANCE = new NetworkManager$startSearchForLocalPairingPeers$1();

    NetworkManager$startSearchForLocalPairingPeers$1() {
        super(0);
    }

    public final String invoke() {
        String startSearchForLocalPairingPeers = Statusgo.startSearchForLocalPairingPeers();
        Intrinsics.checkNotNullExpressionValue(startSearchForLocalPairingPeers, "startSearchForLocalPairingPeers(...)");
        return startSearchForLocalPairingPeers;
    }
}
