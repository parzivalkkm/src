// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            ContentInfo, CMSObjectIdentifiers, SignerInfo

public class SignedData extends ASN1Encodable
{

    public static SignedData getInstance(Object obj)
    {
        if(obj instanceof SignedData)
            return (SignedData)obj;
        if(obj instanceof ASN1Sequence)
            return new SignedData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public SignedData(ASN1Set asn1set, ContentInfo contentinfo, ASN1Set asn1set1, ASN1Set asn1set2, ASN1Set asn1set3)
    {
        version = calculateVersion(contentinfo.getContentType(), asn1set1, asn1set2, asn1set3);
        digestAlgorithms = asn1set;
        contentInfo = contentinfo;
        certificates = asn1set1;
        crls = asn1set2;
        signerInfos = asn1set3;
        crlsBer = asn1set2 instanceof BERSet;
        certsBer = asn1set1 instanceof BERSet;
    }

    private DERInteger calculateVersion(DERObjectIdentifier derobjectidentifier, ASN1Set asn1set, ASN1Set asn1set1, ASN1Set asn1set2)
    {
        boolean flag = false;
        boolean flag1 = false;
        boolean flag2 = false;
        boolean flag3 = false;
        if(asn1set != null)
        {
            Enumeration enumeration = asn1set.getObjects();
            do
            {
                if(!enumeration.hasMoreElements())
                    break;
                Object obj = enumeration.nextElement();
                if(obj instanceof ASN1TaggedObject)
                {
                    ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)obj;
                    if(asn1taggedobject.getTagNo() == 1)
                        flag2 = true;
                    else
                    if(asn1taggedobject.getTagNo() == 2)
                        flag3 = true;
                    else
                    if(asn1taggedobject.getTagNo() == 3)
                        flag = true;
                }
            } while(true);
        }
        if(flag)
            return new DERInteger(5);
        if(asn1set1 != null)
        {
            Enumeration enumeration1 = asn1set1.getObjects();
            do
            {
                if(!enumeration1.hasMoreElements())
                    break;
                Object obj1 = enumeration1.nextElement();
                if(obj1 instanceof ASN1TaggedObject)
                    flag1 = true;
            } while(true);
        }
        if(flag1)
            return new DERInteger(5);
        if(flag3)
            return new DERInteger(4);
        if(flag2)
            return new DERInteger(3);
        if(derobjectidentifier.equals(CMSObjectIdentifiers.data))
        {
            if(checkForVersion3(asn1set2))
                return new DERInteger(3);
            else
                return new DERInteger(1);
        } else
        {
            return new DERInteger(3);
        }
    }

    private boolean checkForVersion3(ASN1Set asn1set)
    {
        for(Enumeration enumeration = asn1set.getObjects(); enumeration.hasMoreElements();)
        {
            SignerInfo signerinfo = SignerInfo.getInstance(enumeration.nextElement());
            if(signerinfo.getVersion().getValue().intValue() == 3)
                return true;
        }

        return false;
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
                if(derobject instanceof ASN1TaggedObject)
                {
                    ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)derobject;
                    switch(asn1taggedobject.getTagNo())
                    {
                    case 0: // '\0'
                        certsBer = asn1taggedobject instanceof BERTaggedObject;
                        certificates = ASN1Set.getInstance(asn1taggedobject, false);
                        break;

                    case 1: // '\001'
                        crlsBer = asn1taggedobject instanceof BERTaggedObject;
                        crls = ASN1Set.getInstance(asn1taggedobject, false);
                        break;

                    default:
                        throw new IllegalArgumentException("unknown tag value " + asn1taggedobject.getTagNo());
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

    public ContentInfo getEncapContentInfo()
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
            if(certsBer)
                asn1encodablevector.add(new BERTaggedObject(false, 0, certificates));
            else
                asn1encodablevector.add(new DERTaggedObject(false, 0, certificates));
        if(crls != null)
            if(crlsBer)
                asn1encodablevector.add(new BERTaggedObject(false, 1, crls));
            else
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
    private boolean certsBer;
    private boolean crlsBer;
}
