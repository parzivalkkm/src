// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, BERTaggedObject, BERSequence, DERSequence, 
//            DEREncodable, ASN1TaggedObject, DERObject, ASN1SequenceParser, 
//            DEROutputStream, ASN1Set

public abstract class ASN1Sequence extends ASN1Object
{

    public ASN1Sequence()
    {
        seq = new Vector();
    }

    public static ASN1Sequence getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ASN1Sequence))
            return (ASN1Sequence)obj;
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public static ASN1Sequence getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(flag)
            if(!asn1taggedobject.isExplicit())
                throw new IllegalArgumentException("object implicit - explicit expected.");
            else
                return (ASN1Sequence)asn1taggedobject.getObject();
        if(asn1taggedobject.isExplicit())
            if(asn1taggedobject instanceof BERTaggedObject)
                return new BERSequence(asn1taggedobject.getObject());
            else
                return new DERSequence(asn1taggedobject.getObject());
        if(asn1taggedobject.getObject() instanceof ASN1Sequence)
            return (ASN1Sequence)asn1taggedobject.getObject();
        else
            throw new IllegalArgumentException("unknown object in getInstanceFromTagged");
    }

    public Enumeration getObjects()
    {
        return seq.elements();
    }

    public ASN1SequenceParser parser()
    {
        final ASN1Sequence outer = this;
        return new ASN1SequenceParser() {

            public DEREncodable readObject()
                throws IOException
            {
                if(index == max)
                    return null;
                DEREncodable derencodable = getObjectAt(index++);
                if(derencodable instanceof ASN1Sequence)
                    return ((ASN1Sequence)derencodable).parser();
                if(derencodable instanceof ASN1Set)
                    return ((ASN1Set)derencodable).parser();
                else
                    return derencodable;
            }

            public DERObject getDERObject()
            {
                return outer;
            }

            private final int max;
            private int index;

            
            {
                max = size();
            }
        }
;
    }

    public DEREncodable getObjectAt(int i)
    {
        return (DEREncodable)seq.elementAt(i);
    }

    public int size()
    {
        return seq.size();
    }

    public int hashCode()
    {
        Enumeration enumeration = getObjects();
        int i = 0;
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            Object obj = enumeration.nextElement();
            if(obj != null)
                i ^= obj.hashCode();
        } while(true);
        return i;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof ASN1Sequence))
            return false;
        ASN1Sequence asn1sequence = (ASN1Sequence)derobject;
        if(size() != asn1sequence.size())
            return false;
        Enumeration enumeration = getObjects();
        Enumeration enumeration1 = asn1sequence.getObjects();
        while(enumeration.hasMoreElements()) 
        {
            DERObject derobject1 = ((DEREncodable)enumeration.nextElement()).getDERObject();
            DERObject derobject2 = ((DEREncodable)enumeration1.nextElement()).getDERObject();
            if(derobject1 != derobject2 && (derobject1 == null || !derobject1.equals(derobject2)))
                return false;
        }
        return true;
    }

    protected void addObject(DEREncodable derencodable)
    {
        seq.addElement(derencodable);
    }

    abstract void encode(DEROutputStream deroutputstream)
        throws IOException;

    public String toString()
    {
        return seq.toString();
    }

    private Vector seq;
}
