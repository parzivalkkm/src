// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralName

public class AccessDescription extends ASN1Encodable
{

    public static AccessDescription getInstance(Object obj)
    {
        if(obj instanceof AccessDescription)
            return (AccessDescription)obj;
        if(obj instanceof ASN1Sequence)
            return new AccessDescription((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AccessDescription(ASN1Sequence asn1sequence)
    {
        accessMethod = null;
        accessLocation = null;
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("wrong number of elements in inner sequence");
        } else
        {
            accessMethod = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
            accessLocation = GeneralName.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public AccessDescription(DERObjectIdentifier derobjectidentifier, GeneralName generalname)
    {
        accessMethod = null;
        accessLocation = null;
        accessMethod = derobjectidentifier;
        accessLocation = generalname;
    }

    public DERObjectIdentifier getAccessMethod()
    {
        return accessMethod;
    }

    public GeneralName getAccessLocation()
    {
        return accessLocation;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(accessMethod);
        asn1encodablevector.add(accessLocation);
        return new DERSequence(asn1encodablevector);
    }

    public String toString()
    {
        return "AccessDescription: Oid(" + accessMethod.getId() + ")";
    }

    public static final DERObjectIdentifier id_ad_caIssuers = new DERObjectIdentifier("1.3.6.1.5.5.7.48.2");
    public static final DERObjectIdentifier id_ad_ocsp = new DERObjectIdentifier("1.3.6.1.5.5.7.48.1");
    DERObjectIdentifier accessMethod;
    GeneralName accessLocation;

}
