// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x9:
//            KeySpecificInfo

public class OtherInfo extends ASN1Encodable
{

    public OtherInfo(KeySpecificInfo keyspecificinfo, ASN1OctetString asn1octetstring, ASN1OctetString asn1octetstring1)
    {
        keyInfo = keyspecificinfo;
        partyAInfo = asn1octetstring;
        suppPubInfo = asn1octetstring1;
    }

    public OtherInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        keyInfo = new KeySpecificInfo((ASN1Sequence)enumeration.nextElement());
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            DERTaggedObject dertaggedobject = (DERTaggedObject)enumeration.nextElement();
            if(dertaggedobject.getTagNo() == 0)
                partyAInfo = (ASN1OctetString)dertaggedobject.getObject();
            else
            if(dertaggedobject.getTagNo() == 2)
                suppPubInfo = (ASN1OctetString)dertaggedobject.getObject();
        } while(true);
    }

    public KeySpecificInfo getKeyInfo()
    {
        return keyInfo;
    }

    public ASN1OctetString getPartyAInfo()
    {
        return partyAInfo;
    }

    public ASN1OctetString getSuppPubInfo()
    {
        return suppPubInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(keyInfo);
        if(partyAInfo != null)
            asn1encodablevector.add(new DERTaggedObject(0, partyAInfo));
        asn1encodablevector.add(new DERTaggedObject(2, suppPubInfo));
        return new DERSequence(asn1encodablevector);
    }

    private KeySpecificInfo keyInfo;
    private ASN1OctetString partyAInfo;
    private ASN1OctetString suppPubInfo;
}
