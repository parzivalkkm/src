// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            ContentInfo

public class CompressedData extends ASN1Encodable
{

    public CompressedData(AlgorithmIdentifier algorithmidentifier, ContentInfo contentinfo)
    {
        version = new DERInteger(0);
        compressionAlgorithm = algorithmidentifier;
        encapContentInfo = contentinfo;
    }

    public CompressedData(ASN1Sequence asn1sequence)
    {
        version = (DERInteger)asn1sequence.getObjectAt(0);
        compressionAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1));
        encapContentInfo = ContentInfo.getInstance(asn1sequence.getObjectAt(2));
    }

    public static CompressedData getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static CompressedData getInstance(Object obj)
    {
        if(obj == null || (obj instanceof CompressedData))
            return (CompressedData)obj;
        if(obj instanceof ASN1Sequence)
            return new CompressedData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid CompressedData: " + obj.getClass().getName());
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public AlgorithmIdentifier getCompressionAlgorithmIdentifier()
    {
        return compressionAlgorithm;
    }

    public ContentInfo getEncapContentInfo()
    {
        return encapContentInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(compressionAlgorithm);
        asn1encodablevector.add(encapContentInfo);
        return new BERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private AlgorithmIdentifier compressionAlgorithm;
    private ContentInfo encapContentInfo;
}
