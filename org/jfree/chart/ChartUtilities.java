// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChartUtilities.java

package org.jfree.chart;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.*;
import org.jfree.chart.encoders.EncoderUtil;
import org.jfree.chart.imagemap.ImageMapUtilities;
import org.jfree.chart.imagemap.OverLIBToolTipTagFragmentGenerator;
import org.jfree.chart.imagemap.StandardToolTipTagFragmentGenerator;
import org.jfree.chart.imagemap.StandardURLTagFragmentGenerator;
import org.jfree.chart.imagemap.ToolTipTagFragmentGenerator;
import org.jfree.chart.imagemap.URLTagFragmentGenerator;

// Referenced classes of package org.jfree.chart:
//            ChartFactory, ChartTheme, JFreeChart, ChartRenderingInfo

public abstract class ChartUtilities
{

    public ChartUtilities()
    {
    }

    public static void applyCurrentTheme(JFreeChart chart)
    {
        ChartFactory.getChartTheme().apply(chart);
    }

    public static void writeChartAsPNG(OutputStream out, JFreeChart chart, int width, int height)
        throws IOException
    {
        writeChartAsPNG(out, chart, width, height, null);
    }

    public static void writeChartAsPNG(OutputStream out, JFreeChart chart, int width, int height, boolean encodeAlpha, int compression)
        throws IOException
    {
        writeChartAsPNG(out, chart, width, height, null, encodeAlpha, compression);
    }

    public static void writeChartAsPNG(OutputStream out, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        if(chart == null)
        {
            throw new IllegalArgumentException("Null 'chart' argument.");
        } else
        {
            BufferedImage bufferedImage = chart.createBufferedImage(width, height, info);
            EncoderUtil.writeBufferedImage(bufferedImage, "png", out);
            return;
        }
    }

    public static void writeChartAsPNG(OutputStream out, JFreeChart chart, int width, int height, ChartRenderingInfo info, boolean encodeAlpha, int compression)
        throws IOException
    {
        if(out == null)
            throw new IllegalArgumentException("Null 'out' argument.");
        if(chart == null)
        {
            throw new IllegalArgumentException("Null 'chart' argument.");
        } else
        {
            BufferedImage chartImage = chart.createBufferedImage(width, height, 2, info);
            writeBufferedImageAsPNG(out, chartImage, encodeAlpha, compression);
            return;
        }
    }

