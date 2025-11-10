// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharactersEvent.java

package com.sun.xml.fastinfoset.stax.events;

import com.sun.xml.fastinfoset.org.apache.xerces.util.XMLChar;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.Characters;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase, Util

public class CharactersEvent extends EventBase
    implements Characters
{

    public CharactersEvent()
    {
        super(4);
        isCData = false;
        isSpace = false;
        isIgnorable = false;
        needtoCheck = true;
    }

    public CharactersEvent(String data)
    {
        super(4);
        isCData = false;
        isSpace = false;
        isIgnorable = false;
        needtoCheck = true;
        _text = data;
    }

    public CharactersEvent(String data, boolean isCData)
    {
        super(4);
        this.isCData = false;
        isSpace = false;
        isIgnorable = false;
        needtoCheck = true;
        _text = data;
        this.isCData = isCData;
    }

    public String getData()
    {
        return _text;
    }

    public void setData(String data)
    {
        _text = data;
    }

    public boolean isCData()
    {
        return isCData;
    }

    public String toString()
    {
        if(isCData)
            return (new StringBuilder()).append("<![CDATA[").append(_text).append("]]>").toString();
        else
            return _text;
    }

    public boolean isIgnorableWhiteSpace()
    {
        return isIgnorable;
    }

    public boolean isWhiteSpace()
    {
        if(needtoCheck)
        {
            checkWhiteSpace();
            needtoCheck = false;
        }
        return isSpace;
    }

    public void setSpace(boolean isSpace)
    {
        this.isSpace = isSpace;
        needtoCheck = false;
    }

    public void setIgnorable(boolean isIgnorable)
    {
        this.isIgnorable = isIgnorable;
        setEventType(6);
    }

    private void checkWhiteSpace()
    {
        if(!Util.isEmptyString(_text))
        {
            isSpace = true;
            int i = 0;
            do
            {
                if(i >= _text.length())
                    break;
                if(!XMLChar.isSpace(_text.charAt(i)))
                {
                    isSpace = false;
                    break;
                }
                i++;
            } while(true);
        }
    }

    private String _text;
    private boolean isCData;
    private boolean isSpace;
    private boolean isIgnorable;
    private boolean needtoCheck;
}
