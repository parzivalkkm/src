// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CMPCertificate

public class CAKeyUpdAnnContent extends ASN1Encodable
{

    private CAKeyUpdAnnContent(ASN1Sequence asn1sequence)
    {
        oldWithNew = CMPCertificate.getInstance(asn1sequence.getObjectAt(0));
        newWithOld = CMPCertificate.getInstance(asn1sequence.getObjectAt(1));
        newWithNew = CMPCertificate.getInstance(asn1sequence.getObjectAt(2));
    }

    public static CAKeyUpdAnnContent getInstance(Object obj)
    {
        if(obj instanceof CAKeyUpdAnnContent)
            return (CAKeyUpdAnnContent)obj;
        if(obj instanceof ASN1Sequence)
            return new CAKeyUpdAnnContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CMPCertificate getOldWithNew()
    {
        return oldWithNew;
    }

    public CMPCertificate getNewWithOld()
    {
        return newWithOld;
    }

    public CMPCertificate getNewWithNew()
    {
        return newWithNew;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(oldWithNew);
        asn1encodablevector.add(newWithOld);
        asn1encodablevector.add(newWithNew);
        return new DERSequence(asn1encodablevector);
    }

    private CMPCertificate oldWithNew;
    private CMPCertificate newWithOld;
    private CMPCertificate newWithNew;
}
