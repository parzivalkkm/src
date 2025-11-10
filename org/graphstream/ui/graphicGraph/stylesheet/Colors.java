// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Colors.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;

public class Colors extends ArrayList
{

    public Colors()
    {
    }

    public Colors(Colors others)
    {
        Color color;
        for(Iterator i$ = others.iterator(); i$.hasNext(); add(color))
            color = (Color)i$.next();

    }

    private static final long serialVersionUID = 0x9bd42f7708283e76L;
}
