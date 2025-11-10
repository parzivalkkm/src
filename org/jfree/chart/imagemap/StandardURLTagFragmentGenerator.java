// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardURLTagFragmentGenerator.java

package org.jfree.chart.imagemap;


// Referenced classes of package org.jfree.chart.imagemap:
//            URLTagFragmentGenerator

public class StandardURLTagFragmentGenerator
    implements URLTagFragmentGenerator
{

    public StandardURLTagFragmentGenerator()
    {
    }

    public String generateURLFragment(String urlText)
    {
        return " href=\"" + urlText + "\"";
    }
}
