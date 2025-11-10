// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            Challenge

public class POPODecKeyChallContent extends ASN1Encodable
{

    private POPODecKeyChallContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static POPODecKeyChallContent getInstance(Object obj)
    {
        if(obj instanceof POPODecKeyChallContent)
            return (POPODecKeyChallContent)obj;
        if(obj instanceof ASN1Sequence)
            return new POPODecKeyChallContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public Challenge[] toChallengeArray()
    {
        Challenge achallenge[] = new Challenge[content.size()];
        for(int i = 0; i != achallenge.length; i++)
            achallenge[i] = Challenge.getInstance(content.getObjectAt(i));

        return achallenge;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
