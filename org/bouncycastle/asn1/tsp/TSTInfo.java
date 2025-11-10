// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.tsp;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.asn1.tsp:
//            MessageImprint, Accuracy

public class TSTInfo extends ASN1Encodable
{

    public static TSTInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof TSTInfo))
            return (TSTInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new TSTInfo((ASN1Sequence)obj);
        if(!(obj instanceof ASN1OctetString))
            break MISSING_BLOCK_LABEL_74;
        return getInstance((new ASN1InputStream(((ASN1OctetString)obj).getOctets())).readObject());
        IOException ioexception;
        ioexception;
        throw new IllegalArgumentException("Bad object format in 'TSTInfo' factory.");
        throw new IllegalArgumentException("Unknown object in 'TSTInfo' factory : " + obj.getClass().getName() + ".");
    }

    public TSTInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        version = DERInteger.getInstance(enumeration.nextElement());
        tsaPolicyId = DERObjectIdentifier.getInstance(enumeration.nextElement());
        messageImprint = MessageImprint.getInstance(enumeration.nextElement());
        serialNumber = DERInteger.getInstance(enumeration.nextElement());
        genTime = DERGeneralizedTime.getInstance(enumeration.nextElement());
        ordering = new DERBoolean(false);
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            DERObject derobject = (DERObject)enumeration.nextElement();
            if(derobject instanceof ASN1TaggedObject)
            {
                DERTaggedObject dertaggedobject = (DERTaggedObject)derobject;
                switch(dertaggedobject.getTagNo())
                {
                case 0: // '\0'
                    tsa = GeneralName.getInstance(dertaggedobject, true);
                    break;

                case 1: // '\001'
                    extensions = X509Extensions.getInstance(dertaggedobject, false);
                    break;

                default:
                    throw new IllegalArgumentException("Unknown tag value " + dertaggedobject.getTagNo());
                }
            } else
            if(derobject instanceof DERSequence)
                accuracy = Accuracy.getInstance(derobject);
            else
            if(derobject instanceof DERBoolean)
                ordering = DERBoolean.getInstance(derobject);
            else
            if(derobject instanceof DERInteger)
                nonce = DERInteger.getInstance(derobject);
        } while(true);
    }

    public TSTInfo(DERObjectIdentifier derobjectidentifier, MessageImprint messageimprint, DERInteger derinteger, DERGeneralizedTime dergeneralizedtime, Accuracy accuracy1, DERBoolean derboolean, DERInteger derinteger1, 
            GeneralName generalname, X509Extensions x509extensions)
    {
        version = new DERInteger(1);
        tsaPolicyId = derobjectidentifier;
        messageImprint = messageimprint;
        serialNumber = derinteger;
        genTime = dergeneralizedtime;
        accuracy = accuracy1;
        ordering = derboolean;
        nonce = derinteger1;
        tsa = generalname;
        extensions = x509extensions;
    }

    public MessageImprint getMessageImprint()
    {
        return messageImprint;
    }

    public DERObjectIdentifier getPolicy()
    {
        return tsaPolicyId;
    }

    public DERInteger getSerialNumber()
    {
        return serialNumber;
    }

    public Accuracy getAccuracy()
    {
        return accuracy;
    }

    public DERGeneralizedTime getGenTime()
    {
        return genTime;
    }

    public DERBoolean getOrdering()
    {
        return ordering;
    }

    public DERInteger getNonce()
    {
        return nonce;
    }

    public GeneralName getTsa()
    {
        return tsa;
    }

    public X509Extensions getExtensions()
    {
        return extensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(tsaPolicyId);
        asn1encodablevector.add(messageImprint);
        asn1encodablevector.add(serialNumber);
        asn1encodablevector.add(genTime);
        if(accuracy != null)
            asn1encodablevector.add(accuracy);
        if(ordering != null && ordering.isTrue())
            asn1encodablevector.add(ordering);
        if(nonce != null)
            asn1encodablevector.add(nonce);
        if(tsa != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, tsa));
        if(extensions != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, extensions));
        return new DERSequence(asn1encodablevector);
    }

    DERInteger version;
    DERObjectIdentifier tsaPolicyId;
    MessageImprint messageImprint;
    DERInteger serialNumber;
    DERGeneralizedTime genTime;
    Accuracy accuracy;
    DERBoolean ordering;
    DERInteger nonce;
    GeneralName tsa;
    X509Extensions extensions;
}
