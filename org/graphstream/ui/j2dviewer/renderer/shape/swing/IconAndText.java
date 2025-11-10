// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.Option;
import scala.Some;
import scala.math.package$;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            IconAndText$, TextBox

public abstract class IconAndText
{
    public static class IconAtLeftAndText extends IconAndText
    {

        public BufferedImage icon()
        {
            return icon;
        }

        public void icon_$eq(BufferedImage x$1)
        {
            icon = x$1;
        }

        public void setText(Backend backend, String text)
        {
            text().setText(text, backend);
        }

        public void setIcon(Backend backend, String url)
        {
            Option option = ImageCache$.MODULE$.loadImage(url);
            BufferedImage bufferedimage;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                bufferedimage = (BufferedImage)some.get();
            } else
            {
                bufferedimage = ImageCache$.MODULE$.dummyImage();
            }
            icon_$eq(bufferedimage);
        }

        public void render(Backend backend, Camera camera, double xLeft, double yBottom)
        {
            Graphics2D g = backend.graphics2D();
            Object _tmp = null;
            g.drawImage(icon(), new AffineTransform(1.0D, 0.0D, 0.0D, 1.0D, offx() + xLeft, ((offy() + (yBottom - height() / (double)2)) - (double)(icon().getHeight() / 2)) + pady()), null);
            double th = text().ascent() + text().descent();
            double dh = (double)icon().getHeight() <= th ? 0.0D : ((double)icon().getHeight() - th) / 2D;
            text().render(backend, offx() + xLeft + (double)icon().getWidth() + (double)5, (offy() + yBottom) - dh - descent());
        }

        public double width()
        {
            Object _tmp = null;
            return text().width() + (double)icon().getWidth(null) + (double)5 + padx() * (double)2;
        }

        public double height()
        {
            Object _tmp = null;
            return package$.MODULE$.max(icon().getHeight(null), text().ascent() + text().descent()) + pady() * (double)2;
        }

        private BufferedImage icon;

        public IconAtLeftAndText(BufferedImage icon, TextBox text, double offx, double offy, double padx, double pady)
        {
            this.icon = icon;
            super(text, offx, offy, padx, pady);
        }
    }

    public static class IconAndTextOnlyText extends IconAndText
    {

        public void setText(Backend backend, String text)
        {
            text().setText(text, backend);
        }

        public void setIcon(Backend backend1, String s)
        {
        }

        public void render(Backend backend, Camera camera, double xLeft, double yBottom)
        {
            text().render(backend, offx() + xLeft, (offy() + yBottom) - descent());
        }

        public double width()
        {
            return text().width() + padx() * (double)2;
        }

        public double height()
        {
            return text().ascent() + text().descent() + pady() * (double)2;
        }

        public IconAndTextOnlyText(TextBox text, double offx, double offy, double padx, 
                double pady)
        {
            super(text, offx, offy, padx, pady);
        }
    }


    public static IconAndText apply(Style style, Camera camera, GraphicElement graphicelement)
    {
        return IconAndText$.MODULE$.apply(style, camera, graphicelement);
    }

    public TextBox text()
    {
        return text;
    }

    public double offx()
    {
        return offx;
    }

    public double offy()
    {
        return offy;
    }

    public double padx()
    {
        return padx;
    }

    public double pady()
    {
        return pady;
    }

    public abstract void setText(Backend backend, String s);

    public abstract void setIcon(Backend backend, String s);

    public abstract void render(Backend backend, Camera camera, double d, double d1);

    public abstract double width();

    public abstract double height();

    public double descent()
    {
        return text().descent();
    }

    public double ascent()
    {
        return text().ascent();
    }

    public IconAndText(TextBox text, double offx, double offy, double padx, 
            double pady)
    {
        this.text = text;
        this.offx = offx;
        this.offy = offy;
        this.padx = padx;
        this.pady = pady;
        super();
    }

    private final TextBox text;
    private final double offx;
    private final double offy;
    private final double padx;
    private final double pady;
}
