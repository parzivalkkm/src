// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.tsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.cms.ContentInfo;

public class TimeStampResp extends ASN1Encodable
{

    public static TimeStampResp getInstance(Object obj)
    {
        if(obj == null || (obj instanceof TimeStampResp))
            return (TimeStampResp)obj;
        if(obj instanceof ASN1Sequence)
            return new TimeStampResp((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'TimeStampResp' factory : " + obj.getClass().getName() + ".");
    }

    public TimeStampResp(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        pkiStatusInfo = PKIStatusInfo.getInstance(enumeration.nextElement());
        if(enumeration.hasMoreElements())
            timeStampToken = ContentInfo.getInstance(enumeration.nextElement());
    }

    public TimeStampResp(PKIStatusInfo pkistatusinfo, ContentInfo contentinfo)
    {
        pkiStatusInfo = pkistatusinfo;
        timeStampToken = contentinfo;
    }

    public PKIStatusInfo getStatus()
    {
        return pkiStatusInfo;
    }

    public ContentInfo getTimeStampToken()
    {
        return timeStampToken;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(pkiStatusInfo);
        if(timeStampToken != null)
            asn1encodablevector.add(timeStampToken);
        return new DERSequence(asn1encodablevector);
    }

    PKIStatusInfo pkiStatusInfo;
    ContentInfo timeStampToken;
}
