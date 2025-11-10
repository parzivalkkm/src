// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIFreeText, PKIFailureInfo

public class PKIStatusInfo extends ASN1Encodable
{

    public static PKIStatusInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static PKIStatusInfo getInstance(Object obj)
    {
        if(obj instanceof PKIStatusInfo)
            return (PKIStatusInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIStatusInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass());
    }

    public PKIStatusInfo(ASN1Sequence asn1sequence)
    {
        status = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        statusString = null;
        failInfo = null;
        if(asn1sequence.size() > 2)
        {
            statusString = PKIFreeText.getInstance(asn1sequence.getObjectAt(1));
            failInfo = DERBitString.getInstance(asn1sequence.getObjectAt(2));
        } else
        if(asn1sequence.size() > 1)
        {
            org.bouncycastle.asn1.DEREncodable derencodable = asn1sequence.getObjectAt(1);
            if(derencodable instanceof DERBitString)
                failInfo = DERBitString.getInstance(derencodable);
            else
                statusString = PKIFreeText.getInstance(derencodable);
        }
    }

    public PKIStatusInfo(int i)
    {
        status = new DERInteger(i);
    }

    public PKIStatusInfo(int i, PKIFreeText pkifreetext)
    {
        status = new DERInteger(i);
        statusString = pkifreetext;
    }

    public PKIStatusInfo(int i, PKIFreeText pkifreetext, PKIFailureInfo pkifailureinfo)
    {
        status = new DERInteger(i);
        statusString = pkifreetext;
        failInfo = pkifailureinfo;
    }

    public BigInteger getStatus()
    {
        return status.getValue();
    }

    public PKIFreeText getStatusString()
    {
        return statusString;
    }

    public DERBitString getFailInfo()
    {
        return failInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(status);
        if(statusString != null)
            asn1encodablevector.add(statusString);
        if(failInfo != null)
            asn1encodablevector.add(failInfo);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger status;
    PKIFreeText statusString;
    DERBitString failInfo;
}
