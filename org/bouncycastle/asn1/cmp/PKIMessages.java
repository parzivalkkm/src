// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIMessage

public class PKIMessages extends ASN1Encodable
{

    private PKIMessages(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static PKIMessages getInstance(Object obj)
    {
        if(obj instanceof PKIMessages)
            return (PKIMessages)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIMessages((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public PKIMessage[] toPKIMessageArray()
    {
        PKIMessage apkimessage[] = new PKIMessage[content.size()];
        for(int i = 0; i != apkimessage.length; i++)
            apkimessage[i] = PKIMessage.getInstance(content.getObjectAt(i));

        return apkimessage;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
