// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            DisplayText, NoticeReference

public class UserNotice extends ASN1Encodable
{

    public UserNotice(NoticeReference noticereference, DisplayText displaytext)
    {
        noticeRef = noticereference;
        explicitText = displaytext;
    }

    public UserNotice(NoticeReference noticereference, String s)
    {
        noticeRef = noticereference;
        explicitText = new DisplayText(s);
    }

    public UserNotice(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() == 2)
        {
            noticeRef = NoticeReference.getInstance(asn1sequence.getObjectAt(0));
            explicitText = DisplayText.getInstance(asn1sequence.getObjectAt(1));
        } else
        if(asn1sequence.size() == 1)
        {
            if(asn1sequence.getObjectAt(0).getDERObject() instanceof ASN1Sequence)
                noticeRef = NoticeReference.getInstance(asn1sequence.getObjectAt(0));
            else
                explicitText = DisplayText.getInstance(asn1sequence.getObjectAt(0));
        } else
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        }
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
