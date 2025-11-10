// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessingInstructionEvent.java

package com.sun.xml.fastinfoset.stax.events;

import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.events.ProcessingInstruction;

// Referenced classes of package com.sun.xml.fastinfoset.stax.events:
//            EventBase

public class ProcessingInstructionEvent extends EventBase
    implements ProcessingInstruction
{

    public ProcessingInstructionEvent()
    {
        init();
    }

    public ProcessingInstructionEvent(String targetName, String data)
    {
        this.targetName = targetName;
        _data = data;
        init();
    }

    protected void init()
    {
        setEventType(3);
    }

    public String getTarget()
    {
        return targetName;
    }

    public void setTarget(String targetName)
    {
        this.targetName = targetName;
    }

    public void setData(String data)
    {
        _data = data;
    }

    public String getData()
    {
        return _data;
    }

    public String toString()
    {
        if(_data != null && targetName != null)
            return (new StringBuilder()).append("<?").append(targetName).append(" ").append(_data).append("?>").toString();
        if(targetName != null)
            return (new StringBuilder()).append("<?").append(targetName).append("?>").toString();
        if(_data != null)
            return (new StringBuilder()).append("<?").append(_data).append("?>").toString();
        else
            return "<??>";
    }

    private String targetName;
    private String _data;
}
