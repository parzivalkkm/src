// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringNumberer.java

package soot.util;

import java.util.HashMap;
import java.util.Map;

// Referenced classes of package soot.util:
//            ArrayNumberer, NumberedString

public class StringNumberer extends ArrayNumberer
{

    public StringNumberer()
    {
    }

    public synchronized NumberedString findOrAdd(String s)
    {
        NumberedString ret = (NumberedString)stringToNumbered.get(s);
        if(ret == null)
        {
            ret = new NumberedString(s);
            stringToNumbered.put(s, ret);
            add(ret);
        }
        return ret;
    }

    public NumberedString find(String s)
    {
        return (NumberedString)stringToNumbered.get(s);
    }

    private final Map stringToNumbered = new HashMap(1024);
}
