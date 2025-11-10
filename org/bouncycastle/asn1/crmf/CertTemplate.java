// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            OptionalValidity

public class CertTemplate extends ASN1Encodable
{

    private CertTemplate(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                version = DERInteger.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                serialNumber = DERInteger.getInstance(asn1taggedobject, false);
                break;

            case 2: // '\002'
                signingAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, false);
                break;

            case 3: // '\003'
                issuer = X509Name.getInstance(asn1taggedobject, false);
                break;

            case 4: // '\004'
                validity = OptionalValidity.getInstance(ASN1Sequence.getInstance(asn1taggedobject, false));
                break;

            case 5: // '\005'
                subject = X509Name.getInstance(asn1taggedobject, false);
                break;

            case 6: // '\006'
                publicKey = SubjectPublicKeyInfo.getInstance(asn1taggedobject, false);
                break;

            case 7: // '\007'
                issuerUID = DERBitString.getInstance(asn1taggedobject, false);
                break;

            case 8: // '\b'
                subjectUID = DERBitString.getInstance(asn1taggedobject, false);
                break;

            case 9: // '\t'
                extensions = X509Extensions.getInstance(asn1taggedobject, false);
                break;

            default:
                throw new IllegalArgumentException("unknown tag: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public static CertTemplate getInstance(Object obj)
    {
        if(obj instanceof CertTemplate)
            return (CertTemplate)obj;
        if(obj instanceof ASN1Sequence)
            return new CertTemplate((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        addOptional(asn1encodablevector, 0, version);
        addOptional(asn1encodablevector, 1, serialNumber);
        addOptional(asn1encodablevector, 2, signingAlg);
        addOptional(asn1encodablevector, 3, issuer);
        addOptional(asn1encodablevector, 4, validity);
        addOptional(asn1encodablevector, 5, subject);
        addOptional(asn1encodablevector, 6, publicKey);
        addOptional(asn1encodablevector, 7, issuerUID);
        addOptional(asn1encodablevector, 8, subjectUID);
        addOptional(asn1encodablevector, 9, extensions);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(false, i, asn1encodable));
    }

    private DERInteger version;
    private DERInteger serialNumber;
    private AlgorithmIdentifier signingAlg;
    private X509Name issuer;
    private OptionalValidity validity;
    private X509Name subject;
    private SubjectPublicKeyInfo publicKey;
    private DERBitString issuerUID;
    private DERBitString subjectUID;
    private X509Extensions extensions;
}
