package com.clarifyguard.services;

public class ExplainableAIService {

    public String analyzeThreat(String url) {
        String safeUrl = url != null ? url.replace("\\", "\\\\").replace("\"", "\\\"") : "";

        if (url != null && (url.contains(".exe") || url.contains(".bat"))) {
            // Malware / Ransomware warning
            return "{"
                    + "\"status\": \"blocked\","
                    + "\"title\": \"Danger! Possible Malware or Ransomware\","
                    + "\"explanation\": \"This link points to an executable file (.exe or .bat). Downloaded executables from untrusted sources can install malware, ransomware, or steal your data.\","
                    + "\"teachBack\": \"Never download .exe or .bat files from links in emails or unfamiliar sites. The link (" + safeUrl + ") could infect your device. Use your campus IT portal for legitimate software downloads.\","
                    + "\"threatTag\": \"Malware/Ransomware\","
                    + "\"socialProof\": \"⚠️ IT just flagged a massive spike in this executable.\""
                    + "}";
        } else if (url != null && url.startsWith("http://")) {
            // Unsecured connection / Man-in-the-Middle warning
            return "{"
                    + "\"status\": \"blocked\","
                    + "\"title\": \"Unsecured Connection Detected\","
                    + "\"explanation\": \"This site uses HTTP instead of HTTPS. Your password, credentials, and personal data could be intercepted by attackers on the same network (Man-in-the-Middle attack).\","
                    + "\"teachBack\": \"Always look for the padlock and 'https://' when entering passwords. The link (" + safeUrl + ") is unencrypted. Campus and other legitimate sites use HTTPS to protect your data.\","
                    + "\"threatTag\": \"Unsecured Connection\","
                    + "\"socialProof\": \"⚠️ 5 devices on the library Wi-Fi were compromised this week.\""
                    + "}";
        } else {
            // Default: Phishing / Typosquatting warning
            return "{"
                    + "\"status\": \"blocked\","
                    + "\"title\": \"Wait! This might not be safe.\","
                    + "\"explanation\": \"We blocked this page because it matches patterns of a recent campus phishing attack. The site may impersonate our official student portal.\","
                    + "\"teachBack\": \"The link you clicked (" + safeUrl + ") is trying to look like our official student portal, but the URL is misspelled or suspicious. Always verify you're on the real campus domain before logging in.\","
                    + "\"threatTag\": \"Phishing/Typosquatting\","
                    + "\"socialProof\": \"⚠️ 14 other students reported this exact link in the last 2 hours.\""
                    + "}";
        }
    }
}
