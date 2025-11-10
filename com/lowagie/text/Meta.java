// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            DocumentException, Element, ElementListener

public class Meta
    implements Element
{

    Meta(int i, String s)
    {
        type = i;
        content = new StringBuffer(s);
    }

    public Meta(String s, String s1)
    {
        type = getType(s);
        content = new StringBuffer(s1);
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            return elementlistener.add(this);
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return type;
    }

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public boolean isContent()
    {
        return false;
    }

    public boolean isNestable()
    {
        return false;
    }

    public StringBuffer append(String s)
    {
        return content.append(s);
    }

    public String getContent()
    {
        return content.toString();
    }

    public String getName()
    {
        switch(type)
        {
        case 2: // '\002'
            return "subject";

        case 3: // '\003'
            return "keywords";

        case 4: // '\004'
            return "author";

        case 1: // '\001'
            return "title";

        case 5: // '\005'
            return "producer";

        case 6: // '\006'
            return "creationdate";
        }
        return "unknown";
    }

    public static int getType(String s)
    {
        if("subject".equals(s))
            return 2;
        if("keywords".equals(s))
            return 3;
        if("author".equals(s))
            return 4;
        if("title".equals(s))
            return 1;
        if("producer".equals(s))
            return 5;
        return !"creationdate".equals(s) ? 0 : 6;
    }

    private int type;
    private StringBuffer content;
}
