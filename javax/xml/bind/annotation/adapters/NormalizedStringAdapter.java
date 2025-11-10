// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalizedStringAdapter.java

package javax.xml.bind.annotation.adapters;


// Referenced classes of package javax.xml.bind.annotation.adapters:
//            XmlAdapter

public final class NormalizedStringAdapter extends XmlAdapter
{

    public NormalizedStringAdapter()
    {
    }

    public String unmarshal(String text)
    {
        if(text == null)
            return null;
        int i;
        for(i = text.length() - 1; i >= 0 && !isWhiteSpaceExceptSpace(text.charAt(i)); i--);
        if(i < 0)
            return text;
        char buf[] = text.toCharArray();
        buf[i--] = ' ';
        for(; i >= 0; i--)
            if(isWhiteSpaceExceptSpace(buf[i]))
                buf[i] = ' ';

        return new String(buf);
    }

    public String marshal(String s)
    {
        return s;
    }

    protected static boolean isWhiteSpaceExceptSpace(char ch)
    {
        if(ch >= ' ')
            return false;
        else
            return ch == '\t' || ch == '\n' || ch == '\r';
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
