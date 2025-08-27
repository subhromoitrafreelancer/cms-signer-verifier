package com.example.cms.service;

import com.example.cms.util.KeyStoreUtil;
import org.bouncycastle.cms.*;
import org.bouncycastle.cert.jcajce.JcaCertStore;
import org.bouncycastle.cms.jcajce.JcaSignerInfoGeneratorBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.*;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Base64;

public class SignService {

    public static String signJson(String jsonPayload) throws Exception {
        PrivateKey privateKey = KeyStoreUtil.getPrivateKey();
        X509Certificate cert = KeyStoreUtil.getCertificate();

        // Prepare signer
        ContentSigner signer = new JcaContentSignerBuilder("SHA256withRSA").build(privateKey);
        CMSSignedDataGenerator generator = new CMSSignedDataGenerator();
        generator.addSignerInfoGenerator(new JcaSignerInfoGeneratorBuilder(
                new org.bouncycastle.operator.jcajce.JcaDigestCalculatorProviderBuilder().build())
                .build(signer, cert));

        generator.addCertificates(new JcaCertStore(Collections.singletonList(cert)));

        // Embed JSON payload inside CMS
        CMSProcessableByteArray content = new CMSProcessableByteArray(jsonPayload.getBytes());
        CMSSignedData signedData = generator.generate(content, true);

        return Base64.getEncoder().encodeToString(signedData.getEncoded());
    }
}
