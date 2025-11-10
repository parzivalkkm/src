// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CertStatus

public class CertConfirmContent extends ASN1Encodable
{

    private CertConfirmContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static CertConfirmContent getInstance(Object obj)
    {
        if(obj instanceof CertConfirmContent)
            return (CertConfirmContent)obj;
        if(obj instanceof ASN1Sequence)
            return new CertConfirmContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertStatus[] toCertStatusArray()
    {
        CertStatus acertstatus[] = new CertStatus[content.size()];
        for(int i = 0; i != acertstatus.length; i++)
            acertstatus[i] = CertStatus.getInstance(content.getObjectAt(i));

        return acertstatus;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
