// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            ReasonFlags, DistributionPointName

public class IssuingDistributionPoint extends ASN1Encodable
{

    public static IssuingDistributionPoint getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static IssuingDistributionPoint getInstance(Object obj)
    {
        if(obj == null || (obj instanceof IssuingDistributionPoint))
            return (IssuingDistributionPoint)obj;
        if(obj instanceof ASN1Sequence)
            return new IssuingDistributionPoint((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public IssuingDistributionPoint(DistributionPointName distributionpointname, boolean flag, boolean flag1, ReasonFlags reasonflags, boolean flag2, boolean flag3)
    {
        distributionPoint = distributionpointname;
        indirectCRL = flag2;
        onlyContainsAttributeCerts = flag3;
        onlyContainsCACerts = flag1;
        onlyContainsUserCerts = flag;
        onlySomeReasons = reasonflags;
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(distributionpointname != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, distributionpointname));
        if(!flag)
            asn1encodablevector.add(new DERTaggedObject(false, 1, new DERBoolean(true)));
        if(!flag1)
            asn1encodablevector.add(new DERTaggedObject(false, 2, new DERBoolean(true)));
        if(reasonflags != null)
            asn1encodablevector.add(new DERTaggedObject(false, 3, reasonflags));
        if(!flag2)
            asn1encodablevector.add(new DERTaggedObject(false, 4, new DERBoolean(true)));
        if(!flag3)
            asn1encodablevector.add(new DERTaggedObject(false, 5, new DERBoolean(true)));
        seq = new DERSequence(asn1encodablevector);
    }

    public IssuingDistributionPoint(ASN1Sequence asn1sequence)
    {
        seq = asn1sequence;
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(i));
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                distributionPoint = DistributionPointName.getInstance(asn1taggedobject, true);
                break;

            case 1: // '\001'
                onlyContainsUserCerts = DERBoolean.getInstance(asn1taggedobject, false).isTrue();
                break;

            case 2: // '\002'
                onlyContainsCACerts = DERBoolean.getInstance(asn1taggedobject, false).isTrue();
                break;

            case 3: // '\003'
                onlySomeReasons = new ReasonFlags(ReasonFlags.getInstance(asn1taggedobject, false));
                break;

            case 4: // '\004'
                indirectCRL = DERBoolean.getInstance(asn1taggedobject, false).isTrue();
                break;

            case 5: // '\005'
                onlyContainsAttributeCerts = DERBoolean.getInstance(asn1taggedobject, false).isTrue();
                break;

            default:
                throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
            }
        }

    }

    public boolean onlyContainsUserCerts()
    {
        return onlyContainsUserCerts;
    }

    public boolean onlyContainsCACerts()
    {
        return onlyContainsCACerts;
    }

    public boolean isIndirectCRL()
    {
        return indirectCRL;
    }

    public boolean onlyContainsAttributeCerts()
    {
        return onlyContainsAttributeCerts;
    }

    public DistributionPointName getDistributionPoint()
    {
        return distributionPoint;
    }

    public ReasonFlags getOnlySomeReasons()
    {
        return onlySomeReasons;
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    public String toString()
    {
        String s = System.getProperty("line.separator");
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("IssuingDistributionPoint: [");
        stringbuffer.append(s);
        if(distributionPoint != null)
            appendObject(stringbuffer, s, "distributionPoint", distributionPoint.toString());
        if(onlyContainsUserCerts)
            appendObject(stringbuffer, s, "onlyContainsUserCerts", booleanToString(onlyContainsUserCerts));
        if(onlyContainsCACerts)
            appendObject(stringbuffer, s, "onlyContainsCACerts", booleanToString(onlyContainsCACerts));
        if(onlySomeReasons != null)
            appendObject(stringbuffer, s, "onlySomeReasons", onlySomeReasons.toString());
        if(onlyContainsAttributeCerts)
            appendObject(stringbuffer, s, "onlyContainsAttributeCerts", booleanToString(onlyContainsAttributeCerts));
        if(indirectCRL)
            appendObject(stringbuffer, s, "indirectCRL", booleanToString(indirectCRL));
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

    private String booleanToString(boolean flag)
    {
        return flag ? "true" : "false";
    }

    private DistributionPointName distributionPoint;
    private boolean onlyContainsUserCerts;
    private boolean onlyContainsCACerts;
    private ReasonFlags onlySomeReasons;
    private boolean indirectCRL;
    private boolean onlyContainsAttributeCerts;
    private ASN1Sequence seq;
}
