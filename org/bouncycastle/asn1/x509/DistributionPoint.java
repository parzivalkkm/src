// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            ReasonFlags, DistributionPointName, GeneralNames

public class DistributionPoint extends ASN1Encodable
{

    public static DistributionPoint getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static DistributionPoint getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DistributionPoint))
            return (DistributionPoint)obj;
        if(obj instanceof ASN1Sequence)
            return new DistributionPoint((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid DistributionPoint: " + obj.getClass().getName());
    }

    public DistributionPoint(ASN1Sequence asn1sequence)
    {
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(i));
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                distributionPoint = DistributionPointName.getInstance(asn1taggedobject, true);
                break;

            case 1: // '\001'
                reasons = new ReasonFlags(DERBitString.getInstance(asn1taggedobject, false));
                break;

            case 2: // '\002'
                cRLIssuer = GeneralNames.getInstance(asn1taggedobject, false);
                break;
            }
        }

    }

    public DistributionPoint(DistributionPointName distributionpointname, ReasonFlags reasonflags, GeneralNames generalnames)
    {
        distributionPoint = distributionpointname;
        reasons = reasonflags;
        cRLIssuer = generalnames;
    }

    public DistributionPointName getDistributionPoint()
    {
        return distributionPoint;
    }

    public ReasonFlags getReasons()
    {
        return reasons;
    }

    public GeneralNames getCRLIssuer()
    {
        return cRLIssuer;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(distributionPoint != null)
            asn1encodablevector.add(new DERTaggedObject(0, distributionPoint));
        if(reasons != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, reasons));
        if(cRLIssuer != null)
            asn1encodablevector.add(new DERTaggedObject(false, 2, cRLIssuer));
        return new DERSequence(asn1encodablevector);
    }

    public String toString()
    {
        String s = System.getProperty("line.separator");
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("DistributionPoint: [");
        stringbuffer.append(s);
        if(distributionPoint != null)
            appendObject(stringbuffer, s, "distributionPoint", distributionPoint.toString());
        if(reasons != null)
            appendObject(stringbuffer, s, "reasons", reasons.toString());
        if(cRLIssuer != null)
            appendObject(stringbuffer, s, "cRLIssuer", cRLIssuer.toString());
        stringbuffer.append("]");
        stringbuffer.append(s);
        return stringbuffer.toString();
    }

    private void appendObject(StringBuffer stringbuffer, String s, String s1, String s2)
    {
        String s3 = "    ";
        stringbuffer.append(s3);
        stringbuffer.append(s1);
        stringbuffer.append(":");
        stringbuffer.append(s);
        stringbuffer.append(s3);
        stringbuffer.append(s3);
        stringbuffer.append(s2);
        stringbuffer.append(s);
    }

    DistributionPointName distributionPoint;
    ReasonFlags reasons;
    GeneralNames cRLIssuer;
}
