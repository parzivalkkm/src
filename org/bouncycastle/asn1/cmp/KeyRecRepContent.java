// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CMPCertificate, CertifiedKeyPair, PKIStatusInfo

public class KeyRecRepContent extends ASN1Encodable
{

    private KeyRecRepContent(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        status = PKIStatusInfo.getInstance(enumeration.nextElement());
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                newSigCert = CMPCertificate.getInstance(asn1taggedobject.getObject());
                break;

            case 1: // '\001'
                caCerts = ASN1Sequence.getInstance(asn1taggedobject.getObject());
                break;

            case 2: // '\002'
                keyPairHist = ASN1Sequence.getInstance(asn1taggedobject.getObject());
                break;

            default:
                throw new IllegalArgumentException("unknown tag number: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public static KeyRecRepContent getInstance(Object obj)
    {
        if(obj instanceof KeyRecRepContent)
            return (KeyRecRepContent)obj;
        if(obj instanceof ASN1Sequence)
            return new KeyRecRepContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public PKIStatusInfo getStatus()
    {
        return status;
    }

    public CMPCertificate getNewSigCert()
    {
        return newSigCert;
    }

    public CMPCertificate[] getCaCerts()
    {
        if(caCerts == null)
            return null;
        CMPCertificate acmpcertificate[] = new CMPCertificate[caCerts.size()];
        for(int i = 0; i != acmpcertificate.length; i++)
            acmpcertificate[i] = CMPCertificate.getInstance(caCerts.getObjectAt(i));

        return acmpcertificate;
    }

    public CertifiedKeyPair[] getKeyPairHist()
    {
        if(keyPairHist == null)
            return null;
        CertifiedKeyPair acertifiedkeypair[] = new CertifiedKeyPair[keyPairHist.size()];
        for(int i = 0; i != acertifiedkeypair.length; i++)
            acertifiedkeypair[i] = CertifiedKeyPair.getInstance(keyPairHist.getObjectAt(i));

        return acertifiedkeypair;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(status);
        addOptional(asn1encodablevector, 0, newSigCert);
        addOptional(asn1encodablevector, 1, caCerts);
        addOptional(asn1encodablevector, 2, keyPairHist);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(true, i, asn1encodable));
    }

    private PKIStatusInfo status;
    private CMPCertificate newSigCert;
    private ASN1Sequence caCerts;
    private ASN1Sequence keyPairHist;
}
