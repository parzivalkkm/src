// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIHeader, PKIBody

public class PKIMessage extends ASN1Encodable
{

    private PKIMessage(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        header = PKIHeader.getInstance(enumeration.nextElement());
        body = PKIBody.getInstance(enumeration.nextElement());
        while(enumeration.hasMoreElements()) 
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            if(asn1taggedobject.getTagNo() == 0)
                protection = DERBitString.getInstance(asn1taggedobject, true);
            else
                extraCerts = ASN1Sequence.getInstance(asn1taggedobject, true);
        }
    }

    public static PKIMessage getInstance(Object obj)
    {
        if(obj instanceof PKIMessage)
            return (PKIMessage)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIMessage((ASN1Sequence)obj);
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
        addOptional(asn1encodablevector, 0, protection);
        addOptional(asn1encodablevector, 1, extraCerts);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(true, i, asn1encodable));
    }

    private PKIHeader header;
    private PKIBody body;
    private DERBitString protection;
    private ASN1Sequence extraCerts;
}
