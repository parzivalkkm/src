// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Attribute

public class SubjectDirectoryAttributes extends ASN1Encodable
{

    public static SubjectDirectoryAttributes getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SubjectDirectoryAttributes))
            return (SubjectDirectoryAttributes)obj;
        if(obj instanceof ASN1Sequence)
            return new SubjectDirectoryAttributes((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public SubjectDirectoryAttributes(ASN1Sequence asn1sequence)
    {
        attributes = new Vector();
        ASN1Sequence asn1sequence1;
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); attributes.addElement(new Attribute(asn1sequence1)))
            asn1sequence1 = ASN1Sequence.getInstance(enumeration.nextElement());

    }

    public SubjectDirectoryAttributes(Vector vector)
    {
        attributes = new Vector();
        for(Enumeration enumeration = vector.elements(); enumeration.hasMoreElements(); attributes.addElement(enumeration.nextElement()));
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(Enumeration enumeration = attributes.elements(); enumeration.hasMoreElements(); asn1encodablevector.add((Attribute)enumeration.nextElement()));
        return new DERSequence(asn1encodablevector);
    }

    public Vector getAttributes()
    {
        return attributes;
    }

    private Vector attributes;
}
