// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexInnerClassParser.java

package soot.dexpler;

import soot.tagkit.InnerClassTag;

public class DexInnerClassParser
{

    public DexInnerClassParser()
    {
    }

    public static String getOuterClassNameFromTag(InnerClassTag icTag)
    {
        String outerClass;
        if(icTag.getOuterClass() == null)
        {
            String inner = icTag.getInnerClass().replaceAll("/", ".");
            if(inner.contains("$-"))
                outerClass = inner.substring(0, inner.indexOf("$-"));
            else
            if(inner.contains("$"))
                outerClass = inner.substring(0, inner.lastIndexOf('$'));
            else
                outerClass = null;
        } else
        {
            outerClass = icTag.getOuterClass().replaceAll("/", ".");
        }
        return outerClass;
    }
}
