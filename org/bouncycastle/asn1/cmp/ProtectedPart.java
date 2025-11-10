// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIHeader, PKIBody

public class ProtectedPart extends ASN1Encodable
{

    private ProtectedPart(ASN1Sequence asn1sequence)
    {
        header = PKIHeader.getInstance(asn1sequence.getObjectAt(0));
        body = PKIBody.getInstance(asn1sequence.getObjectAt(1));
    }

    public static ProtectedPart getInstance(Object obj)
    {
        if(obj instanceof ProtectedPart)
            return (ProtectedPart)obj;
        if(obj instanceof ASN1Sequence)
            return new ProtectedPart((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public PKIHeader getHeader()
    {
        return header;
    }

    public PKIBody getBody()
    {
        return body;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(header);
        asn1encodablevector.add(body);
        return new DERSequence(asn1encodablevector);
    }

    private PKIHeader header;
    private PKIBody body;
}
