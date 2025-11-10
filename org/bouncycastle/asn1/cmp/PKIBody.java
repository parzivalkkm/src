// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.CertReqMessages;
import org.bouncycastle.asn1.pkcs.CertificationRequest;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CertRepMessage, POPODecKeyChallContent, POPODecKeyRespContent, KeyRecRepContent, 
//            RevReqContent, RevRepContent, CAKeyUpdAnnContent, CMPCertificate, 
//            RevAnnContent, CRLAnnContent, PKIConfirmContent, PKIMessages, 
//            GenMsgContent, GenRepContent, ErrorMsgContent, CertConfirmContent, 
//            PollReqContent, PollRepContent

public class PKIBody extends ASN1Encodable
    implements ASN1Choice
{

    public static PKIBody getInstance(Object obj)
    {
        if(obj instanceof PKIBody)
            return (PKIBody)obj;
        if(obj instanceof ASN1TaggedObject)
            return new PKIBody((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    private PKIBody(ASN1TaggedObject asn1taggedobject)
    {
        tagNo = asn1taggedobject.getTagNo();
        switch(asn1taggedobject.getTagNo())
        {
        case 0: // '\0'
            body = CertReqMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 1: // '\001'
            body = CertRepMessage.getInstance(asn1taggedobject.getObject());
            break;

        case 2: // '\002'
            body = CertReqMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 3: // '\003'
            body = CertRepMessage.getInstance(asn1taggedobject.getObject());
            break;

        case 4: // '\004'
            body = CertificationRequest.getInstance(asn1taggedobject.getObject());
            break;

        case 5: // '\005'
            body = POPODecKeyChallContent.getInstance(asn1taggedobject.getObject());
            break;

        case 6: // '\006'
            body = POPODecKeyRespContent.getInstance(asn1taggedobject.getObject());
            break;

        case 7: // '\007'
            body = CertReqMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 8: // '\b'
            body = CertRepMessage.getInstance(asn1taggedobject.getObject());
            break;

        case 9: // '\t'
            body = CertReqMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 10: // '\n'
            body = KeyRecRepContent.getInstance(asn1taggedobject.getObject());
            break;

        case 11: // '\013'
            body = RevReqContent.getInstance(asn1taggedobject.getObject());
            break;

        case 12: // '\f'
            body = RevRepContent.getInstance(asn1taggedobject.getObject());
            break;

        case 13: // '\r'
            body = CertReqMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 14: // '\016'
            body = CertRepMessage.getInstance(asn1taggedobject.getObject());
            break;

        case 15: // '\017'
            body = CAKeyUpdAnnContent.getInstance(asn1taggedobject.getObject());
            break;

        case 16: // '\020'
            body = CMPCertificate.getInstance(asn1taggedobject.getObject());
            break;

        case 17: // '\021'
            body = RevAnnContent.getInstance(asn1taggedobject.getObject());
            break;

        case 18: // '\022'
            body = CRLAnnContent.getInstance(asn1taggedobject.getObject());
            break;

        case 19: // '\023'
            body = PKIConfirmContent.getInstance(asn1taggedobject.getObject());
            break;

        case 20: // '\024'
            body = PKIMessages.getInstance(asn1taggedobject.getObject());
            break;

        case 21: // '\025'
            body = GenMsgContent.getInstance(asn1taggedobject.getObject());
            break;

        case 22: // '\026'
            body = GenRepContent.getInstance(asn1taggedobject.getObject());
            break;

        case 23: // '\027'
            body = ErrorMsgContent.getInstance(asn1taggedobject.getObject());
            break;

        case 24: // '\030'
            body = CertConfirmContent.getInstance(asn1taggedobject.getObject());
            break;

        case 25: // '\031'
            body = PollReqContent.getInstance(asn1taggedobject.getObject());
            break;

        case 26: // '\032'
            body = PollRepContent.getInstance(asn1taggedobject.getObject());
            break;

        default:
            throw new IllegalArgumentException("unknown tag number: " + asn1taggedobject.getTagNo());
        }
    }

    public DERObject toASN1Object()
    {
        return new DERTaggedObject(true, tagNo, body);
    }

    private int tagNo;
    private ASN1Encodable body;
}
