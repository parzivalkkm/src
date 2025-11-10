// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalarEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            NodeEvent, ImplicitTuple, Event

public final class ScalarEvent extends NodeEvent
{

    public ScalarEvent(String anchor, String tag, ImplicitTuple implicit, String value, Mark startMark, Mark endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle style)
    {
        super(anchor, startMark, endMark);
        this.tag = tag;
        this.implicit = implicit;
        if(value == null)
            throw new NullPointerException("Value must be provided.");
        this.value = value;
        if(style == null)
        {
            throw new NullPointerException("Style must be provided.");
        } else
        {
            this.style = style;
            return;
        }
    }

    public String getTag()
    {
        return tag;
    }

    public org.yaml.snakeyaml.DumperOptions.ScalarStyle getScalarStyle()
    {
        return style;
    }

    public String getValue()
    {
        return value;
    }

    public ImplicitTuple getImplicit()
    {
        return implicit;
    }

    protected String getArguments()
    {
        return (new StringBuilder()).append(super.getArguments()).append(", tag=").append(tag).append(", ").append(implicit).append(", value=").append(value).toString();
    }

    public Event.ID getEventId()
    {
        return Event.ID.Scalar;
    }

    public boolean isPlain()
    {
        return style == org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN;
    }

    private final String tag;
    private final org.yaml.snakeyaml.DumperOptions.ScalarStyle style;
    private final String value;
    private final ImplicitTuple implicit;
}
