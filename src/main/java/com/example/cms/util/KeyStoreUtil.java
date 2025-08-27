package com.example.cms.util;

import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;

public class KeyStoreUtil {

    private static KeyStore keyStore;
    private static String alias;
    private static String password;

    static {
        try {
            java.util.Properties props = ConfigUtil.load();
            String path = props.getProperty("keystore.path");
            password = props.getProperty("keystore.password");
            alias = props.getProperty("keystore.alias");

            keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(new FileInputStream(path), password.toCharArray());
        } catch (Exception e) {
            throw new RuntimeException("Failed to load keystore", e);
        }
    }

    public static PrivateKey getPrivateKey() throws Exception {
        return (PrivateKey) keyStore.getKey(alias, password.toCharArray());
    }

    public static X509Certificate getCertificate() throws Exception {
        return (X509Certificate) keyStore.getCertificate(alias);
    }

    public static X509Certificate[] getCertificateChain() throws Exception {
        return Arrays.copyOf(keyStore.getCertificateChain(alias), keyStore.getCertificateChain(alias).length, X509Certificate[].class);
    }
}
