// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OuterClassTag.java

package soot.tagkit;

import java.io.UnsupportedEncodingException;
import soot.SootClass;

// Referenced classes of package soot.tagkit:
//            Tag

public class OuterClassTag
    implements Tag
{

    public OuterClassTag(SootClass outer, String simpleName, boolean anon)
    {
        outerClass = outer;
        this.simpleName = simpleName;
        this.anon = anon;
    }

    public String getName()
    {
        return "OuterClassTag";
    }

    public byte[] getValue()
    {
        try
        {
            return outerClass.getName().getBytes("UTF8");
        }
        catch(UnsupportedEncodingException e)
        {
            return new byte[0];
        }
    }

    public SootClass getOuterClass()
    {
        return outerClass;
    }

    public String getSimpleName()
    {
        return simpleName;
    }

    public boolean isAnon()
    {
        return anon;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[outer class=").append(outerClass.getName()).append("]").toString();
    }

    public static final String NAME = "OuterClassTag";
    private final SootClass outerClass;
    private final String simpleName;
    private final boolean anon;
}
