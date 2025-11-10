// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImageCache.scala

package org.graphstream.ui.util.swing;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.HashMap;
import scala.runtime.BoxedUnit;

public final class ImageCache$
{

    public HashMap imageCache()
    {
        return imageCache;
    }

    public BufferedImage dummy()
    {
        return dummy;
    }

    public void dummy_$eq(BufferedImage x$1)
    {
        dummy = x$1;
    }

    public void init()
    {
        BufferedImage img = new BufferedImage(16, 16, 1);
        java.awt.Graphics2D g2 = img.createGraphics();
        g2.setColor(Color.RED);
        g2.drawRect(0, 0, img.getWidth() - 1, img.getHeight() - 1);
        g2.drawLine(0, 0, img.getWidth() - 1, img.getHeight() - 1);
        g2.drawLine(0, img.getHeight() - 1, img.getWidth() - 1, 0);
        dummy_$eq(img);
    }

    public Option loadImage(String fileNameOrUrl)
    {
        return loadImage(fileNameOrUrl, false);
    }

    public Option loadImage(String fileNameOrUrl, boolean forceTryReload)
    {
        Option option = imageCache().get(fileNameOrUrl);
        None$.MODULE$;
        Option option1 = option;
        if(None$.MODULE$ != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(option1 == null) goto _L4; else goto _L3
_L2:
        option1;
        equals();
        JVM INSTR ifeq 114;
           goto _L4 _L3
_L4:
        URL url;
        BufferedImage image;
        url = getClass().getClassLoader().getResource(fileNameOrUrl);
        null;
        image = null;
        if(url != null) goto _L6; else goto _L5
_L5:
        URL url = new URL(fileNameOrUrl);
        image = ImageIO.read(url);
        imageCache().put(fileNameOrUrl, image);
          goto _L7
_L6:
        null;
        BufferedImage i = null;
        image = ImageIO.read(url);
        imageCache().put(fileNameOrUrl, image);
          goto _L7
_L3:
        Some some;
        BufferedImage bufferedimage;
        Object obj1;
        if(!(option instanceof Some))
            break MISSING_BLOCK_LABEL_187;
        some = (Some)option;
        obj1 = some.get();
        obj1;
        obj1;
        bufferedimage = dummy();
        JVM INSTR ifnonnull 151;
           goto _L8 _L9
_L8:
        break MISSING_BLOCK_LABEL_142;
_L9:
        break MISSING_BLOCK_LABEL_151;
        JVM INSTR pop ;
        if(bufferedimage != null)
            break MISSING_BLOCK_LABEL_180;
        break MISSING_BLOCK_LABEL_159;
        bufferedimage;
        equals();
        JVM INSTR ifeq 180;
           goto _L10 _L11
_L10:
        break MISSING_BLOCK_LABEL_159;
_L11:
        break MISSING_BLOCK_LABEL_180;
        if(forceTryReload)
        {
            imageCache().$minus$eq(fileNameOrUrl);
            obj = loadImage(fileNameOrUrl);
            break MISSING_BLOCK_LABEL_322;
        }
        Object obj;
        obj = some;
        break MISSING_BLOCK_LABEL_322;
        throw new MatchError(option);
        Exception exception;
        exception;
        exception.printStackTrace();
        BoxedUnit.UNIT;
        if(false) goto _L12; else goto _L7
_L12:
        image = ImageIO.read(new File(fileNameOrUrl));
        imageCache().put(fileNameOrUrl, image);
          goto _L7
        Exception exception1;
        exception1;
        image = dummy();
        imageCache().put(fileNameOrUrl, image);
        Logger.getLogger(getClass().getSimpleName()).log(Level.WARNING, (new StringOps(Predef$.MODULE$.augmentString("Cannot read image '%s'."))).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            fileNameOrUrl
        })))), exception1);
        BoxedUnit.UNIT;
_L7:
        JVM INSTR pop ;
        obj = new Some(image);
        return ((Option) (obj));
    }

    public BufferedImage dummyImage()
    {
        return dummy();
    }

    private ImageCache$()
    {
        Object _tmp = null;
        dummy = null;
        init();
    }

    public static final ImageCache$ MODULE$ = this;
    private final HashMap imageCache = new HashMap();
    private BufferedImage dummy;

    static 
    {
        new ImageCache$();
    }
}
