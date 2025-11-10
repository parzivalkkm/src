// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventLocation.java

package com.sun.xml.fastinfoset.stax;

import javax.xml.stream.Location;

public class EventLocation
    implements Location
{

    EventLocation()
    {
        _systemId = null;
        _publicId = null;
        _column = -1;
        _line = -1;
        _charOffset = -1;
    }

    public static Location getNilLocation()
    {
        return new EventLocation();
    }

    public int getLineNumber()
    {
        return _line;
    }

    public int getColumnNumber()
    {
        return _column;
    }

    public int getCharacterOffset()
    {
        return _charOffset;
    }

    public String getPublicId()
    {
        return _publicId;
    }

    public String getSystemId()
    {
        return _systemId;
    }

    public void setLineNumber(int line)
    {
        _line = line;
    }

    public void setColumnNumber(int col)
    {
        _column = col;
    }

    public void setCharacterOffset(int offset)
    {
        _charOffset = offset;
    }

    public void setPublicId(String id)
    {
        _publicId = id;
    }

    public void setSystemId(String id)
    {
        _systemId = id;
    }

    public String toString()
    {
        StringBuffer sbuffer = new StringBuffer();
        sbuffer.append((new StringBuilder()).append("Line number = ").append(_line).toString());
        sbuffer.append("\n");
        sbuffer.append((new StringBuilder()).append("Column number = ").append(_column).toString());
        sbuffer.append("\n");
        sbuffer.append((new StringBuilder()).append("System Id = ").append(_systemId).toString());
        sbuffer.append("\n");
        sbuffer.append((new StringBuilder()).append("Public Id = ").append(_publicId).toString());
        sbuffer.append("\n");
        sbuffer.append((new StringBuilder()).append("CharacterOffset = ").append(_charOffset).toString());
        sbuffer.append("\n");
        return sbuffer.toString();
    }

    String _systemId;
    String _publicId;
    int _column;
    int _line;
    int _charOffset;
}
