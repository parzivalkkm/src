// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleSheetListener.java

package org.graphstream.ui.graphicGraph.stylesheet;


// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            Rule

public interface StyleSheetListener
{

    public abstract void styleAdded(Rule rule, Rule rule1);

    public abstract void styleSheetCleared();
}
