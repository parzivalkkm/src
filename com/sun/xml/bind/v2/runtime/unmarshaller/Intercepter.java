// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Intercepter.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            UnmarshallingContext

public interface Intercepter
{

    public abstract Object intercept(UnmarshallingContext.State state, Object obj)
        throws SAXException;
}
