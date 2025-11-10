// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax;

import java.io.IOException;

// Referenced classes of package org.xml.sax:
//            SAXException, InputSource

public interface EntityResolver
{

    public abstract InputSource resolveEntity(String s, String s1)
        throws SAXException, IOException;
}
