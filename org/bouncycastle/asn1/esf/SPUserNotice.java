// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.DisplayText;
import org.bouncycastle.asn1.x509.NoticeReference;

public class SPUserNotice
{

    public static SPUserNotice getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SPUserNotice))
            return (SPUserNotice)obj;
        if(obj instanceof ASN1Sequence)
            return new SPUserNotice((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'SPUserNotice' factory : " + obj.getClass().getName() + ".");
    }

    public SPUserNotice(ASN1Sequence asn1sequence)
    {
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
        {
            DEREncodable derencodable = (DEREncodable)enumeration.nextElement();
            if(derencodable instanceof NoticeReference)
                noticeRef = NoticeReference.getInstance(derencodable);
            else
            if(derencodable instanceof DisplayText)
                explicitText = DisplayText.getInstance(derencodable);
            else
                throw new IllegalArgumentException("Invalid element in 'SPUserNotice'.");
        }

    }

    public SPUserNotice(NoticeReference noticereference, DisplayText displaytext)
    {
        noticeRef = noticereference;
        explicitText = displaytext;
    }

    public NoticeReference getNoticeRef()
    {
        return noticeRef;
    }

    public DisplayText getExplicitText()
    {
        return explicitText;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(noticeRef != null)
            asn1encodablevector.add(noticeRef);
        if(explicitText != null)
            asn1encodablevector.add(explicitText);
        return new DERSequence(asn1encodablevector);
    }

    private NoticeReference noticeRef;
    private DisplayText explicitText;
}
