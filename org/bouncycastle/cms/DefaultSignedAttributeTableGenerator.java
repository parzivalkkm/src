// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;

// Referenced classes of package org.bouncycastle.cms:
//            CMSAttributeTableGenerator

public class DefaultSignedAttributeTableGenerator
    implements CMSAttributeTableGenerator
{

    public DefaultSignedAttributeTableGenerator()
    {
        table = new Hashtable();
    }

    public DefaultSignedAttributeTableGenerator(AttributeTable attributetable)
    {
        if(attributetable != null)
            table = attributetable.toHashtable();
        else
            table = new Hashtable();
    }

    protected Hashtable createStandardAttributeTable(Map map)
    {
        Hashtable hashtable = (Hashtable)table.clone();
        if(table.containsKey(CMSAttributes.contentType))
        {
            hashtable.put(CMSAttributes.contentType, table.get(CMSAttributes.contentType));
        } else
        {
            Attribute attribute = new Attribute(CMSAttributes.contentType, new DERSet((DERObjectIdentifier)map.get("contentType")));
            hashtable.put(attribute.getAttrType(), attribute);
        }
        if(table.containsKey(CMSAttributes.signingTime))
        {
            hashtable.put(CMSAttributes.signingTime, table.get(CMSAttributes.signingTime));
        } else
        {
            Attribute attribute1 = new Attribute(CMSAttributes.signingTime, new DERSet(new Time(new Date())));
            hashtable.put(attribute1.getAttrType(), attribute1);
        }
        if(table.containsKey(CMSAttributes.messageDigest))
        {
            hashtable.put(CMSAttributes.messageDigest, table.get(CMSAttributes.messageDigest));
        } else
        {
            byte abyte0[] = (byte[])map.get("digest");
            Attribute attribute2;
            if(abyte0 != null)
                attribute2 = new Attribute(CMSAttributes.messageDigest, new DERSet(new DEROctetString(abyte0)));
            else
                attribute2 = new Attribute(CMSAttributes.messageDigest, new DERSet(new DERNull()));
            hashtable.put(attribute2.getAttrType(), attribute2);
        }
        return hashtable;
    }

    public AttributeTable getAttributes(Map map)
    {
        return new AttributeTable(createStandardAttributeTable(map));
    }

    private final Hashtable table;
}
