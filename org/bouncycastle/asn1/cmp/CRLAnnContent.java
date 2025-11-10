// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.CertificateList;

public class CRLAnnContent extends ASN1Encodable
{

    private CRLAnnContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static CRLAnnContent getInstance(Object obj)
    {
        if(obj instanceof CRLAnnContent)
            return (CRLAnnContent)obj;
        if(obj instanceof ASN1Sequence)
            return new CRLAnnContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertificateList[] toCertificateListArray()
    {
        CertificateList acertificatelist[] = new CertificateList[content.size()];
        for(int i = 0; i != acertificatelist.length; i++)
            acertificatelist[i] = CertificateList.getInstance(content.getObjectAt(i));

        return acertificatelist;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
