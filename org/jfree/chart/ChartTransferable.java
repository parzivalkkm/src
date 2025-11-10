// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartTransferable.java

package org.jfree.chart;

import java.awt.Graphics2D;
import java.awt.datatransfer.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

// Referenced classes of package org.jfree.chart:
//            JFreeChart

public class ChartTransferable
    implements Transferable
{

    public ChartTransferable(JFreeChart chart, int width, int height)
    {
        this(chart, width, height, true);
    }

    public ChartTransferable(JFreeChart chart, int width, int height, boolean cloneData)
    {
        this(chart, width, height, 0, 0, 0x7fffffff, 0x7fffffff, true);
    }

    public ChartTransferable(JFreeChart chart, int width, int height, int minDrawW, int minDrawH, int maxDrawW, int maxDrawH, 
            boolean cloneData)
    {
        imageFlavor = new DataFlavor("image/x-java-image; class=java.awt.Image", "Image");
        try
        {
            this.chart = (JFreeChart)chart.clone();
        }
        catch(CloneNotSupportedException e)
        {
            this.chart = chart;
        }
        this.width = width;
        this.height = height;
        minDrawWidth = minDrawW;
        minDrawHeight = minDrawH;
        maxDrawWidth = maxDrawW;
        maxDrawHeight = maxDrawH;
    }

    public DataFlavor[] getTransferDataFlavors()
    {
        return (new DataFlavor[] {
            imageFlavor
        });
    }

    public boolean isDataFlavorSupported(DataFlavor flavor)
    {
        return imageFlavor.equals(flavor);
    }

    public Object getTransferData(DataFlavor flavor)
        throws UnsupportedFlavorException, IOException
    {
        if(imageFlavor.equals(flavor))
            return createBufferedImage(chart, width, height, minDrawWidth, minDrawHeight, maxDrawWidth, maxDrawHeight);
        else
            throw new UnsupportedFlavorException(flavor);
    }

    private BufferedImage createBufferedImage(JFreeChart chart, int w, int h, int minDrawW, int minDrawH, int maxDrawW, int maxDrawH)
    {
        BufferedImage image = new BufferedImage(w, h, 2);
        Graphics2D g2 = image.createGraphics();
        boolean scale = false;
        double drawWidth = w;
        double drawHeight = h;
        double scaleX = 1.0D;
        double scaleY = 1.0D;
        if(drawWidth < (double)minDrawW)
        {
            scaleX = drawWidth / (double)minDrawW;
            drawWidth = minDrawW;
            scale = true;
        } else
        if(drawWidth > (double)maxDrawW)
        {
            scaleX = drawWidth / (double)maxDrawW;
            drawWidth = maxDrawW;
            scale = true;
        }
        if(drawHeight < (double)minDrawH)
        {
            scaleY = drawHeight / (double)minDrawH;
            drawHeight = minDrawH;
            scale = true;
        } else
        if(drawHeight > (double)maxDrawH)
        {
            scaleY = drawHeight / (double)maxDrawH;
            drawHeight = maxDrawH;
            scale = true;
        }
        Rectangle2D chartArea = new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, drawWidth, drawHeight);
        if(scale)
        {
            AffineTransform st = AffineTransform.getScaleInstance(scaleX, scaleY);
            g2.transform(st);
        }
        chart.draw(g2, chartArea, null, null);
        g2.dispose();
        return image;
    }

    final DataFlavor imageFlavor;
    private JFreeChart chart;
    private int width;
    private int height;
    private int minDrawWidth;
    private int minDrawHeight;
    private int maxDrawWidth;
    private int maxDrawHeight;
}
