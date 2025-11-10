// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.*;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extension, KeyPurposeId

public class ExtendedKeyUsage extends ASN1Encodable
{

    public static ExtendedKeyUsage getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static ExtendedKeyUsage getInstance(Object obj)
    {
        if(obj instanceof ExtendedKeyUsage)
            return (ExtendedKeyUsage)obj;
        if(obj instanceof ASN1Sequence)
            return new ExtendedKeyUsage((ASN1Sequence)obj);
        if(obj instanceof X509Extension)
            return getInstance(X509Extension.convertValueToObject((X509Extension)obj));
        else
            throw new IllegalArgumentException("Invalid ExtendedKeyUsage: " + obj.getClass().getName());
    }

    public ExtendedKeyUsage(KeyPurposeId keypurposeid)
    {
        usageTable = new Hashtable();
        seq = new DERSequence(keypurposeid);
        usageTable.put(keypurposeid, keypurposeid);
    }

    public ExtendedKeyUsage(ASN1Sequence asn1sequence)
    {
        usageTable = new Hashtable();
        seq = asn1sequence;
        Object obj;
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); usageTable.put(obj, obj))
        {
            obj = enumeration.nextElement();
            if(!(obj instanceof DERObjectIdentifier))
                throw new IllegalArgumentException("Only DERObjectIdentifiers allowed in ExtendedKeyUsage.");
        }

    }

    public ExtendedKeyUsage(Vector vector)
    {
        usageTable = new Hashtable();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        DERObject derobject;
        for(Enumeration enumeration = vector.elements(); enumeration.hasMoreElements(); usageTable.put(derobject, derobject))
        {
            derobject = (DERObject)enumeration.nextElement();
            asn1encodablevector.add(derobject);
        }

        seq = new DERSequence(asn1encodablevector);
    }

    public boolean hasKeyPurposeId(KeyPurposeId keypurposeid)
    {
        return usageTable.get(keypurposeid) != null;
    }

    public Vector getUsages()
    {
        Vector vector = new Vector();
        for(Enumeration enumeration = usageTable.elements(); enumeration.hasMoreElements(); vector.addElement(enumeration.nextElement()));
        return vector;
    }

    public int size()
    {
        return usageTable.size();
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    Hashtable usageTable;
    ASN1Sequence seq;
}
