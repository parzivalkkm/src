// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributesExImpl.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.util.AttributesImpl;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            AttributesEx

public final class AttributesExImpl extends AttributesImpl
    implements AttributesEx
{

    public AttributesExImpl()
    {
    }

    public CharSequence getData(int idx)
    {
        return getValue(idx);
    }

    public CharSequence getData(String nsUri, String localName)
    {
        return getValue(nsUri, localName);
    }
}
