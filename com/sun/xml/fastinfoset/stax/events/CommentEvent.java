// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentEvent.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.Comment;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class CommentEvent extends EventBase
    implements Comment
{

    public CommentEvent()
    {
        super(5);
    }

    public CommentEvent(String text)
    {
        this();
        _text = text;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<!--").append(_text).append("-->").toString();
    }

    public String getText()
    {
        return _text;
    }

    public void setText(String text)
    {
        _text = text;
    }

    private String _text;
}
