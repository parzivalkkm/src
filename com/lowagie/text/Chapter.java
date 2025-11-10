// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            Section, Paragraph

public class Chapter extends Section
{

    public Chapter(int i)
    {
        super(null, 1);
        numbers = new ArrayList();
        numbers.add(new Integer(i));
        triggerNewPage = true;
    }

    public Chapter(Paragraph paragraph, int i)
    {
        super(paragraph, 1);
        numbers = new ArrayList();
        numbers.add(new Integer(i));
        triggerNewPage = true;
    }

    public Chapter(String s, int i)
    {
        this(new Paragraph(s), i);
    }

    public int type()
    {
        return 16;
    }

    public boolean isNestable()
    {
        return false;
    }

    private static final long serialVersionUID = 0x18dae9a4c867f2b1L;
}
