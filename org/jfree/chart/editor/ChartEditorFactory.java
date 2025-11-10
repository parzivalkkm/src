// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartEditorFactory.java

package org.jfree.chart.editor;

import org.jfree.chart.JFreeChart;

// Referenced classes of package org.jfree.chart.editor:
//            ChartEditor

public interface ChartEditorFactory
{

    public abstract ChartEditor createEditor(JFreeChart jfreechart);
}