    public static void writeScaledChartAsPNG(OutputStream out, JFreeChart chart, int width, int height, int widthScaleFactor, int heightScaleFactor)
        throws IOException
    {
        if(out == null)
            throw new IllegalArgumentException("Null 'out' argument.");
        if(chart == null)
            throw new IllegalArgumentException("Null 'chart' argument.");
        double desiredWidth = width * widthScaleFactor;
        double desiredHeight = height * heightScaleFactor;
        double defaultWidth = width;
        double defaultHeight = height;
        boolean scale = false;
        if(widthScaleFactor != 1 || heightScaleFactor != 1)
            scale = true;
        double scaleX = desiredWidth / defaultWidth;
        double scaleY = desiredHeight / defaultHeight;
        BufferedImage image = new BufferedImage((int)desiredWidth, (int)desiredHeight, 2);
        Graphics2D g2 = image.createGraphics();
        if(scale)
        {
            AffineTransform saved = g2.getTransform();
            g2.transform(AffineTransform.getScaleInstance(scaleX, scaleY));
            chart.draw(g2, new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, defaultWidth, defaultHeight), null, null);
            g2.setTransform(saved);
            g2.dispose();
        } else
        {
            chart.draw(g2, new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, defaultWidth, defaultHeight), null, null);
        }
        out.write(encodeAsPNG(image));
    }

    public static void saveChartAsPNG(File file, JFreeChart chart, int width, int height)
        throws IOException
    {
        saveChartAsPNG(file, chart, width, height, null);
    }

    public static void saveChartAsPNG(File file, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        OutputStream out;
        if(file == null)
            throw new IllegalArgumentException("Null 'file' argument.");
        out = new BufferedOutputStream(new FileOutputStream(file));
        writeChartAsPNG(out, chart, width, height, info);
        out.close();
        break MISSING_BLOCK_LABEL_59;
        Exception exception;
        exception;
        out.close();
        throw exception;
    }

    public static void saveChartAsPNG(File file, JFreeChart chart, int width, int height, ChartRenderingInfo info, boolean encodeAlpha, int compression)
        throws IOException
    {
        OutputStream out;
        if(file == null)
            throw new IllegalArgumentException("Null 'file' argument.");
        if(chart == null)
            throw new IllegalArgumentException("Null 'chart' argument.");
        out = new BufferedOutputStream(new FileOutputStream(file));
        writeChartAsPNG(out, chart, width, height, info, encodeAlpha, compression);
        out.close();
        break MISSING_BLOCK_LABEL_77;
        Exception exception;
        exception;
        out.close();
        throw exception;
    }

    public static void writeChartAsJPEG(OutputStream out, JFreeChart chart, int width, int height)
        throws IOException
    {
        writeChartAsJPEG(out, chart, width, height, ((ChartRenderingInfo) (null)));
    }

    public static void writeChartAsJPEG(OutputStream out, float quality, JFreeChart chart, int width, int height)
        throws IOException
    {
        writeChartAsJPEG(out, quality, chart, width, height, null);
    }

    public static void writeChartAsJPEG(OutputStream out, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        if(chart == null)
        {
            throw new IllegalArgumentException("Null 'chart' argument.");
        } else
        {
            BufferedImage image = chart.createBufferedImage(width, height, 1, info);
            EncoderUtil.writeBufferedImage(image, "jpeg", out);
            return;
        }
    }

    public static void writeChartAsJPEG(OutputStream out, float quality, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        if(chart == null)
        {
            throw new IllegalArgumentException("Null 'chart' argument.");
        } else
        {
            BufferedImage image = chart.createBufferedImage(width, height, 1, info);
            EncoderUtil.writeBufferedImage(image, "jpeg", out, quality);
            return;
        }
    }

    public static void saveChartAsJPEG(File file, JFreeChart chart, int width, int height)
        throws IOException
    {
        saveChartAsJPEG(file, chart, width, height, ((ChartRenderingInfo) (null)));
    }

    public static void saveChartAsJPEG(File file, float quality, JFreeChart chart, int width, int height)
        throws IOException
    {
        saveChartAsJPEG(file, quality, chart, width, height, null);
    }

    public static void saveChartAsJPEG(File file, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        OutputStream out;
        if(file == null)
            throw new IllegalArgumentException("Null 'file' argument.");
        if(chart == null)
            throw new IllegalArgumentException("Null 'chart' argument.");
        out = new BufferedOutputStream(new FileOutputStream(file));
        writeChartAsJPEG(out, chart, width, height, info);
        out.close();
        break MISSING_BLOCK_LABEL_73;
        Exception exception;
        exception;
        out.close();
        throw exception;
    }

    public static void saveChartAsJPEG(File file, float quality, JFreeChart chart, int width, int height, ChartRenderingInfo info)
        throws IOException
    {
        OutputStream out;
        if(file == null)
            throw new IllegalArgumentException("Null 'file' argument.");
        if(chart == null)
            throw new IllegalArgumentException("Null 'chart' argument.");
        out = new BufferedOutputStream(new FileOutputStream(file));
        writeChartAsJPEG(out, quality, chart, width, height, info);
        out.close();
        break MISSING_BLOCK_LABEL_75;
        Exception exception;
        exception;
        out.close();
        throw exception;
    }

    public static void writeBufferedImageAsJPEG(OutputStream out, BufferedImage image)
        throws IOException
    {
        writeBufferedImageAsJPEG(out, 0.75F, image);
    }

    public static void writeBufferedImageAsJPEG(OutputStream out, float quality, BufferedImage image)
        throws IOException
    {
        EncoderUtil.writeBufferedImage(image, "jpeg", out, quality);
    }

    public static void writeBufferedImageAsPNG(OutputStream out, BufferedImage image)
        throws IOException
    {
        EncoderUtil.writeBufferedImage(image, "png", out);
    }

    public static void writeBufferedImageAsPNG(OutputStream out, BufferedImage image, boolean encodeAlpha, int compression)
        throws IOException
    {
        EncoderUtil.writeBufferedImage(image, "png", out, compression, encodeAlpha);
    }

    public static byte[] encodeAsPNG(BufferedImage image)
        throws IOException
    {
        return EncoderUtil.encode(image, "png");
    }

    public static byte[] encodeAsPNG(BufferedImage image, boolean encodeAlpha, int compression)
        throws IOException
    {
        return EncoderUtil.encode(image, "png", compression, encodeAlpha);
    }

    public static void writeImageMap(PrintWriter writer, String name, ChartRenderingInfo info, boolean useOverLibForToolTips)
        throws IOException
    {
        ToolTipTagFragmentGenerator toolTipTagFragmentGenerator = null;
        if(useOverLibForToolTips)
            toolTipTagFragmentGenerator = new OverLIBToolTipTagFragmentGenerator();
        else
            toolTipTagFragmentGenerator = new StandardToolTipTagFragmentGenerator();
        ImageMapUtilities.writeImageMap(writer, name, info, toolTipTagFragmentGenerator, new StandardURLTagFragmentGenerator());
    }

    public static void writeImageMap(PrintWriter writer, String name, ChartRenderingInfo info, ToolTipTagFragmentGenerator toolTipTagFragmentGenerator, URLTagFragmentGenerator urlTagFragmentGenerator)
        throws IOException
    {
        writer.println(ImageMapUtilities.getImageMap(name, info, toolTipTagFragmentGenerator, urlTagFragmentGenerator));
    }

    public static String getImageMap(String name, ChartRenderingInfo info)
    {
        return ImageMapUtilities.getImageMap(name, info, new StandardToolTipTagFragmentGenerator(), new StandardURLTagFragmentGenerator());
    }

    public static String getImageMap(String name, ChartRenderingInfo info, ToolTipTagFragmentGenerator toolTipTagFragmentGenerator, URLTagFragmentGenerator urlTagFragmentGenerator)
    {
        return ImageMapUtilities.getImageMap(name, info, toolTipTagFragmentGenerator, urlTagFragmentGenerator);
    }
}
