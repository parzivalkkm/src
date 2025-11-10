// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            SinglePubInfo

public class PKIPublicationInfo extends ASN1Encodable
{

    private PKIPublicationInfo(ASN1Sequence asn1sequence)
    {
        action = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        pubInfos = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
    }

    public static PKIPublicationInfo getInstance(Object obj)
    {
        if(obj instanceof PKIPublicationInfo)
            return (PKIPublicationInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIPublicationInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger getAction()
    {
        return action;
    }

    public SinglePubInfo[] getPubInfos()
    {
        if(pubInfos == null)
            return null;
        SinglePubInfo asinglepubinfo[] = new SinglePubInfo[pubInfos.size()];
        for(int i = 0; i != asinglepubinfo.length; i++)
            asinglepubinfo[i] = SinglePubInfo.getInstance(pubInfos.getObjectAt(i));

        return asinglepubinfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(action);
        asn1encodablevector.add(pubInfos);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger action;
    private ASN1Sequence pubInfos;
}
