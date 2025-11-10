// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            DisplayText

public class NoticeReference extends ASN1Encodable
{

    public NoticeReference(String s, Vector vector)
    {
        organization = new DisplayText(s);
        Object obj = vector.elementAt(0);
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(obj instanceof Integer)
        {
            DERInteger derinteger;
            for(Enumeration enumeration = vector.elements(); enumeration.hasMoreElements(); asn1encodablevector.add(derinteger))
            {
                Integer integer = (Integer)enumeration.nextElement();
                derinteger = new DERInteger(integer.intValue());
            }

        }
        noticeNumbers = new DERSequence(asn1encodablevector);
    }

    public NoticeReference(String s, ASN1Sequence asn1sequence)
    {
        organization = new DisplayText(s);
        noticeNumbers = asn1sequence;
    }

    public NoticeReference(int i, String s, ASN1Sequence asn1sequence)
    {
        organization = new DisplayText(i, s);
        noticeNumbers = asn1sequence;
    }

    public NoticeReference(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            organization = DisplayText.getInstance(asn1sequence.getObjectAt(0));
            noticeNumbers = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public static NoticeReference getInstance(Object obj)
    {
        if(obj instanceof NoticeReference)
            return (NoticeReference)obj;
        if(obj instanceof ASN1Sequence)
            return new NoticeReference((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in getInstance.");
    }

    public DisplayText getOrganization()
    {
        return organization;
    }

    public ASN1Sequence getNoticeNumbers()
    {
        return noticeNumbers;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(organization);
        asn1encodablevector.add(noticeNumbers);
        return new DERSequence(asn1encodablevector);
    }

    private DisplayText organization;
    private ASN1Sequence noticeNumbers;
}
