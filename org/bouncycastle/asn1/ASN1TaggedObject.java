// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1Choice, ASN1TaggedObjectParser, DEREncodable, 
//            DERObject, ASN1Set, ASN1Sequence, ASN1OctetString, 
//            DEROutputStream

public abstract class ASN1TaggedObject extends ASN1Object
    implements ASN1TaggedObjectParser
{

    public static ASN1TaggedObject getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(flag)
            return (ASN1TaggedObject)asn1taggedobject.getObject();
        else
            throw new IllegalArgumentException("implicitly tagged tagged object");
    }

    public static ASN1TaggedObject getInstance(Object obj1)
    {
        if(obj1 == null || (obj1 instanceof ASN1TaggedObject))
            return (ASN1TaggedObject)obj1;
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public ASN1TaggedObject(int i, DEREncodable derencodable)
    {
        empty = false;
        explicit = true;
        obj = null;
        explicit = true;
        tagNo = i;
        obj = derencodable;
    }

    public ASN1TaggedObject(boolean flag, int i, DEREncodable derencodable)
    {
        empty = false;
        explicit = true;
        obj = null;
        if(derencodable instanceof ASN1Choice)
            explicit = true;
        else
            explicit = flag;
        tagNo = i;
        obj = derencodable;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof ASN1TaggedObject))
            return false;
        ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)derobject;
        if(tagNo != asn1taggedobject.tagNo || empty != asn1taggedobject.empty || explicit != asn1taggedobject.explicit)
            return false;
        if(obj == null)
        {
            if(asn1taggedobject.obj != null)
                return false;
        } else
        if(!obj.getDERObject().equals(asn1taggedobject.obj.getDERObject()))
            return false;
        return true;
    }

    public int hashCode()
    {
        int i = tagNo;
        if(obj != null)
            i ^= obj.hashCode();
        return i;
    }

    public int getTagNo()
    {
        return tagNo;
    }

    public boolean isExplicit()
    {
        return explicit;
    }

    public boolean isEmpty()
    {
        return empty;
    }

    public DERObject getObject()
    {
        if(obj != null)
            return obj.getDERObject();
        else
            return null;
    }

    public DEREncodable getObjectParser(int i, boolean flag)
    {
        switch(i)
        {
        case 17: // '\021'
            return ASN1Set.getInstance(this, flag).parser();

        case 16: // '\020'
            return ASN1Sequence.getInstance(this, flag).parser();

        case 4: // '\004'
            return ASN1OctetString.getInstance(this, flag).parser();
        }
        if(flag)
            return getObject();
        else
            throw new RuntimeException("implicit tagging not implemented for tag: " + i);
    }

    abstract void encode(DEROutputStream deroutputstream)
        throws IOException;

    public String toString()
    {
        return "[" + tagNo + "]" + obj;
    }

    int tagNo;
    boolean empty;
    boolean explicit;
    DEREncodable obj;
}
