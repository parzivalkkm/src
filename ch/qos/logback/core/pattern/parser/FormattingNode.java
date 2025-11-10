// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FormattingNode.java

package ch.qos.logback.core.pattern.parser;

import ch.qos.logback.core.pattern.FormatInfo;

// Referenced classes of package ch.qos.logback.core.pattern.parser:
//            Node

public class FormattingNode extends Node
{

    FormattingNode(int type)
    {
        super(type);
    }

    FormattingNode(int type, Object value)
    {
        super(type, value);
    }

    public FormatInfo getFormatInfo()
    {
        return formatInfo;
    }

    public void setFormatInfo(FormatInfo formatInfo)
    {
        this.formatInfo = formatInfo;
    }

    public boolean equals(Object o)
    {
        if(!super.equals(o))
            return false;
        if(!(o instanceof FormattingNode))
        {
            return false;
        } else
        {
            FormattingNode r = (FormattingNode)o;
            return formatInfo == null ? r.formatInfo == null : formatInfo.equals(r.formatInfo);
        }
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = 31 * result + (formatInfo == null ? 0 : formatInfo.hashCode());
        return result;
    }

    FormatInfo formatInfo;
}
