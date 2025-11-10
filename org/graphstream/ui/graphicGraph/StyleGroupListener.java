// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleGroupListener.java

package org.graphstream.ui.graphicGraph;

import org.graphstream.graph.Element;

// Referenced classes of package org.graphstream.ui.graphicGraph:
//            StyleGroup

public interface StyleGroupListener
{

    public abstract void elementStyleChanged(Element element, StyleGroup stylegroup, StyleGroup stylegroup1);
}
