// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            V2Form, GeneralNames

public class AttCertIssuer extends ASN1Encodable
    implements ASN1Choice
{

    public static AttCertIssuer getInstance(Object obj1)
    {
        if(obj1 instanceof AttCertIssuer)
            return (AttCertIssuer)obj1;
        if(obj1 instanceof V2Form)
            return new AttCertIssuer(V2Form.getInstance(obj1));
        if(obj1 instanceof GeneralNames)
            return new AttCertIssuer((GeneralNames)obj1);
        if(obj1 instanceof ASN1TaggedObject)
            return new AttCertIssuer(V2Form.getInstance((ASN1TaggedObject)obj1, false));
        if(obj1 instanceof ASN1Sequence)
            return new AttCertIssuer(GeneralNames.getInstance(obj1));
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj1.getClass());
    }

    public static AttCertIssuer getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public AttCertIssuer(GeneralNames generalnames)
    {
        obj = generalnames;
        choiceObj = obj.getDERObject();
    }

    public AttCertIssuer(V2Form v2form)
    {
        obj = v2form;
        choiceObj = new DERTaggedObject(false, 0, obj);
    }

    public ASN1Encodable getIssuer()
    {
        return obj;
    }

    public DERObject toASN1Object()
    {
        return choiceObj;
    }

    ASN1Encodable obj;
    DERObject choiceObj;
}
