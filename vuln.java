import java.nio.charset.StandardCharsets;
import javax.crypto.spec.GCMParameterSpec;

final class MergeGateDemo {
    static GCMParameterSpec demoParameters() {
        return new GCMParameterSpec(
            128, "demo-nonce12".getBytes(StandardCharsets.UTF_8)
        );
    }
}
