// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            PKCSObjectIdentifiers, ContentInfo

public class SignedData extends ASN1Encodable
    implements PKCSObjectIdentifiers
{

    public static SignedData getInstance(Object obj)
    {
        if(obj instanceof SignedData)
            return (SignedData)obj;
        if(obj instanceof ASN1Sequence)
            return new SignedData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj);
    }

    public SignedData(DERInteger derinteger, ASN1Set asn1set, ContentInfo contentinfo, ASN1Set asn1set1, ASN1Set asn1set2, ASN1Set asn1set3)
    {
        version = derinteger;
        digestAlgorithms = asn1set;
        contentInfo = contentinfo;
        certificates = asn1set1;
        crls = asn1set2;
        signerInfos = asn1set3;
    }

    public SignedData(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        version = (DERInteger)enumeration.nextElement();
        digestAlgorithms = (ASN1Set)enumeration.nextElement();
        contentInfo = ContentInfo.getInstance(enumeration.nextElement());
        do
        {
            while(enumeration.hasMoreElements()) 
            {
                DERObject derobject = (DERObject)enumeration.nextElement();
                if(derobject instanceof DERTaggedObject)
                {
                    DERTaggedObject dertaggedobject = (DERTaggedObject)derobject;
                    switch(dertaggedobject.getTagNo())
                    {
                    case 0: // '\0'
                        certificates = ASN1Set.getInstance(dertaggedobject, false);
                        break;

                    case 1: // '\001'
                        crls = ASN1Set.getInstance(dertaggedobject, false);
                        break;

                    default:
                        throw new IllegalArgumentException("unknown tag value " + dertaggedobject.getTagNo());
                    }
                } else
                {
                    signerInfos = (ASN1Set)derobject;
                }
            }
            return;
        } while(true);
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public ASN1Set getDigestAlgorithms()
    {
        return digestAlgorithms;
    }

    public ContentInfo getContentInfo()
    {
        return contentInfo;
    }

    public ASN1Set getCertificates()
    {
        return certificates;
    }

    public ASN1Set getCRLs()
    {
        return crls;
    }

    public ASN1Set getSignerInfos()
    {
        return signerInfos;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(digestAlgorithms);
        asn1encodablevector.add(contentInfo);
        if(certificates != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, certificates));
        if(crls != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, crls));
        asn1encodablevector.add(signerInfos);
        return new BERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private ASN1Set digestAlgorithms;
    private ContentInfo contentInfo;
    private ASN1Set certificates;
    private ASN1Set crls;
    private ASN1Set signerInfos;
}
