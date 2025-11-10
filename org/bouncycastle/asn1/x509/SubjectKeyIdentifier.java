// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            SubjectPublicKeyInfo, X509Extension

public class SubjectKeyIdentifier extends ASN1Encodable
{

    public static SubjectKeyIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1OctetString.getInstance(asn1taggedobject, flag));
    }

    public static SubjectKeyIdentifier getInstance(Object obj)
    {
        if(obj instanceof SubjectKeyIdentifier)
            return (SubjectKeyIdentifier)obj;
        if(obj instanceof SubjectPublicKeyInfo)
            return new SubjectKeyIdentifier((SubjectPublicKeyInfo)obj);
        if(obj instanceof ASN1OctetString)
            return new SubjectKeyIdentifier((ASN1OctetString)obj);
        if(obj instanceof X509Extension)
            return getInstance(X509Extension.convertValueToObject((X509Extension)obj));
        else
            throw new IllegalArgumentException("Invalid SubjectKeyIdentifier: " + obj.getClass().getName());
    }

    public SubjectKeyIdentifier(byte abyte0[])
    {
        keyidentifier = abyte0;
    }

    public SubjectKeyIdentifier(ASN1OctetString asn1octetstring)
    {
        keyidentifier = asn1octetstring.getOctets();
    }

    public SubjectKeyIdentifier(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        SHA1Digest sha1digest = new SHA1Digest();
        byte abyte0[] = new byte[sha1digest.getDigestSize()];
        byte abyte1[] = subjectpublickeyinfo.getPublicKeyData().getBytes();
        sha1digest.update(abyte1, 0, abyte1.length);
        sha1digest.doFinal(abyte0, 0);
        keyidentifier = abyte0;
    }

    public byte[] getKeyIdentifier()
    {
        return keyidentifier;
    }

    public DERObject toASN1Object()
    {
        return new DEROctetString(keyidentifier);
    }

    private byte keyidentifier[];
}
