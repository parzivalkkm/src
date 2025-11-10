// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.icao;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.icao:
//            DataGroupHash, ICAOObjectIdentifiers

public class LDSSecurityObject extends ASN1Encodable
    implements ICAOObjectIdentifiers
{

    public static LDSSecurityObject getInstance(Object obj)
    {
        if(obj == null || (obj instanceof LDSSecurityObject))
            return (LDSSecurityObject)obj;
        if(obj instanceof ASN1Sequence)
            return new LDSSecurityObject(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public LDSSecurityObject(ASN1Sequence asn1sequence)
    {
        version = new DERInteger(0);
        if(asn1sequence == null || asn1sequence.size() == 0)
            throw new IllegalArgumentException("null or empty sequence passed.");
        Enumeration enumeration = asn1sequence.getObjects();
        version = DERInteger.getInstance(enumeration.nextElement());
        digestAlgorithmIdentifier = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        ASN1Sequence asn1sequence1 = ASN1Sequence.getInstance(enumeration.nextElement());
        checkDatagroupHashSeqSize(asn1sequence1.size());
        datagroupHash = new DataGroupHash[asn1sequence1.size()];
        for(int i = 0; i < asn1sequence1.size(); i++)
            datagroupHash[i] = DataGroupHash.getInstance(asn1sequence1.getObjectAt(i));

    }

    public LDSSecurityObject(AlgorithmIdentifier algorithmidentifier, DataGroupHash adatagrouphash[])
    {
        version = new DERInteger(0);
        digestAlgorithmIdentifier = algorithmidentifier;
        datagroupHash = adatagrouphash;
        checkDatagroupHashSeqSize(adatagrouphash.length);
    }

    private void checkDatagroupHashSeqSize(int i)
    {
        if(i < 2 || i > 16)
            throw new IllegalArgumentException("wrong size in DataGroupHashValues : not in (2..16)");
        else
            return;
    }

    public AlgorithmIdentifier getDigestAlgorithmIdentifier()
    {
        return digestAlgorithmIdentifier;
    }

    public DataGroupHash[] getDatagroupHash()
    {
        return datagroupHash;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(digestAlgorithmIdentifier);
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        for(int i = 0; i < datagroupHash.length; i++)
            asn1encodablevector1.add(datagroupHash[i]);

        asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        return new DERSequence(asn1encodablevector);
    }

    public static final int ub_DataGroups = 16;
    DERInteger version;
    AlgorithmIdentifier digestAlgorithmIdentifier;
    DataGroupHash datagroupHash[];
}
