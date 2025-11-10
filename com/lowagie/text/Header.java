// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            Meta

public class Header extends Meta
{

    public Header(String s, String s1)
    {
        super(0, s1);
        name = new StringBuffer(s);
    }

    public String getName()
    {
        return name.toString();
    }

    private StringBuffer name;
}
