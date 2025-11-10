// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringListAppender.java

package ch.qos.logback.core.testUtil;

import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.Layout;
import java.util.ArrayList;
import java.util.List;

public class StringListAppender extends AppenderBase
{

    public StringListAppender()
    {
        strList = new ArrayList();
    }

    public void start()
    {
        strList.clear();
        if(layout == null || !layout.isStarted())
        {
            return;
        } else
        {
            super.start();
            return;
        }
    }

    public void stop()
    {
        super.stop();
    }

    protected void append(Object eventObject)
    {
        String res = layout.doLayout(eventObject);
        strList.add(res);
    }

    public Layout getLayout()
    {
        return layout;
    }

    public void setLayout(Layout layout)
    {
        this.layout = layout;
    }

    Layout layout;
    public List strList;
}
