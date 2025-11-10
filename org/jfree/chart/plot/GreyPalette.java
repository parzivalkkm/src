// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GreyPalette.java

package org.jfree.chart.plot;

import java.io.Serializable;

// Referenced classes of package org.jfree.chart.plot:
//            ColorPalette

/**
 * @deprecated Class GreyPalette is deprecated
 */

public class GreyPalette extends ColorPalette
    implements Serializable
{

    public GreyPalette()
    {
        initialize();
    }

    public void initialize()
    {
        setPaletteName("Grey");
        r = new int[256];
        g = new int[256];
        b = new int[256];
        r[0] = 255;
        g[0] = 255;
        b[0] = 255;
        r[1] = 0;
        g[1] = 0;
        b[1] = 0;
        for(int i = 2; i < 256; i++)
        {
            r[i] = i;
            g[i] = i;
            b[i] = i;
        }

    }

    private static final long serialVersionUID = 0xe290e73e331cd53dL;
}
