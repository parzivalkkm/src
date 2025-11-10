// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIFreeText

public class PKIHeader extends ASN1Encodable
{

    private PKIHeader(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        pvno = DERInteger.getInstance(enumeration.nextElement());
        sender = GeneralName.getInstance(enumeration.nextElement());
        recipient = GeneralName.getInstance(enumeration.nextElement());
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                messageTime = DERGeneralizedTime.getInstance(asn1taggedobject, true);
                break;

            case 1: // '\001'
                protectionAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, true);
                break;

            case 2: // '\002'
                senderKID = ASN1OctetString.getInstance(asn1taggedobject, true);
                break;

            case 3: // '\003'
                recipKID = ASN1OctetString.getInstance(asn1taggedobject, true);
                break;

            case 4: // '\004'
                transactionID = ASN1OctetString.getInstance(asn1taggedobject, true);
                break;

            case 5: // '\005'
                senderNonce = ASN1OctetString.getInstance(asn1taggedobject, true);
                break;

            case 6: // '\006'
                recipNonce = ASN1OctetString.getInstance(asn1taggedobject, true);
                break;

            case 7: // '\007'
                freeText = PKIFreeText.getInstance(asn1taggedobject, true);
                break;

            case 8: // '\b'
                generalInfo = ASN1Sequence.getInstance(asn1taggedobject, true);
                break;

            default:
                throw new IllegalArgumentException("unknown tag number: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public static PKIHeader getInstance(Object obj)
    {
        if(obj instanceof PKIHeader)
            return (PKIHeader)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIHeader((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger getPvno()
    {
        return pvno;
    }

    public GeneralName getSender()
    {
        return sender;
    }

    public GeneralName getRecipient()
    {
        return recipient;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(pvno);
        asn1encodablevector.add(sender);
        asn1encodablevector.add(recipient);
        addOptional(asn1encodablevector, 0, messageTime);
        addOptional(asn1encodablevector, 1, protectionAlg);
        addOptional(asn1encodablevector, 2, senderKID);
        addOptional(asn1encodablevector, 3, recipKID);
        addOptional(asn1encodablevector, 4, transactionID);
        addOptional(asn1encodablevector, 5, senderNonce);
        addOptional(asn1encodablevector, 6, recipNonce);
        addOptional(asn1encodablevector, 7, freeText);
        addOptional(asn1encodablevector, 8, generalInfo);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(true, i, asn1encodable));
    }

    private DERInteger pvno;
    private GeneralName sender;
    private GeneralName recipient;
    private DERGeneralizedTime messageTime;
    private AlgorithmIdentifier protectionAlg;
    private ASN1OctetString senderKID;
    private ASN1OctetString recipKID;
    private ASN1OctetString transactionID;
    private ASN1OctetString senderNonce;
    private ASN1OctetString recipNonce;
    private PKIFreeText freeText;
    private ASN1Sequence generalInfo;
}
