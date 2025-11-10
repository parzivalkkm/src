// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollapsedStringAdapter.java

package javax.xml.bind.annotation.adapters;


// Referenced classes of package javax.xml.bind.annotation.adapters:
//            XmlAdapter

public class CollapsedStringAdapter extends XmlAdapter
{

    public CollapsedStringAdapter()
    {
    }

    public String unmarshal(String text)
    {
        if(text == null)
            return null;
        int len = text.length();
        int s;
        for(s = 0; s < len && !isWhiteSpace(text.charAt(s)); s++);
        if(s == len)
            return text;
        StringBuilder result = new StringBuilder(len);
        if(s != 0)
        {
            for(int i = 0; i < s; i++)
                result.append(text.charAt(i));

            result.append(' ');
        }
        boolean inStripMode = true;
        for(int i = s + 1; i < len; i++)
        {
            char ch = text.charAt(i);
            boolean b = isWhiteSpace(ch);
            if(inStripMode && b)
                continue;
            inStripMode = b;
            if(inStripMode)
                result.append(' ');
            else
                result.append(ch);
        }

        len = result.length();
        if(len > 0 && result.charAt(len - 1) == ' ')
            result.setLength(len - 1);
        return result.toString();
    }

    public String marshal(String s)
    {
        return s;
    }

    protected static boolean isWhiteSpace(char ch)
    {
        if(ch > ' ')
            return false;
        else
            return ch == '\t' || ch == '\n' || ch == '\r' || ch == ' ';
    }

    public volatile Object marshal(Object obj)
        throws Exception
    {
        return marshal((String)obj);
    }

    public volatile Object unmarshal(Object obj)
        throws Exception
    {
        return unmarshal((String)obj);
    }
}
