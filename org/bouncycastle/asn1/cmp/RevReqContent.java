// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            RevDetails

public class RevReqContent extends ASN1Encodable
{

    private RevReqContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static RevReqContent getInstance(Object obj)
    {
        if(obj instanceof RevReqContent)
            return (RevReqContent)obj;
        if(obj instanceof ASN1Sequence)
            return new RevReqContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public RevDetails[] toRevDetailsArray()
    {
        RevDetails arevdetails[] = new RevDetails[content.size()];
        for(int i = 0; i != arevdetails.length; i++)
            arevdetails[i] = RevDetails.getInstance(content.getObjectAt(i));

        return arevdetails;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
