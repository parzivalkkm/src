// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentLine.java

package org.yaml.snakeyaml.comments;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.CommentEvent;

// Referenced classes of package org.yaml.snakeyaml.comments:
//            CommentType

public class CommentLine
{

    public CommentLine(CommentEvent event)
    {
        this(event.getStartMark(), event.getEndMark(), event.getValue(), event.getCommentType());
    }

    public CommentLine(Mark startMark, Mark endMark, String value, CommentType commentType)
    {
        this.startMark = startMark;
        this.endMark = endMark;
        this.value = value;
        this.commentType = commentType;
    }

    public Mark getEndMark()
    {
        return endMark;
    }

    public Mark getStartMark()
    {
        return startMark;
    }

    public CommentType getCommentType()
    {
        return commentType;
    }

    public String getValue()
    {
        return value;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(getClass().getName()).append(" (type=").append(getCommentType()).append(", value=").append(getValue()).append(")>").toString();
    }

    private final Mark startMark;
    private final Mark endMark;
    private final String value;
    private final CommentType commentType;
}
