// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;

import java.io.*;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.X509CertificateStructure;

// Referenced classes of package org.bouncycastle.crypto.tls:
//            TlsUtils

public class Certificate
{

    protected static Certificate parse(InputStream inputstream)
        throws IOException
    {
        int i = TlsUtils.readUint24(inputstream);
        Vector vector = new Vector();
        while(i > 0) 
        {
            int j = TlsUtils.readUint24(inputstream);
            i -= 3 + j;
            byte abyte0[] = new byte[j];
            TlsUtils.readFully(abyte0, inputstream);
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
            org.bouncycastle.asn1.DERObject derobject = asn1inputstream.readObject();
            vector.addElement(X509CertificateStructure.getInstance(derobject));
            if(bytearrayinputstream.available() > 0)
                throw new IllegalArgumentException("Sorry, there is garbage data left after the certificate");
        }
        X509CertificateStructure ax509certificatestructure[] = new X509CertificateStructure[vector.size()];
        for(int k = 0; k < vector.size(); k++)
            ax509certificatestructure[k] = (X509CertificateStructure)vector.elementAt(k);

        return new Certificate(ax509certificatestructure);
    }

    private Certificate(X509CertificateStructure ax509certificatestructure[])
    {
        certs = ax509certificatestructure;
    }

    public X509CertificateStructure[] getCerts()
    {
        X509CertificateStructure ax509certificatestructure[] = new X509CertificateStructure[certs.length];
        System.arraycopy(certs, 0, ax509certificatestructure, 0, certs.length);
        return ax509certificatestructure;
    }

    protected X509CertificateStructure certs[];
}
