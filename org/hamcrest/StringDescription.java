// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringDescription.java

package org.hamcrest;

import java.io.IOException;

// Referenced classes of package org.hamcrest:
//            BaseDescription, SelfDescribing

public class StringDescription extends BaseDescription
{

    public StringDescription()
    {
        this(((Appendable) (new StringBuilder())));
    }

    public StringDescription(Appendable out)
    {
        this.out = out;
    }

    public static String toString(SelfDescribing selfDescribing)
    {
        return (new StringDescription()).appendDescriptionOf(selfDescribing).toString();
    }

    public static String asString(SelfDescribing selfDescribing)
    {
        return toString(selfDescribing);
    }

    protected void append(String str)
    {
        try
        {
            out.append(str);
        }
        catch(IOException e)
        {
            throw new RuntimeException("Could not write description", e);
        }
    }

    protected void append(char c)
    {
        try
        {
            out.append(c);
        }
        catch(IOException e)
        {
            throw new RuntimeException("Could not write description", e);
        }
    }

    public String toString()
    {
        return out.toString();
    }

    private final Appendable out;
}
