// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            IssuerSerial, GeneralNames, ObjectDigestInfo

public class Holder extends ASN1Encodable
{

    public static Holder getInstance(Object obj)
    {
        if(obj instanceof Holder)
            return (Holder)obj;
        if(obj instanceof ASN1Sequence)
            return new Holder((ASN1Sequence)obj);
        if(obj instanceof ASN1TaggedObject)
            return new Holder((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public Holder(ASN1TaggedObject asn1taggedobject)
    {
        version = 1;
        switch(asn1taggedobject.getTagNo())
        {
        case 0: // '\0'
            baseCertificateID = IssuerSerial.getInstance(asn1taggedobject, false);
            break;

        case 1: // '\001'
            entityName = GeneralNames.getInstance(asn1taggedobject, false);
            break;

        default:
            throw new IllegalArgumentException("unknown tag in Holder");
        }
        version = 0;
    }

    public Holder(ASN1Sequence asn1sequence)
    {
        version = 1;
        if(asn1sequence.size() > 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(i));
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                baseCertificateID = IssuerSerial.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                entityName = GeneralNames.getInstance(asn1taggedobject, false);
                break;

            case 2: // '\002'
                objectDigestInfo = ObjectDigestInfo.getInstance(asn1taggedobject, false);
                break;

            default:
                throw new IllegalArgumentException("unknown tag in Holder");
            }
        }

        version = 1;
    }

    public Holder(IssuerSerial issuerserial)
    {
        version = 1;
        baseCertificateID = issuerserial;
    }

    public Holder(IssuerSerial issuerserial, int i)
    {
        version = 1;
        baseCertificateID = issuerserial;
        version = i;
    }

    public int getVersion()
    {
        return version;
    }

    public Holder(GeneralNames generalnames)
    {
        version = 1;
        entityName = generalnames;
    }

    public Holder(GeneralNames generalnames, int i)
    {
        version = 1;
        entityName = generalnames;
        version = i;
    }

    public Holder(ObjectDigestInfo objectdigestinfo)
    {
        version = 1;
        objectDigestInfo = objectdigestinfo;
    }

    public IssuerSerial getBaseCertificateID()
    {
        return baseCertificateID;
    }

    public GeneralNames getEntityName()
    {
        return entityName;
    }

    public ObjectDigestInfo getObjectDigestInfo()
    {
        return objectDigestInfo;
    }

    public DERObject toASN1Object()
    {
        if(version == 1)
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            if(baseCertificateID != null)
                asn1encodablevector.add(new DERTaggedObject(false, 0, baseCertificateID));
            if(entityName != null)
                asn1encodablevector.add(new DERTaggedObject(false, 1, entityName));
            if(objectDigestInfo != null)
                asn1encodablevector.add(new DERTaggedObject(false, 2, objectDigestInfo));
            return new DERSequence(asn1encodablevector);
        }
        if(entityName != null)
            return new DERTaggedObject(false, 1, entityName);
        else
            return new DERTaggedObject(false, 0, baseCertificateID);
    }

    IssuerSerial baseCertificateID;
    GeneralNames entityName;
    ObjectDigestInfo objectDigestInfo;
    private int version;
}
