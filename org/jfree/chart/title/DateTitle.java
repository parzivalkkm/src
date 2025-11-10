// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateTitle.java

package org.jfree.chart.title;

import java.awt.*;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import org.jfree.ui.*;

// Referenced classes of package org.jfree.chart.title:
//            TextTitle, Title

public class DateTitle extends TextTitle
    implements Serializable
{

    public DateTitle()
    {
        this(1);
    }

    public DateTitle(int style)
    {
        this(style, Locale.getDefault(), new Font("Dialog", 0, 12), ((Paint) (Color.black)));
    }

    public DateTitle(int style, Locale locale, Font font, Paint paint)
    {
        this(style, locale, font, paint, RectangleEdge.BOTTOM, HorizontalAlignment.RIGHT, VerticalAlignment.CENTER, Title.DEFAULT_PADDING);
    }

    public DateTitle(int style, Locale locale, Font font, Paint paint, RectangleEdge position, HorizontalAlignment horizontalAlignment, VerticalAlignment verticalAlignment, 
            RectangleInsets padding)
    {
        super(DateFormat.getDateInstance(style, locale).format(new Date()), font, paint, position, horizontalAlignment, verticalAlignment, padding);
    }

    public void setDateFormat(int style, Locale locale)
    {
        setText(DateFormat.getDateInstance(style, locale).format(new Date()));
    }

    private static final long serialVersionUID = 0xf98a7180f726c2b7L;
}
