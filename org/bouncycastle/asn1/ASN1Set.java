// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, DERSet, ASN1EncodableVector, ASN1Sequence, 
//            DEREncodable, ASN1OutputStream, ASN1TaggedObject, DERObject, 
//            ASN1SetParser, DEROutputStream

public abstract class ASN1Set extends ASN1Object
{

    public static ASN1Set getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ASN1Set))
            return (ASN1Set)obj;
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public static ASN1Set getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(flag)
            if(!asn1taggedobject.isExplicit())
                throw new IllegalArgumentException("object implicit - explicit expected.");
            else
                return (ASN1Set)asn1taggedobject.getObject();
        if(asn1taggedobject.isExplicit())
        {
            DERSet derset = new DERSet(asn1taggedobject.getObject());
            return derset;
        }
        if(asn1taggedobject.getObject() instanceof ASN1Set)
            return (ASN1Set)asn1taggedobject.getObject();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(asn1taggedobject.getObject() instanceof ASN1Sequence)
        {
            ASN1Sequence asn1sequence = (ASN1Sequence)asn1taggedobject.getObject();
            for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); asn1encodablevector.add((DEREncodable)enumeration.nextElement()));
            return new DERSet(asn1encodablevector, false);
        } else
        {
            throw new IllegalArgumentException("unknown object in getInstanceFromTagged");
        }
    }

    public ASN1Set()
    {
        set = new Vector();
    }

    public Enumeration getObjects()
    {
        return set.elements();
    }

    public DEREncodable getObjectAt(int i)
    {
        return (DEREncodable)set.elementAt(i);
    }

    public int size()
    {
        return set.size();
    }

    public ASN1SetParser parser()
    {
        final ASN1Set outer = this;
        return new ASN1SetParser() {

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

    public int hashCode()
    {
        Enumeration enumeration = getObjects();
        int i;
        for(i = 0; enumeration.hasMoreElements(); i ^= enumeration.nextElement().hashCode());
        return i;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof ASN1Set))
            return false;
        ASN1Set asn1set = (ASN1Set)derobject;
        if(size() != asn1set.size())
            return false;
        Enumeration enumeration = getObjects();
        Enumeration enumeration1 = asn1set.getObjects();
        while(enumeration.hasMoreElements()) 
        {
            DERObject derobject1 = ((DEREncodable)enumeration.nextElement()).getDERObject();
            DERObject derobject2 = ((DEREncodable)enumeration1.nextElement()).getDERObject();
            if(derobject1 != derobject2 && (derobject1 == null || !derobject1.equals(derobject2)))
                return false;
        }
        return true;
    }

    private boolean lessThanOrEqual(byte abyte0[], byte abyte1[])
    {
        if(abyte0.length <= abyte1.length)
        {
            for(int i = 0; i != abyte0.length; i++)
            {
                int k = abyte0[i] & 0xff;
                int i1 = abyte1[i] & 0xff;
                if(i1 > k)
                    return true;
                if(k > i1)
                    return false;
            }

            return true;
        }
        for(int j = 0; j != abyte1.length; j++)
        {
            int l = abyte0[j] & 0xff;
            int j1 = abyte1[j] & 0xff;
            if(j1 > l)
                return true;
            if(l > j1)
                return false;
        }

        return false;
    }

    private byte[] getEncoded(DEREncodable derencodable)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        try
        {
            asn1outputstream.writeObject(derencodable);
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
        return bytearrayoutputstream.toByteArray();
    }

    protected void sort()
    {
        if(set.size() > 1)
        {
            boolean flag = true;
            int k;
            for(int i = set.size() - 1; flag; i = k)
            {
                int j = 0;
                k = 0;
                byte abyte0[] = getEncoded((DEREncodable)set.elementAt(0));
                flag = false;
                for(; j != i; j++)
                {
                    byte abyte1[] = getEncoded((DEREncodable)set.elementAt(j + 1));
                    if(lessThanOrEqual(abyte0, abyte1))
                    {
                        abyte0 = abyte1;
                    } else
                    {
                        Object obj = set.elementAt(j);
                        set.setElementAt(set.elementAt(j + 1), j);
                        set.setElementAt(obj, j + 1);
                        flag = true;
                        k = j;
                    }
                }

            }

        }
    }

    protected void addObject(DEREncodable derencodable)
    {
        set.addElement(derencodable);
    }

    abstract void encode(DEROutputStream deroutputstream)
        throws IOException;

    public String toString()
    {
        return set.toString();
    }

    protected Vector set;
}
