// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

class PKCS12BagAttributeCarrierImpl
    implements PKCS12BagAttributeCarrier
{

    PKCS12BagAttributeCarrierImpl(Hashtable hashtable, Vector vector)
    {
        pkcs12Attributes = hashtable;
        pkcs12Ordering = vector;
    }

    public PKCS12BagAttributeCarrierImpl()
    {
        this(new Hashtable(), new Vector());
    }

    public void setBagAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        if(pkcs12Attributes.containsKey(derobjectidentifier))
        {
            pkcs12Attributes.put(derobjectidentifier, derencodable);
        } else
        {
            pkcs12Attributes.put(derobjectidentifier, derencodable);
            pkcs12Ordering.addElement(derobjectidentifier);
        }
    }

    public DEREncodable getBagAttribute(DERObjectIdentifier derobjectidentifier)
    {
        return (DEREncodable)pkcs12Attributes.get(derobjectidentifier);
    }

    public Enumeration getBagAttributeKeys()
    {
        return pkcs12Ordering.elements();
    }

    int size()
    {
        return pkcs12Ordering.size();
    }

    Hashtable getAttributes()
    {
        return pkcs12Attributes;
    }

    Vector getOrdering()
    {
        return pkcs12Ordering;
    }

    public void writeObject(ObjectOutputStream objectoutputstream)
        throws IOException
    {
        if(pkcs12Ordering.size() == 0)
        {
            objectoutputstream.writeObject(new Hashtable());
            objectoutputstream.writeObject(new Vector());
        } else
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            DERObjectIdentifier derobjectidentifier;
            for(Enumeration enumeration = getBagAttributeKeys(); enumeration.hasMoreElements(); asn1outputstream.writeObject(pkcs12Attributes.get(derobjectidentifier)))
            {
                derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                asn1outputstream.writeObject(derobjectidentifier);
            }

            objectoutputstream.writeObject(bytearrayoutputstream.toByteArray());
        }
    }

    public void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        Object obj = objectinputstream.readObject();
        if(obj instanceof Hashtable)
        {
            pkcs12Attributes = (Hashtable)obj;
            pkcs12Ordering = (Vector)objectinputstream.readObject();
        } else
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream((byte[])obj);
            DERObjectIdentifier derobjectidentifier;
            while((derobjectidentifier = (DERObjectIdentifier)asn1inputstream.readObject()) != null) 
                setBagAttribute(derobjectidentifier, asn1inputstream.readObject());
        }
    }

    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;
}
