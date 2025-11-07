package helpers;

import com.codeborne.selenide.Selenide;
import org.testng.Assert;

import java.util.List;

import static com.codeborne.selenide.Selenide.executeJavaScript;

public class NetworkHelper {

    public static void enableNetworkLogging() {
        executeJavaScript(
                "if (!window._capturedRequests) {" +
                        "  window._capturedRequests = [];" +
                        "  const origFetch = window.fetch;" +
                        "  window.fetch = async function(...args) {" +
                        "    window._capturedRequests.push(args[0]);" +
                        "    return origFetch.apply(this, args);" +
                        "  };" +
                        "  const origXhrOpen = XMLHttpRequest.prototype.open;" +
                        "  XMLHttpRequest.prototype.open = function(method, url) {" +
                        "    window._capturedRequests.push(url);" +
                        "    return origXhrOpen.apply(this, arguments);" +
                        "  };" +
                        "}"
        );
    }

    /**
     Using search without this method is unstable, because page is not finished to load sometimes.
     It is large by structure, but easy to use, helpful and cross-browser,
     instead of Devtools-based solutions that only work with browsers supporting CDP.
     Tested in Chrome, Firefox and Safari
     */

    public static void waitForNetworkRequest(String urlPart, long timeoutMs) {
        enableNetworkLogging();
        long end = System.currentTimeMillis() + timeoutMs;
        boolean found = false;

        while (System.currentTimeMillis() < end) {
            Selenide.sleep(500);
            List<String> captured = executeJavaScript("return window._capturedRequests || [];");
            if (!captured.isEmpty()) {
//                System.out.println("Captured network requests:");
                captured.forEach(req -> System.out.println("   → " + req));
            }
            if (captured.stream().anyMatch(r -> r.contains(urlPart))) {
                found = true;
                break;
            }
        }
        Assert.assertTrue(found, "No request containing '" + urlPart + "' was captured within timeout");
    }
}
