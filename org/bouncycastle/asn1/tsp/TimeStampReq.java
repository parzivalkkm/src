// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.tsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.asn1.tsp:
//            MessageImprint

public class TimeStampReq extends ASN1Encodable
{

    public static TimeStampReq getInstance(Object obj)
    {
        if(obj == null || (obj instanceof TimeStampReq))
            return (TimeStampReq)obj;
        if(obj instanceof ASN1Sequence)
            return new TimeStampReq((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Unknown object in 'TimeStampReq' factory : " + obj.getClass().getName() + ".");
    }

    public TimeStampReq(ASN1Sequence asn1sequence)
    {
        int i = asn1sequence.size();
        int j = 0;
        version = DERInteger.getInstance(asn1sequence.getObjectAt(j));
        j++;
        messageImprint = MessageImprint.getInstance(asn1sequence.getObjectAt(j));
        for(int k = ++j; k < i; k++)
        {
            if(asn1sequence.getObjectAt(k) instanceof DERObjectIdentifier)
            {
                tsaPolicy = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(k));
                continue;
            }
            if(asn1sequence.getObjectAt(k) instanceof DERInteger)
            {
                nonce = DERInteger.getInstance(asn1sequence.getObjectAt(k));
                continue;
            }
            if(asn1sequence.getObjectAt(k) instanceof DERBoolean)
            {
                certReq = DERBoolean.getInstance(asn1sequence.getObjectAt(k));
                continue;
            }
            if(!(asn1sequence.getObjectAt(k) instanceof ASN1TaggedObject))
                continue;
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(k);
            if(asn1taggedobject.getTagNo() == 0)
                extensions = X509Extensions.getInstance(asn1taggedobject, false);
        }

    }

    public TimeStampReq(MessageImprint messageimprint, DERObjectIdentifier derobjectidentifier, DERInteger derinteger, DERBoolean derboolean, X509Extensions x509extensions)
    {
        version = new DERInteger(1);
        messageImprint = messageimprint;
        tsaPolicy = derobjectidentifier;
        nonce = derinteger;
        certReq = derboolean;
        extensions = x509extensions;
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public MessageImprint getMessageImprint()
    {
        return messageImprint;
    }

    public DERObjectIdentifier getReqPolicy()
    {
        return tsaPolicy;
    }

    public DERInteger getNonce()
    {
        return nonce;
    }

    public DERBoolean getCertReq()
    {
        return certReq;
    }

    public X509Extensions getExtensions()
    {
        return extensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(messageImprint);
        if(tsaPolicy != null)
            asn1encodablevector.add(tsaPolicy);
        if(nonce != null)
            asn1encodablevector.add(nonce);
        if(certReq != null && certReq.isTrue())
            asn1encodablevector.add(certReq);
        if(extensions != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, extensions));
        return new DERSequence(asn1encodablevector);
    }

    DERInteger version;
    MessageImprint messageImprint;
    DERObjectIdentifier tsaPolicy;
    DERInteger nonce;
    DERBoolean certReq;
    X509Extensions extensions;
}
