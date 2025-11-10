// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            RecipientInfo, OriginatorInfo, EncryptedContentInfo

public class EnvelopedData extends ASN1Encodable
{

    public EnvelopedData(OriginatorInfo originatorinfo, ASN1Set asn1set, EncryptedContentInfo encryptedcontentinfo, ASN1Set asn1set1)
    {
label0:
        {
            super();
            if(originatorinfo != null || asn1set1 != null)
            {
                version = new DERInteger(2);
                break label0;
            }
            version = new DERInteger(0);
            Enumeration enumeration = asn1set.getObjects();
            RecipientInfo recipientinfo;
            do
            {
                if(!enumeration.hasMoreElements())
                    break label0;
                recipientinfo = RecipientInfo.getInstance(enumeration.nextElement());
            } while(recipientinfo.getVersion().equals(version));
            version = new DERInteger(2);
        }
        originatorInfo = originatorinfo;
        recipientInfos = asn1set;
        encryptedContentInfo = encryptedcontentinfo;
        unprotectedAttrs = asn1set1;
    }

    public EnvelopedData(ASN1Sequence asn1sequence)
    {
        int i = 0;
        version = (DERInteger)asn1sequence.getObjectAt(i++);
        org.bouncycastle.asn1.DEREncodable derencodable = asn1sequence.getObjectAt(i++);
        if(derencodable instanceof ASN1TaggedObject)
        {
            originatorInfo = OriginatorInfo.getInstance((ASN1TaggedObject)derencodable, false);
            derencodable = asn1sequence.getObjectAt(i++);
        }
        recipientInfos = ASN1Set.getInstance(derencodable);
        encryptedContentInfo = EncryptedContentInfo.getInstance(asn1sequence.getObjectAt(i++));
        if(asn1sequence.size() > i)
            unprotectedAttrs = ASN1Set.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i), false);
    }

    public static EnvelopedData getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static EnvelopedData getInstance(Object obj)
    {
        if(obj == null || (obj instanceof EnvelopedData))
            return (EnvelopedData)obj;
        if(obj instanceof ASN1Sequence)
            return new EnvelopedData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid EnvelopedData: " + obj.getClass().getName());
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public OriginatorInfo getOriginatorInfo()
    {
        return originatorInfo;
    }

    public ASN1Set getRecipientInfos()
    {
        return recipientInfos;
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
        if(originatorInfo != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, originatorInfo));
        asn1encodablevector.add(recipientInfos);
        asn1encodablevector.add(encryptedContentInfo);
        if(unprotectedAttrs != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, unprotectedAttrs));
        return new BERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private OriginatorInfo originatorInfo;
    private ASN1Set recipientInfos;
    private EncryptedContentInfo encryptedContentInfo;
    private ASN1Set unprotectedAttrs;
}
