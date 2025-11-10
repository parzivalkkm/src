// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.util.*;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            Attribute

public class AttributeTable
{

    public AttributeTable(Hashtable hashtable)
    {
        attributes = new Hashtable();
        attributes = copyTable(hashtable);
    }

    public AttributeTable(DEREncodableVector derencodablevector)
    {
        attributes = new Hashtable();
        for(int i = 0; i != derencodablevector.size(); i++)
        {
            Attribute attribute = Attribute.getInstance(derencodablevector.get(i));
            addAttribute(attribute.getAttrType(), attribute);
        }

    }

    public AttributeTable(ASN1Set asn1set)
    {
        attributes = new Hashtable();
        for(int i = 0; i != asn1set.size(); i++)
        {
            Attribute attribute = Attribute.getInstance(asn1set.getObjectAt(i));
            addAttribute(attribute.getAttrType(), attribute);
        }

    }

    private void addAttribute(DERObjectIdentifier derobjectidentifier, Attribute attribute)
    {
        Object obj = attributes.get(derobjectidentifier);
        if(obj == null)
        {
            attributes.put(derobjectidentifier, attribute);
        } else
        {
            Vector vector;
            if(obj instanceof Attribute)
            {
                vector = new Vector();
                vector.addElement(obj);
                vector.addElement(attribute);
            } else
            {
                vector = (Vector)obj;
                vector.addElement(attribute);
            }
            attributes.put(derobjectidentifier, vector);
        }
    }

    public Attribute get(DERObjectIdentifier derobjectidentifier)
    {
        Object obj = attributes.get(derobjectidentifier);
        if(obj instanceof Vector)
            return (Attribute)((Vector)obj).elementAt(0);
        else
            return (Attribute)obj;
    }

    public ASN1EncodableVector getAll(DERObjectIdentifier derobjectidentifier)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        Object obj = attributes.get(derobjectidentifier);
        if(obj instanceof Vector)
        {
            for(Enumeration enumeration = ((Vector)obj).elements(); enumeration.hasMoreElements(); asn1encodablevector.add((Attribute)enumeration.nextElement()));
        } else
        if(obj != null)
            asn1encodablevector.add((Attribute)obj);
        return asn1encodablevector;
    }

    public Hashtable toHashtable()
    {
        return copyTable(attributes);
    }

    public ASN1EncodableVector toASN1EncodableVector()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(Enumeration enumeration = attributes.elements(); enumeration.hasMoreElements();)
        {
            Object obj = enumeration.nextElement();
            if(obj instanceof Vector)
            {
                Enumeration enumeration1 = ((Vector)obj).elements();
                while(enumeration1.hasMoreElements()) 
                    asn1encodablevector.add(Attribute.getInstance(enumeration1.nextElement()));
            } else
            {
                asn1encodablevector.add(Attribute.getInstance(obj));
            }
        }

        return asn1encodablevector;
    }

    private Hashtable copyTable(Hashtable hashtable)
    {
        Hashtable hashtable1 = new Hashtable();
        Object obj;
        for(Enumeration enumeration = hashtable.keys(); enumeration.hasMoreElements(); hashtable1.put(obj, hashtable.get(obj)))
            obj = enumeration.nextElement();

        return hashtable1;
    }

    private Hashtable attributes;
}
