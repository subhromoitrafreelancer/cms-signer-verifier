package com.example.cms.service;

import org.bouncycastle.cms.*;
import org.bouncycastle.cms.jcajce.JcaSimpleSignerInfoVerifierBuilder;
import org.bouncycastle.util.Store;
import org.bouncycastle.cert.X509CertificateHolder;
import org.json.JSONObject;

import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;

public class VerifyService {

    public static JSONObject verifyCms(String base64Cms) throws Exception {
        byte[] cmsBytes = Base64.getDecoder().decode(base64Cms);
        CMSSignedData signedData = new CMSSignedData(cmsBytes);

        JSONObject result = new JSONObject();

        // Extract content
        byte[] content = (byte[]) signedData.getSignedContent().getContent();
        result.put("payload", new String(content));

        // Extract certificates
        Store<X509CertificateHolder> certStore = signedData.getCertificates();
        Collection<X509CertificateHolder> certs = certStore.getMatches(null);

        JSONObject certInfo = new JSONObject();
        for (X509CertificateHolder holder : certs) {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            X509Certificate cert = (X509Certificate) cf.generateCertificate(new java.io.ByteArrayInputStream(holder.getEncoded()));
            certInfo.put("subject", cert.getSubjectX500Principal().toString());
            certInfo.put("issuer", cert.getIssuerX500Principal().toString());
            certInfo.put("validFrom", cert.getNotBefore().toString());
            certInfo.put("validTo", cert.getNotAfter().toString());
            break; // only first for demo
        }
        result.put("certificate", certInfo);

        // Verify signatures
        SignerInformationStore signers = signedData.getSignerInfos();
        Iterator<SignerInformation> it = signers.getSigners().iterator();
        if (it.hasNext()) {
            SignerInformation signer = it.next();
            X509CertificateHolder certHolder = certs.iterator().next();
            result.put("signatureValid", signer.verify(new JcaSimpleSignerInfoVerifierBuilder().build(certHolder)));
        }

        return result;
    }
}
