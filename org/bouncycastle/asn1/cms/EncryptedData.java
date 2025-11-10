// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            EncryptedContentInfo

public class EncryptedData extends ASN1Encodable
{

    public static EncryptedData getInstance(Object obj)
    {
        if(obj instanceof EncryptedData)
            return (EncryptedData)obj;
        if(obj instanceof ASN1Sequence)
            return new EncryptedData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid EncryptedData: " + obj.getClass().getName());
    }

    public EncryptedData(EncryptedContentInfo encryptedcontentinfo)
    {
        this(encryptedcontentinfo, null);
    }

    public EncryptedData(EncryptedContentInfo encryptedcontentinfo, ASN1Set asn1set)
    {
        version = new DERInteger(asn1set != null ? 2 : 0);
        encryptedContentInfo = encryptedcontentinfo;
        unprotectedAttrs = asn1set;
    }

    private EncryptedData(ASN1Sequence asn1sequence)
    {
        version = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        encryptedContentInfo = EncryptedContentInfo.getInstance(asn1sequence.getObjectAt(1));
        if(asn1sequence.size() == 3)
            unprotectedAttrs = ASN1Set.getInstance(asn1sequence.getObjectAt(2));
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public EncryptedContentInfo getEncryptedContentInfo()
    {
        return encryptedContentInfo;
    }

    public ASN1Set getUnprotectedAttrs()
    {
        return unprotectedAttrs;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(encryptedContentInfo);
        if(unprotectedAttrs != null)
            asn1encodablevector.add(new BERTaggedObject(false, 1, unprotectedAttrs));
        return new BERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private EncryptedContentInfo encryptedContentInfo;
    private ASN1Set unprotectedAttrs;
}
