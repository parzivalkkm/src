// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HexBinaryAdapter.java

package javax.xml.bind.annotation.adapters;

import javax.xml.bind.DatatypeConverter;

// Referenced classes of package javax.xml.bind.annotation.adapters:
//            XmlAdapter

public final class HexBinaryAdapter extends XmlAdapter
{

    public HexBinaryAdapter()
    {
    }

    public byte[] unmarshal(String s)
    {
        if(s == null)
            return null;
        else
            return DatatypeConverter.parseHexBinary(s);
    }

    public String marshal(byte bytes[])
    {
        if(bytes == null)
            return null;
        else
            return DatatypeConverter.printHexBinary(bytes);
    }

    public volatile Object marshal(Object obj)
        throws Exception
    {
        return marshal((byte[])obj);
    }

    public volatile Object unmarshal(Object obj)
        throws Exception
    {
        return unmarshal((String)obj);
    }
}
