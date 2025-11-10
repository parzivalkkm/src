// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extension

public class PrivateKeyUsagePeriod extends ASN1Encodable
{

    public static PrivateKeyUsagePeriod getInstance(Object obj)
    {
        if(obj instanceof PrivateKeyUsagePeriod)
            return (PrivateKeyUsagePeriod)obj;
        if(obj instanceof ASN1Sequence)
            return new PrivateKeyUsagePeriod((ASN1Sequence)obj);
        if(obj instanceof X509Extension)
            return getInstance(X509Extension.convertValueToObject((X509Extension)obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    private PrivateKeyUsagePeriod(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            if(asn1taggedobject.getTagNo() == 0)
                _notBefore = DERGeneralizedTime.getInstance(asn1taggedobject, false);
            else
            if(asn1taggedobject.getTagNo() == 1)
                _notAfter = DERGeneralizedTime.getInstance(asn1taggedobject, false);
        } while(true);
    }

    public DERGeneralizedTime getNotBefore()
    {
        return _notBefore;
    }

    public DERGeneralizedTime getNotAfter()
    {
        return _notAfter;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(_notBefore != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, _notBefore));
        if(_notAfter != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, _notAfter));
        return new DERSequence(asn1encodablevector);
    }

    private DERGeneralizedTime _notBefore;
    private DERGeneralizedTime _notAfter;
}
