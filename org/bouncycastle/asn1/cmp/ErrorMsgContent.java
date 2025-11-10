// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIStatusInfo, PKIFreeText

public class ErrorMsgContent extends ASN1Encodable
{

    private ErrorMsgContent(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        pKIStatusInfo = PKIStatusInfo.getInstance(enumeration.nextElement());
        while(enumeration.hasMoreElements()) 
        {
            Object obj = enumeration.nextElement();
            if(obj instanceof DERInteger)
                errorCode = DERInteger.getInstance(obj);
            else
                errorDetails = PKIFreeText.getInstance(obj);
        }
    }

    public static ErrorMsgContent getInstance(Object obj)
    {
        if(obj instanceof ErrorMsgContent)
            return (ErrorMsgContent)obj;
        if(obj instanceof ASN1Sequence)
            return new ErrorMsgContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public PKIStatusInfo getPKIStatusInfo()
    {
        return pKIStatusInfo;
    }

    public DERInteger getErrorCode()
    {
        return errorCode;
    }

    public PKIFreeText getErrorDetails()
    {
        return errorDetails;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(pKIStatusInfo);
        addOptional(asn1encodablevector, errorCode);
        addOptional(asn1encodablevector, errorDetails);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(asn1encodable);
    }

    private PKIStatusInfo pKIStatusInfo;
    private DERInteger errorCode;
    private PKIFreeText errorDetails;
}
