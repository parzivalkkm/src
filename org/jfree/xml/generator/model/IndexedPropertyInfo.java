// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedPropertyInfo.java

package org.jfree.xml.generator.model;


// Referenced classes of package org.jfree.xml.generator.model:
//            PropertyInfo, KeyDescription

public class IndexedPropertyInfo extends PropertyInfo
{

    public IndexedPropertyInfo(String name, Class type)
    {
        super(name, type);
    }

    public KeyDescription getKey()
    {
        return key;
    }

    public void setKey(KeyDescription key)
    {
        this.key = key;
    }

    private KeyDescription key;
}
