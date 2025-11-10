// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            CertReqMsg

public class CertReqMessages extends ASN1Encodable
{

    private CertReqMessages(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static CertReqMessages getInstance(Object obj)
    {
        if(obj instanceof CertReqMessages)
            return (CertReqMessages)obj;
        if(obj instanceof ASN1Sequence)
            return new CertReqMessages((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertReqMsg[] toCertReqMsgArray()
    {
        CertReqMsg acertreqmsg[] = new CertReqMsg[content.size()];
        for(int i = 0; i != acertreqmsg.length; i++)
            acertreqmsg[i] = CertReqMsg.getInstance(content.getObjectAt(i));

        return acertreqmsg;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
