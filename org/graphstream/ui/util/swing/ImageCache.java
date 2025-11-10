// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageCache.scala

package org.graphstream.ui.util.swing;

import java.awt.image.BufferedImage;
import scala.Option;

// Referenced classes of package org.graphstream.ui.util.swing:
//            ImageCache$

public final class ImageCache
{

    public static BufferedImage dummyImage()
    {
        return ImageCache$.MODULE$.dummyImage();
    }

    public static Option loadImage(String s, boolean flag)
    {
        return ImageCache$.MODULE$.loadImage(s, flag);
    }

    public static Option loadImage(String s)
    {
        return ImageCache$.MODULE$.loadImage(s);
    }
}
