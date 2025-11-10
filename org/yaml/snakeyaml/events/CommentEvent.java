// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.comments.CommentType;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public final class CommentEvent extends Event
{

    public CommentEvent(CommentType type, String value, Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
        if(type == null)
            throw new NullPointerException("Event Type must be provided.");
        this.type = type;
        if(value == null)
        {
            throw new NullPointerException("Value must be provided.");
        } else
        {
            this.value = value;
            return;
        }
    }

    public String getValue()
    {
        return value;
    }

    public CommentType getCommentType()
    {
        return type;
    }

    protected String getArguments()
    {
        return (new StringBuilder()).append(super.getArguments()).append("type=").append(type).append(", value=").append(value).toString();
    }

    public Event.ID getEventId()
    {
        return Event.ID.Comment;
    }

    private final CommentType type;
    private final String value;
}
