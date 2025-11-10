// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax.helpers;

import org.xml.sax.Parser;

// Referenced classes of package org.xml.sax.helpers:
//            SecuritySupport, NewInstance

/**
 * @deprecated Class ParserFactory is deprecated
 */

public class ParserFactory
{

    private ParserFactory()
    {
    }

    public static Parser makeParser()
        throws ClassNotFoundException, IllegalAccessException, InstantiationException, NullPointerException, ClassCastException
    {
        SecuritySupport securitysupport = SecuritySupport.getInstance();
        String s = securitysupport.getSystemProperty("org.xml.sax.parser");
        if(s == null)
            throw new NullPointerException("No value for sax.parser property");
        else
            return makeParser(s);
    }

    public static Parser makeParser(String s)
        throws ClassNotFoundException, IllegalAccessException, InstantiationException, ClassCastException
    {
        return (Parser)NewInstance.newInstance(NewInstance.getClassLoader(), s);
    }
}
