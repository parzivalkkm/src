// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.internal.PolylineShape;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.MediaTracker;
import java.awt.Paint;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.TexturePaint;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextAttribute;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ColorModel;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.io.ByteArrayOutputStream;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.stream.ImageOutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfGState, DefaultFontMapper, PdfAction, BaseFont, 
//            ByteBuffer, PdfShadingPattern, PdfContentByte, FontMapper, 
//            PdfShading, PdfPatternPainter

public class PdfGraphics2D extends Graphics2D
{
    public static class HyperLinkKey extends java.awt.RenderingHints.Key
    {

        public boolean isCompatibleValue(Object obj)
        {
            return true;
        }

        public String toString()
        {
            return "HyperLinkKey";
        }

        public static final HyperLinkKey KEY_INSTANCE = new HyperLinkKey(9999);
        public static final Object VALUE_HYPERLINKKEY_OFF = "0";


        protected HyperLinkKey(int i)
        {
            super(i);
        }
    }

    private static class FakeComponent extends Component
    {

        private static final long serialVersionUID = 0x5983b4db5e35896eL;

        private FakeComponent()
        {
        }

    }


    private PdfGraphics2D()
    {
        strokeOne = new BasicStroke(1.0F);
        rhints = new RenderingHints(null);
        disposeCalled = false;
        kid = false;
        dg2 = (new BufferedImage(2, 2, 1)).createGraphics();
        onlyShapes = false;
        fillGState = new PdfGState[256];
        strokeGState = new PdfGState[256];
        currentFillGState = 255;
        currentStrokeGState = 255;
        convertImagesToJPEG = false;
        jpegQuality = 0.95F;
        dg2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        setRenderingHint(HyperLinkKey.KEY_INSTANCE, HyperLinkKey.VALUE_HYPERLINKKEY_OFF);
    }

    PdfGraphics2D(PdfContentByte pdfcontentbyte, float f, float f1, FontMapper fontmapper, boolean flag, boolean flag1, float f2)
    {
        strokeOne = new BasicStroke(1.0F);
        rhints = new RenderingHints(null);
        disposeCalled = false;
        kid = false;
        dg2 = (new BufferedImage(2, 2, 1)).createGraphics();
        onlyShapes = false;
        fillGState = new PdfGState[256];
        strokeGState = new PdfGState[256];
        currentFillGState = 255;
        currentStrokeGState = 255;
        convertImagesToJPEG = false;
        jpegQuality = 0.95F;
        dg2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        setRenderingHint(HyperLinkKey.KEY_INSTANCE, HyperLinkKey.VALUE_HYPERLINKKEY_OFF);
        convertImagesToJPEG = flag1;
        jpegQuality = f2;
        onlyShapes = flag;
        transform = new AffineTransform();
        baseFonts = new HashMap();
        if(!flag)
        {
            fontMapper = fontmapper;
            if(fontMapper == null)
                fontMapper = new DefaultFontMapper();
        }
        paint = Color.black;
        background = Color.white;
        setFont(new Font("sanserif", 0, 12));
        cb = pdfcontentbyte;
        pdfcontentbyte.saveState();
        width = f;
        height = f1;
        clip = new Area(new java.awt.geom.Rectangle2D.Float(0.0F, 0.0F, f, f1));
        clip(clip);
        originalStroke = stroke = oldStroke = strokeOne;
        setStrokeDiff(stroke, null);
        pdfcontentbyte.saveState();
    }

    public void draw(Shape shape)
    {
        followPath(shape, 2);
    }

    public boolean drawImage(Image image, AffineTransform affinetransform, ImageObserver imageobserver)
    {
        return drawImage(image, ((Image) (null)), affinetransform, null, imageobserver);
    }

    public void drawImage(BufferedImage bufferedimage, BufferedImageOp bufferedimageop, int i, int j)
    {
        BufferedImage bufferedimage1 = bufferedimage;
        if(bufferedimageop != null)
        {
            bufferedimage1 = bufferedimageop.createCompatibleDestImage(bufferedimage, bufferedimage.getColorModel());
            bufferedimage1 = bufferedimageop.filter(bufferedimage, bufferedimage1);
        }
        drawImage(((Image) (bufferedimage1)), i, j, ((ImageObserver) (null)));
    }

    public void drawRenderedImage(RenderedImage renderedimage, AffineTransform affinetransform)
    {
        BufferedImage bufferedimage = null;
        if(renderedimage instanceof BufferedImage)
        {
            bufferedimage = (BufferedImage)renderedimage;
        } else
        {
            ColorModel colormodel = renderedimage.getColorModel();
            int i = renderedimage.getWidth();
            int j = renderedimage.getHeight();
            java.awt.image.WritableRaster writableraster = colormodel.createCompatibleWritableRaster(i, j);
            boolean flag = colormodel.isAlphaPremultiplied();
            Hashtable hashtable = new Hashtable();
            String as[] = renderedimage.getPropertyNames();
            if(as != null)
            {
                for(int k = 0; k < as.length; k++)
                    hashtable.put(as[k], renderedimage.getProperty(as[k]));

            }
            BufferedImage bufferedimage1 = new BufferedImage(colormodel, writableraster, flag, hashtable);
            renderedimage.copyData(writableraster);
            bufferedimage = bufferedimage1;
        }
        drawImage(bufferedimage, affinetransform, null);
    }

    public void drawRenderableImage(RenderableImage renderableimage, AffineTransform affinetransform)
    {
        drawRenderedImage(renderableimage.createDefaultRendering(), affinetransform);
    }

    public void drawString(String s, int i, int j)
    {
        drawString(s, i, j);
    }

    public static double asPoints(double d, int i)
    {
        return (d * (double)i) / 1000D;
    }

    protected void doAttributes(AttributedCharacterIterator attributedcharacteriterator)
    {
        underline = false;
        Set set = attributedcharacteriterator.getAttributes().keySet();
        Iterator iterator = set.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.text.AttributedCharacterIterator.Attribute attribute = (java.text.AttributedCharacterIterator.Attribute)iterator.next();
            if(attribute instanceof TextAttribute)
            {
                TextAttribute textattribute = (TextAttribute)attribute;
                if(textattribute.equals(TextAttribute.FONT))
                {
                    Font font1 = (Font)attributedcharacteriterator.getAttributes().get(textattribute);
                    setFont(font1);
                } else
                if(textattribute.equals(TextAttribute.UNDERLINE))
                {
                    if(attributedcharacteriterator.getAttributes().get(textattribute) == TextAttribute.UNDERLINE_ON)
                        underline = true;
                } else
                if(textattribute.equals(TextAttribute.SIZE))
                {
                    Object obj = attributedcharacteriterator.getAttributes().get(textattribute);
                    if(obj instanceof Integer)
                    {
                        int i = ((Integer)obj).intValue();
                        setFont(getFont().deriveFont(getFont().getStyle(), i));
                    } else
                    if(obj instanceof Float)
                    {
                        float f = ((Float)obj).floatValue();
                        setFont(getFont().deriveFont(getFont().getStyle(), f));
                    }
                } else
                if(textattribute.equals(TextAttribute.FOREGROUND))
                    setColor((Color)attributedcharacteriterator.getAttributes().get(textattribute));
                else
                if(textattribute.equals(TextAttribute.FAMILY))
                {
                    Font font2 = getFont();
                    Map map = font2.getAttributes();
                    map.put(TextAttribute.FAMILY, attributedcharacteriterator.getAttributes().get(textattribute));
                    setFont(font2.deriveFont(map));
                } else
                if(textattribute.equals(TextAttribute.POSTURE))
                {
                    Font font3 = getFont();
                    Map map1 = font3.getAttributes();
                    map1.put(TextAttribute.POSTURE, attributedcharacteriterator.getAttributes().get(textattribute));
                    setFont(font3.deriveFont(map1));
                } else
                if(textattribute.equals(TextAttribute.WEIGHT))
                {
                    Font font4 = getFont();
                    Map map2 = font4.getAttributes();
                    map2.put(TextAttribute.WEIGHT, attributedcharacteriterator.getAttributes().get(textattribute));
                    setFont(font4.deriveFont(map2));
                }
            }
        } while(true);
    }

    public void drawString(String s, float f, float f1)
    {
        if(s.length() == 0)
            return;
        setFillPaint();
        if(onlyShapes)
        {
            drawGlyphVector(font.layoutGlyphVector(getFontRenderContext(), s.toCharArray(), 0, s.length(), 0), f, f1);
        } else
        {
            boolean flag = false;
            AffineTransform affinetransform = getTransform();
            AffineTransform affinetransform1 = getTransform();
            affinetransform1.translate(f, f1);
            affinetransform1.concatenate(font.getTransform());
            setTransform(affinetransform1);
            AffineTransform affinetransform2 = normalizeMatrix();
            AffineTransform affinetransform3 = AffineTransform.getScaleInstance(1.0D, -1D);
            affinetransform2.concatenate(affinetransform3);
            double ad[] = new double[6];
            affinetransform2.getMatrix(ad);
            cb.beginText();
            cb.setFontAndSize(baseFont, fontSize);
            if(font.isItalic() && font.getFontName().equals(font.getName()))
            {
                float f2 = baseFont.getFontDescriptor(4, 1000F);
                float f3 = font.getItalicAngle();
                if(f3 == 0.0F)
                    f3 = 15F;
                else
                    f3 = -f3;
                if(f2 == 0.0F)
                    ad[2] = f3 / 100F;
            }
            cb.setTextMatrix((float)ad[0], (float)ad[1], (float)ad[2], (float)ad[3], (float)ad[4], (float)ad[5]);
            Float float1 = (Float)font.getAttributes().get(TextAttribute.WIDTH);
            float1 = float1 != null ? float1 : TextAttribute.WIDTH_REGULAR;
            if(!TextAttribute.WIDTH_REGULAR.equals(float1))
                cb.setHorizontalScaling(100F / float1.floatValue());
            if(baseFont.getPostscriptFontName().toLowerCase().indexOf("bold") < 0)
            {
                Float float2 = (Float)font.getAttributes().get(TextAttribute.WEIGHT);
                if(float2 == null)
                    float2 = font.isBold() ? TextAttribute.WEIGHT_BOLD : TextAttribute.WEIGHT_REGULAR;
                if((font.isBold() || float2.floatValue() >= TextAttribute.WEIGHT_SEMIBOLD.floatValue()) && font.getFontName().equals(font.getName()))
                {
                    float f4 = (font.getSize2D() * (float2.floatValue() - TextAttribute.WEIGHT_REGULAR.floatValue())) / 30F;
                    if(f4 != 1.0F && (realPaint instanceof Color))
                    {
                        cb.setTextRenderingMode(2);
                        cb.setLineWidth(f4);
                        Color color = (Color)realPaint;
                        int i = color.getAlpha();
                        if(i != currentStrokeGState)
                        {
                            currentStrokeGState = i;
                            PdfGState pdfgstate = strokeGState[i];
                            if(pdfgstate == null)
                            {
                                pdfgstate = new PdfGState();
                                pdfgstate.setStrokeOpacity((float)i / 255F);
                                strokeGState[i] = pdfgstate;
                            }
                            cb.setGState(pdfgstate);
                        }
                        cb.setColorStroke(color);
                        flag = true;
                    }
                }
            }
            double d = 0.0D;
            if(font.getSize2D() > 0.0F)
            {
                float f5 = 1000F / font.getSize2D();
                Font font1 = font.deriveFont(AffineTransform.getScaleInstance(f5, f5));
                d = font1.getStringBounds(s, getFontRenderContext()).getWidth();
                if(font1.isTransformed())
                    d /= f5;
            }
            Object obj = getRenderingHint(HyperLinkKey.KEY_INSTANCE);
            if(obj != null && !obj.equals(HyperLinkKey.VALUE_HYPERLINKKEY_OFF))
            {
                float f6 = 1000F / font.getSize2D();
                Font font2 = font.deriveFont(AffineTransform.getScaleInstance(f6, f6));
                double d2 = font2.getStringBounds(s, getFontRenderContext()).getHeight();
                if(font2.isTransformed())
                    d2 /= f6;
                double d3 = cb.getXTLM();
                double d4 = cb.getYTLM();
                PdfAction pdfaction = new PdfAction(obj.toString());
                cb.setAction(pdfaction, (float)d3, (float)d4, (float)(d3 + d), (float)(d4 + d2));
            }
            if(s.length() > 1)
            {
                float f7 = ((float)d - baseFont.getWidthPoint(s, fontSize)) / (float)(s.length() - 1);
                cb.setCharacterSpacing(f7);
            }
            cb.showText(s);
            if(s.length() > 1)
                cb.setCharacterSpacing(0.0F);
            if(!TextAttribute.WIDTH_REGULAR.equals(float1))
                cb.setHorizontalScaling(100F);
            if(flag)
                cb.setTextRenderingMode(0);
            cb.endText();
            setTransform(affinetransform);
            if(underline)
            {
                int j = 50;
                double d1 = asPoints(j, (int)fontSize);
                Stroke stroke1 = originalStroke;
                setStroke(new BasicStroke((float)d1));
                f1 = (float)((double)f1 + asPoints(j, (int)fontSize));
                java.awt.geom.Line2D.Double double1 = new java.awt.geom.Line2D.Double(f, f1, d + (double)f, f1);
                draw(double1);
                setStroke(stroke1);
            }
        }
    }

    public void drawString(AttributedCharacterIterator attributedcharacteriterator, int i, int j)
    {
        drawString(attributedcharacteriterator, i, j);
    }

    public void drawString(AttributedCharacterIterator attributedcharacteriterator, float f, float f1)
    {
        StringBuffer stringbuffer = new StringBuffer(attributedcharacteriterator.getEndIndex());
        for(char c = attributedcharacteriterator.first(); c != '\uFFFF'; c = attributedcharacteriterator.next())
        {
            if(attributedcharacteriterator.getIndex() == attributedcharacteriterator.getRunStart())
            {
                if(stringbuffer.length() > 0)
                {
                    drawString(stringbuffer.toString(), f, f1);
                    FontMetrics fontmetrics = getFontMetrics();
                    f = (float)((double)f + fontmetrics.getStringBounds(stringbuffer.toString(), this).getWidth());
                    stringbuffer.delete(0, stringbuffer.length());
                }
                doAttributes(attributedcharacteriterator);
            }
            stringbuffer.append(c);
        }

        drawString(stringbuffer.toString(), f, f1);
        underline = false;
    }

    public void drawGlyphVector(GlyphVector glyphvector, float f, float f1)
    {
        Shape shape = glyphvector.getOutline(f, f1);
        fill(shape);
    }

    public void fill(Shape shape)
    {
        followPath(shape, 1);
    }

    public boolean hit(Rectangle rectangle, Shape shape, boolean flag)
    {
        if(flag)
            shape = stroke.createStrokedShape(shape);
        shape = transform.createTransformedShape(shape);
        Area area = new Area(shape);
        if(clip != null)
            area.intersect(clip);
        return area.intersects(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
    }

    public GraphicsConfiguration getDeviceConfiguration()
    {
        return dg2.getDeviceConfiguration();
    }

    public void setComposite(Composite composite1)
    {
        if(composite1 instanceof AlphaComposite)
        {
            AlphaComposite alphacomposite = (AlphaComposite)composite1;
            if(alphacomposite.getRule() == 3)
            {
                alpha = alphacomposite.getAlpha();
                composite = alphacomposite;
                if(realPaint != null && (realPaint instanceof Color))
                {
                    Color color = (Color)realPaint;
                    paint = new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float)color.getAlpha() * alpha));
                }
                return;
            }
        }
        composite = composite1;
        alpha = 1.0F;
    }

    public void setPaint(Paint paint1)
    {
        if(paint1 == null)
            return;
        paint = paint1;
        realPaint = paint1;
        if((composite instanceof AlphaComposite) && (paint1 instanceof Color))
        {
            AlphaComposite alphacomposite = (AlphaComposite)composite;
            if(alphacomposite.getRule() == 3)
            {
                Color color = (Color)paint1;
                paint = new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float)color.getAlpha() * alpha));
                realPaint = paint1;
            }
        }
    }

    private Stroke transformStroke(Stroke stroke1)
    {
        if(!(stroke1 instanceof BasicStroke))
            return stroke1;
        BasicStroke basicstroke = (BasicStroke)stroke1;
        float f = (float)Math.sqrt(Math.abs(transform.getDeterminant()));
        float af[] = basicstroke.getDashArray();
        if(af != null)
        {
            for(int i = 0; i < af.length; i++)
                af[i] *= f;

        }
        return new BasicStroke(basicstroke.getLineWidth() * f, basicstroke.getEndCap(), basicstroke.getLineJoin(), basicstroke.getMiterLimit(), af, basicstroke.getDashPhase() * f);
    }

    private void setStrokeDiff(Stroke stroke1, Stroke stroke2)
    {
        if(stroke1 == stroke2)
            return;
        if(!(stroke1 instanceof BasicStroke))
            return;
        BasicStroke basicstroke = (BasicStroke)stroke1;
        boolean flag = stroke2 instanceof BasicStroke;
        BasicStroke basicstroke1 = null;
        if(flag)
            basicstroke1 = (BasicStroke)stroke2;
        if(!flag || basicstroke.getLineWidth() != basicstroke1.getLineWidth())
            cb.setLineWidth(basicstroke.getLineWidth());
        if(!flag || basicstroke.getEndCap() != basicstroke1.getEndCap())
            switch(basicstroke.getEndCap())
            {
            case 0: // '\0'
                cb.setLineCap(0);
                break;

            case 2: // '\002'
                cb.setLineCap(2);
                break;

            default:
                cb.setLineCap(1);
                break;
            }
        if(!flag || basicstroke.getLineJoin() != basicstroke1.getLineJoin())
            switch(basicstroke.getLineJoin())
            {
            case 0: // '\0'
                cb.setLineJoin(0);
                break;

            case 2: // '\002'
                cb.setLineJoin(2);
                break;

            default:
                cb.setLineJoin(1);
                break;
            }
        if(!flag || basicstroke.getMiterLimit() != basicstroke1.getMiterLimit())
            cb.setMiterLimit(basicstroke.getMiterLimit());
        boolean flag1;
        if(flag)
        {
            if(basicstroke.getDashArray() != null)
            {
                if(basicstroke.getDashPhase() != basicstroke1.getDashPhase())
                    flag1 = true;
                else
                if(!Arrays.equals(basicstroke.getDashArray(), basicstroke1.getDashArray()))
                    flag1 = true;
                else
                    flag1 = false;
            } else
            if(basicstroke1.getDashArray() != null)
                flag1 = true;
            else
                flag1 = false;
        } else
        {
            flag1 = true;
        }
        if(flag1)
        {
            float af[] = basicstroke.getDashArray();
            if(af == null)
            {
                cb.setLiteral("[]0 d\n");
            } else
            {
                cb.setLiteral('[');
                int i = af.length;
                for(int j = 0; j < i; j++)
                {
                    cb.setLiteral(af[j]);
                    cb.setLiteral(' ');
                }

                cb.setLiteral(']');
                cb.setLiteral(basicstroke.getDashPhase());
                cb.setLiteral(" d\n");
            }
        }
    }

    public void setStroke(Stroke stroke1)
    {
        originalStroke = stroke1;
        stroke = transformStroke(stroke1);
    }

    public void setRenderingHint(java.awt.RenderingHints.Key key, Object obj)
    {
        if(obj != null)
            rhints.put(key, obj);
        else
        if(key instanceof HyperLinkKey)
            rhints.put(key, HyperLinkKey.VALUE_HYPERLINKKEY_OFF);
        else
            rhints.remove(key);
    }

    public Object getRenderingHint(java.awt.RenderingHints.Key key)
    {
        return rhints.get(key);
    }

    public void setRenderingHints(Map map)
    {
        rhints.clear();
        rhints.putAll(map);
    }

    public void addRenderingHints(Map map)
    {
        rhints.putAll(map);
    }

    public RenderingHints getRenderingHints()
    {
        return rhints;
    }

    public void translate(int i, int j)
    {
        translate(i, j);
    }

    public void translate(double d, double d1)
    {
        transform.translate(d, d1);
    }

    public void rotate(double d)
    {
        transform.rotate(d);
    }

    public void rotate(double d, double d1, double d2)
    {
        transform.rotate(d, d1, d2);
    }

    public void scale(double d, double d1)
    {
        transform.scale(d, d1);
        stroke = transformStroke(originalStroke);
    }

    public void shear(double d, double d1)
    {
        transform.shear(d, d1);
    }

    public void transform(AffineTransform affinetransform)
    {
        transform.concatenate(affinetransform);
        stroke = transformStroke(originalStroke);
    }

    public void setTransform(AffineTransform affinetransform)
    {
        transform = new AffineTransform(affinetransform);
        stroke = transformStroke(originalStroke);
    }

    public AffineTransform getTransform()
    {
        return new AffineTransform(transform);
    }

    public Paint getPaint()
    {
        if(realPaint != null)
            return realPaint;
        else
            return paint;
    }

    public Composite getComposite()
    {
        return composite;
    }

    public void setBackground(Color color)
    {
        background = color;
    }

    public Color getBackground()
    {
        return background;
    }

    public Stroke getStroke()
    {
        return originalStroke;
    }

    public FontRenderContext getFontRenderContext()
    {
        boolean flag = RenderingHints.VALUE_TEXT_ANTIALIAS_ON.equals(getRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING));
        boolean flag1 = RenderingHints.VALUE_FRACTIONALMETRICS_ON.equals(getRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS));
        return new FontRenderContext(new AffineTransform(), flag, flag1);
    }

    public Graphics create()
    {
        PdfGraphics2D pdfgraphics2d = new PdfGraphics2D();
        pdfgraphics2d.rhints.putAll(rhints);
        pdfgraphics2d.onlyShapes = onlyShapes;
        pdfgraphics2d.transform = new AffineTransform(transform);
        pdfgraphics2d.baseFonts = baseFonts;
        pdfgraphics2d.fontMapper = fontMapper;
        pdfgraphics2d.paint = paint;
        pdfgraphics2d.fillGState = fillGState;
        pdfgraphics2d.currentFillGState = currentFillGState;
        pdfgraphics2d.strokeGState = strokeGState;
        pdfgraphics2d.background = background;
        pdfgraphics2d.mediaTracker = mediaTracker;
        pdfgraphics2d.convertImagesToJPEG = convertImagesToJPEG;
        pdfgraphics2d.jpegQuality = jpegQuality;
        pdfgraphics2d.setFont(font);
        pdfgraphics2d.cb = cb.getDuplicate();
        pdfgraphics2d.cb.saveState();
        pdfgraphics2d.width = width;
        pdfgraphics2d.height = height;
        pdfgraphics2d.followPath(new Area(new java.awt.geom.Rectangle2D.Float(0.0F, 0.0F, width, height)), 3);
        if(clip != null)
            pdfgraphics2d.clip = new Area(clip);
        pdfgraphics2d.composite = composite;
        pdfgraphics2d.stroke = stroke;
        pdfgraphics2d.originalStroke = originalStroke;
        pdfgraphics2d.strokeOne = (BasicStroke)pdfgraphics2d.transformStroke(pdfgraphics2d.strokeOne);
        pdfgraphics2d.oldStroke = pdfgraphics2d.strokeOne;
        pdfgraphics2d.setStrokeDiff(pdfgraphics2d.oldStroke, null);
        pdfgraphics2d.cb.saveState();
        if(pdfgraphics2d.clip != null)
            pdfgraphics2d.followPath(pdfgraphics2d.clip, 3);
        pdfgraphics2d.kid = true;
        if(kids == null)
            kids = new ArrayList();
        kids.add(new Integer(cb.getInternalBuffer().size()));
        kids.add(pdfgraphics2d);
        return pdfgraphics2d;
    }

    public PdfContentByte getContent()
    {
        return cb;
    }

    public Color getColor()
    {
        if(paint instanceof Color)
            return (Color)paint;
        else
            return Color.black;
    }

    public void setColor(Color color)
    {
        setPaint(color);
    }

    public void setPaintMode()
    {
    }

    public void setXORMode(Color color)
    {
    }

    public Font getFont()
    {
        return font;
    }

    public void setFont(Font font1)
    {
        if(font1 == null)
            return;
        if(onlyShapes)
        {
            font = font1;
            return;
        }
        if(font1 == font)
        {
            return;
        } else
        {
            font = font1;
            fontSize = font1.getSize2D();
            baseFont = getCachedBaseFont(font1);
            return;
        }
    }

    private BaseFont getCachedBaseFont(Font font1)
    {
        HashMap hashmap = baseFonts;
        JVM INSTR monitorenter ;
        BaseFont basefont = (BaseFont)baseFonts.get(font1.getFontName());
        if(basefont == null)
        {
            basefont = fontMapper.awtToPdf(font1);
            baseFonts.put(font1.getFontName(), basefont);
        }
        return basefont;
        Exception exception;
        exception;
        throw exception;
    }

    public FontMetrics getFontMetrics(Font font1)
    {
        return dg2.getFontMetrics(font1);
    }

    public Rectangle getClipBounds()
    {
        if(clip == null)
            return null;
        else
            return getClip().getBounds();
    }

    public void clipRect(int i, int j, int k, int l)
    {
        java.awt.geom.Rectangle2D.Double double1 = new java.awt.geom.Rectangle2D.Double(i, j, k, l);
        clip(double1);
    }

    public void setClip(int i, int j, int k, int l)
    {
        java.awt.geom.Rectangle2D.Double double1 = new java.awt.geom.Rectangle2D.Double(i, j, k, l);
        setClip(((Shape) (double1)));
    }

    public void clip(Shape shape)
    {
        if(shape == null)
        {
            setClip(null);
            return;
        }
        shape = transform.createTransformedShape(shape);
        if(clip == null)
            clip = new Area(shape);
        else
            clip.intersect(new Area(shape));
        followPath(shape, 3);
    }

    public Shape getClip()
    {
        try
        {
            return transform.createInverse().createTransformedShape(clip);
        }
        catch(NoninvertibleTransformException noninvertibletransformexception)
        {
            return null;
        }
    }

    public void setClip(Shape shape)
    {
        cb.restoreState();
        cb.saveState();
        if(shape != null)
            shape = transform.createTransformedShape(shape);
        if(shape == null)
        {
            clip = null;
        } else
        {
            clip = new Area(shape);
            followPath(shape, 3);
        }
        paintFill = paintStroke = null;
        currentFillGState = currentStrokeGState = 255;
        oldStroke = strokeOne;
    }

    public void copyArea(int i, int j, int k, int l, int i1, int j1)
    {
    }

    public void drawLine(int i, int j, int k, int l)
    {
        java.awt.geom.Line2D.Double double1 = new java.awt.geom.Line2D.Double(i, j, k, l);
        draw(double1);
    }

    public void drawRect(int i, int j, int k, int l)
    {
        draw(new Rectangle(i, j, k, l));
    }

    public void fillRect(int i, int j, int k, int l)
    {
        fill(new Rectangle(i, j, k, l));
    }

    public void clearRect(int i, int j, int k, int l)
    {
        Paint paint1 = paint;
        setPaint(background);
        fillRect(i, j, k, l);
        setPaint(paint1);
    }

    public void drawRoundRect(int i, int j, int k, int l, int i1, int j1)
    {
        java.awt.geom.RoundRectangle2D.Double double1 = new java.awt.geom.RoundRectangle2D.Double(i, j, k, l, i1, j1);
        draw(double1);
    }

    public void fillRoundRect(int i, int j, int k, int l, int i1, int j1)
    {
        java.awt.geom.RoundRectangle2D.Double double1 = new java.awt.geom.RoundRectangle2D.Double(i, j, k, l, i1, j1);
        fill(double1);
    }

    public void drawOval(int i, int j, int k, int l)
    {
        java.awt.geom.Ellipse2D.Float float1 = new java.awt.geom.Ellipse2D.Float(i, j, k, l);
        draw(float1);
    }

    public void fillOval(int i, int j, int k, int l)
    {
        java.awt.geom.Ellipse2D.Float float1 = new java.awt.geom.Ellipse2D.Float(i, j, k, l);
        fill(float1);
    }

    public void drawArc(int i, int j, int k, int l, int i1, int j1)
    {
        java.awt.geom.Arc2D.Double double1 = new java.awt.geom.Arc2D.Double(i, j, k, l, i1, j1, 0);
        draw(double1);
    }

    public void fillArc(int i, int j, int k, int l, int i1, int j1)
    {
        java.awt.geom.Arc2D.Double double1 = new java.awt.geom.Arc2D.Double(i, j, k, l, i1, j1, 2);
        fill(double1);
    }

    public void drawPolyline(int ai[], int ai1[], int i)
    {
        PolylineShape polylineshape = new PolylineShape(ai, ai1, i);
        draw(polylineshape);
    }

    public void drawPolygon(int ai[], int ai1[], int i)
    {
        Polygon polygon = new Polygon(ai, ai1, i);
        draw(polygon);
    }

    public void fillPolygon(int ai[], int ai1[], int i)
    {
        Polygon polygon = new Polygon();
        for(int j = 0; j < i; j++)
            polygon.addPoint(ai[j], ai1[j]);

        fill(polygon);
    }

    public boolean drawImage(Image image, int i, int j, ImageObserver imageobserver)
    {
        return drawImage(image, i, j, null, imageobserver);
    }

    public boolean drawImage(Image image, int i, int j, int k, int l, ImageObserver imageobserver)
    {
        return drawImage(image, i, j, k, l, null, imageobserver);
    }

    public boolean drawImage(Image image, int i, int j, Color color, ImageObserver imageobserver)
    {
        waitForImage(image);
        return drawImage(image, i, j, image.getWidth(imageobserver), image.getHeight(imageobserver), color, imageobserver);
    }

    public boolean drawImage(Image image, int i, int j, int k, int l, Color color, ImageObserver imageobserver)
    {
        waitForImage(image);
        double d = (double)k / (double)image.getWidth(imageobserver);
        double d1 = (double)l / (double)image.getHeight(imageobserver);
        AffineTransform affinetransform = AffineTransform.getTranslateInstance(i, j);
        affinetransform.scale(d, d1);
        return drawImage(image, ((Image) (null)), affinetransform, color, imageobserver);
    }

    public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, 
            int k1, int l1, ImageObserver imageobserver)
    {
        return drawImage(image, i, j, k, l, i1, j1, k1, l1, null, imageobserver);
    }

    public boolean drawImage(Image image, int i, int j, int k, int l, int i1, int j1, 
            int k1, int l1, Color color, ImageObserver imageobserver)
    {
        waitForImage(image);
        double d = (double)k - (double)i;
        double d1 = (double)l - (double)j;
        double d2 = (double)k1 - (double)i1;
        double d3 = (double)l1 - (double)j1;
        if(d == 0.0D || d1 == 0.0D || d2 == 0.0D || d3 == 0.0D)
        {
            return true;
        } else
        {
            double d4 = d / d2;
            double d5 = d1 / d3;
            double d6 = (double)i1 * d4;
            double d7 = (double)j1 * d5;
            AffineTransform affinetransform = AffineTransform.getTranslateInstance((double)i - d6, (double)j - d7);
            affinetransform.scale(d4, d5);
            BufferedImage bufferedimage = new BufferedImage(image.getWidth(imageobserver), image.getHeight(imageobserver), 12);
            Graphics g = bufferedimage.getGraphics();
            g.fillRect(i1, j1, (int)d2, (int)d3);
            drawImage(image, ((Image) (bufferedimage)), affinetransform, null, imageobserver);
            g.dispose();
            return true;
        }
    }

    public void dispose()
    {
        if(kid)
            return;
        if(!disposeCalled)
        {
            disposeCalled = true;
            cb.restoreState();
            cb.restoreState();
            dg2.dispose();
            dg2 = null;
            if(kids != null)
            {
                ByteBuffer bytebuffer = new ByteBuffer();
                internalDispose(bytebuffer);
                ByteBuffer bytebuffer1 = cb.getInternalBuffer();
                bytebuffer1.reset();
                bytebuffer1.append(bytebuffer);
            }
        }
    }

    private void internalDispose(ByteBuffer bytebuffer)
    {
        int i = 0;
        boolean flag = false;
        ByteBuffer bytebuffer1 = cb.getInternalBuffer();
        if(kids != null)
        {
            for(int k = 0; k < kids.size(); k += 2)
            {
                int j = ((Integer)kids.get(k)).intValue();
                PdfGraphics2D pdfgraphics2d = (PdfGraphics2D)kids.get(k + 1);
                pdfgraphics2d.cb.restoreState();
                pdfgraphics2d.cb.restoreState();
                bytebuffer.append(bytebuffer1.getBuffer(), i, j - i);
                pdfgraphics2d.dg2.dispose();
                pdfgraphics2d.dg2 = null;
                pdfgraphics2d.internalDispose(bytebuffer);
                i = j;
            }

        }
        bytebuffer.append(bytebuffer1.getBuffer(), i, bytebuffer1.size() - i);
    }

    private void followPath(Shape shape, int i)
    {
        if(shape == null)
            return;
        if(i == 2 && !(stroke instanceof BasicStroke))
        {
            shape = stroke.createStrokedShape(shape);
            followPath(shape, 1);
            return;
        }
        if(i == 2)
        {
            setStrokeDiff(stroke, oldStroke);
            oldStroke = stroke;
            setStrokePaint();
        } else
        if(i == 1)
            setFillPaint();
        int j = 0;
        PathIterator pathiterator;
        if(i == 3)
            pathiterator = shape.getPathIterator(IDENTITY);
        else
            pathiterator = shape.getPathIterator(transform);
        float af[] = new float[6];
        for(; !pathiterator.isDone(); pathiterator.next())
        {
            j++;
            int k = pathiterator.currentSegment(af);
            normalizeY(af);
            switch(k)
            {
            case 4: // '\004'
                cb.closePath();
                break;

            case 3: // '\003'
                cb.curveTo(af[0], af[1], af[2], af[3], af[4], af[5]);
                break;

            case 1: // '\001'
                cb.lineTo(af[0], af[1]);
                break;

            case 0: // '\0'
                cb.moveTo(af[0], af[1]);
                break;

            case 2: // '\002'
                cb.curveTo(af[0], af[1], af[2], af[3]);
                break;
            }
        }

        switch(i)
        {
        case 1: // '\001'
            if(j <= 0)
                break;
            if(pathiterator.getWindingRule() == 0)
                cb.eoFill();
            else
                cb.fill();
            break;

        case 2: // '\002'
            if(j > 0)
                cb.stroke();
            break;

        default:
            if(j == 0)
                cb.rectangle(0.0F, 0.0F, 0.0F, 0.0F);
            if(pathiterator.getWindingRule() == 0)
                cb.eoClip();
            else
                cb.clip();
            cb.newPath();
            break;
        }
    }

    private float normalizeY(float f)
    {
        return height - f;
    }

    private void normalizeY(float af[])
    {
        af[1] = normalizeY(af[1]);
        af[3] = normalizeY(af[3]);
        af[5] = normalizeY(af[5]);
    }

    private AffineTransform normalizeMatrix()
    {
        double ad[] = new double[6];
        AffineTransform affinetransform = AffineTransform.getTranslateInstance(0.0D, 0.0D);
        affinetransform.getMatrix(ad);
        ad[3] = -1D;
        ad[5] = height;
        affinetransform = new AffineTransform(ad);
        affinetransform.concatenate(transform);
        return affinetransform;
    }

    private boolean drawImage(Image image, Image image1, AffineTransform affinetransform, Color color, ImageObserver imageobserver)
    {
        if(affinetransform == null)
            affinetransform = new AffineTransform();
        else
            affinetransform = new AffineTransform(affinetransform);
        affinetransform.translate(0.0D, image.getHeight(imageobserver));
        affinetransform.scale(image.getWidth(imageobserver), image.getHeight(imageobserver));
        AffineTransform affinetransform1 = normalizeMatrix();
        AffineTransform affinetransform2 = AffineTransform.getScaleInstance(1.0D, -1D);
        affinetransform1.concatenate(affinetransform);
        affinetransform1.concatenate(affinetransform2);
        double ad[] = new double[6];
        affinetransform1.getMatrix(ad);
        if(currentFillGState != 255)
        {
            PdfGState pdfgstate = fillGState[255];
            if(pdfgstate == null)
            {
                pdfgstate = new PdfGState();
                pdfgstate.setFillOpacity(1.0F);
                fillGState[255] = pdfgstate;
            }
            cb.setGState(pdfgstate);
        }
        try
        {
            com.lowagie.text.Image image2 = null;
            if(!convertImagesToJPEG)
            {
                image2 = com.lowagie.text.Image.getInstance(image, color);
            } else
            {
                BufferedImage bufferedimage = new BufferedImage(image.getWidth(null), image.getHeight(null), 1);
                Graphics2D graphics2d = bufferedimage.createGraphics();
                graphics2d.drawImage(image, 0, 0, image.getWidth(null), image.getHeight(null), null);
                graphics2d.dispose();
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                JPEGImageWriteParam jpegimagewriteparam = new JPEGImageWriteParam(Locale.getDefault());
                jpegimagewriteparam.setCompressionMode(2);
                jpegimagewriteparam.setCompressionQuality(jpegQuality);
                ImageWriter imagewriter = (ImageWriter)ImageIO.getImageWritersByFormatName("jpg").next();
                ImageOutputStream imageoutputstream = ImageIO.createImageOutputStream(bytearrayoutputstream);
                imagewriter.setOutput(imageoutputstream);
                imagewriter.write(null, new IIOImage(bufferedimage, null, null), jpegimagewriteparam);
                imagewriter.dispose();
                imageoutputstream.close();
                bufferedimage.flush();
                bufferedimage = null;
                image2 = com.lowagie.text.Image.getInstance(bytearrayoutputstream.toByteArray());
            }
            if(image1 != null)
            {
                com.lowagie.text.Image image3 = com.lowagie.text.Image.getInstance(image1, null, true);
                image3.makeMask();
                image3.setInverted(true);
                image2.setImageMask(image3);
            }
            cb.addImage(image2, (float)ad[0], (float)ad[1], (float)ad[2], (float)ad[3], (float)ad[4], (float)ad[5]);
            Object obj = getRenderingHint(HyperLinkKey.KEY_INSTANCE);
            if(obj != null && !obj.equals(HyperLinkKey.VALUE_HYPERLINKKEY_OFF))
            {
                PdfAction pdfaction = new PdfAction(obj.toString());
                cb.setAction(pdfaction, (float)ad[4], (float)ad[5], (float)(ad[0] + ad[4]), (float)(ad[3] + ad[5]));
            }
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException();
        }
        if(currentFillGState != 255)
        {
            PdfGState pdfgstate1 = fillGState[currentFillGState];
            cb.setGState(pdfgstate1);
        }
        return true;
    }

    private boolean checkNewPaint(Paint paint1)
    {
        if(paint == paint1)
            return false;
        else
            return !(paint instanceof Color) || !paint.equals(paint1);
    }

    private void setFillPaint()
    {
        if(checkNewPaint(paintFill))
        {
            paintFill = paint;
            setPaint(false, 0.0D, 0.0D, true);
        }
    }

    private void setStrokePaint()
    {
        if(checkNewPaint(paintStroke))
        {
            paintStroke = paint;
            setPaint(false, 0.0D, 0.0D, false);
        }
    }

    private void setPaint(boolean flag, double d, double d1, boolean flag1)
    {
        if(paint instanceof Color)
        {
            Color color = (Color)paint;
            int i = color.getAlpha();
            if(flag1)
            {
                if(i != currentFillGState)
                {
                    currentFillGState = i;
                    PdfGState pdfgstate = fillGState[i];
                    if(pdfgstate == null)
                    {
                        pdfgstate = new PdfGState();
                        pdfgstate.setFillOpacity((float)i / 255F);
                        fillGState[i] = pdfgstate;
                    }
                    cb.setGState(pdfgstate);
                }
                cb.setColorFill(color);
            } else
            {
                if(i != currentStrokeGState)
                {
                    currentStrokeGState = i;
                    PdfGState pdfgstate1 = strokeGState[i];
                    if(pdfgstate1 == null)
                    {
                        pdfgstate1 = new PdfGState();
                        pdfgstate1.setStrokeOpacity((float)i / 255F);
                        strokeGState[i] = pdfgstate1;
                    }
                    cb.setGState(pdfgstate1);
                }
                cb.setColorStroke(color);
            }
        } else
        if(paint instanceof GradientPaint)
        {
            GradientPaint gradientpaint = (GradientPaint)paint;
            Point2D point2d = gradientpaint.getPoint1();
            transform.transform(point2d, point2d);
            Point2D point2d1 = gradientpaint.getPoint2();
            transform.transform(point2d1, point2d1);
            Color color1 = gradientpaint.getColor1();
            Color color2 = gradientpaint.getColor2();
            PdfShading pdfshading = PdfShading.simpleAxial(cb.getPdfWriter(), (float)point2d.getX(), normalizeY((float)point2d.getY()), (float)point2d1.getX(), normalizeY((float)point2d1.getY()), color1, color2);
            PdfShadingPattern pdfshadingpattern = new PdfShadingPattern(pdfshading);
            if(flag1)
                cb.setShadingFill(pdfshadingpattern);
            else
                cb.setShadingStroke(pdfshadingpattern);
        } else
        if(paint instanceof TexturePaint)
            try
            {
                TexturePaint texturepaint = (TexturePaint)paint;
                BufferedImage bufferedimage1 = texturepaint.getImage();
                Rectangle2D rectangle2d = texturepaint.getAnchorRect();
                com.lowagie.text.Image image = com.lowagie.text.Image.getInstance(bufferedimage1, null);
                PdfPatternPainter pdfpatternpainter = cb.createPattern(image.getWidth(), image.getHeight());
                AffineTransform affinetransform1 = normalizeMatrix();
                affinetransform1.translate(rectangle2d.getX(), rectangle2d.getY());
                affinetransform1.scale(rectangle2d.getWidth() / (double)image.getWidth(), -rectangle2d.getHeight() / (double)image.getHeight());
                double ad[] = new double[6];
                affinetransform1.getMatrix(ad);
                pdfpatternpainter.setPatternMatrix((float)ad[0], (float)ad[1], (float)ad[2], (float)ad[3], (float)ad[4], (float)ad[5]);
                image.setAbsolutePosition(0.0F, 0.0F);
                pdfpatternpainter.addImage(image);
                if(flag1)
                    cb.setPatternFill(pdfpatternpainter);
                else
                    cb.setPatternStroke(pdfpatternpainter);
            }
            catch(Exception exception)
            {
                if(flag1)
                    cb.setColorFill(Color.gray);
                else
                    cb.setColorStroke(Color.gray);
            }
        else
            try
            {
                BufferedImage bufferedimage = null;
                byte byte0 = 6;
                if(paint.getTransparency() == 1)
                    byte0 = 5;
                bufferedimage = new BufferedImage((int)width, (int)height, byte0);
                Graphics2D graphics2d = (Graphics2D)bufferedimage.getGraphics();
                graphics2d.transform(transform);
                AffineTransform affinetransform = transform.createInverse();
                Object obj = new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, bufferedimage.getWidth(), bufferedimage.getHeight());
                obj = affinetransform.createTransformedShape(((Shape) (obj)));
                graphics2d.setPaint(paint);
                graphics2d.fill(((Shape) (obj)));
                if(flag)
                {
                    AffineTransform affinetransform2 = new AffineTransform();
                    affinetransform2.scale(1.0D, -1D);
                    affinetransform2.translate(-d, -d1);
                    graphics2d.drawImage(bufferedimage, affinetransform2, null);
                }
                graphics2d.dispose();
                graphics2d = null;
                com.lowagie.text.Image image1 = com.lowagie.text.Image.getInstance(bufferedimage, null);
                PdfPatternPainter pdfpatternpainter1 = cb.createPattern(width, height);
                image1.setAbsolutePosition(0.0F, 0.0F);
                pdfpatternpainter1.addImage(image1);
                if(flag1)
                    cb.setPatternFill(pdfpatternpainter1);
                else
                    cb.setPatternStroke(pdfpatternpainter1);
            }
            catch(Exception exception1)
            {
                if(flag1)
                    cb.setColorFill(Color.gray);
                else
                    cb.setColorStroke(Color.gray);
            }
    }

    private synchronized void waitForImage(Image image)
    {
        if(mediaTracker == null)
            mediaTracker = new MediaTracker(new FakeComponent());
        mediaTracker.addImage(image, 0);
        try
        {
            mediaTracker.waitForID(0);
        }
        catch(InterruptedException interruptedexception) { }
        mediaTracker.removeImage(image);
    }

    private static final int FILL = 1;
    private static final int STROKE = 2;
    private static final int CLIP = 3;
    private BasicStroke strokeOne;
    private static final AffineTransform IDENTITY = new AffineTransform();
    private Font font;
    private BaseFont baseFont;
    private float fontSize;
    private AffineTransform transform;
    private Paint paint;
    private Color background;
    private float width;
    private float height;
    private Area clip;
    private RenderingHints rhints;
    private Stroke stroke;
    private Stroke originalStroke;
    private PdfContentByte cb;
    private HashMap baseFonts;
    private boolean disposeCalled;
    private FontMapper fontMapper;
    private ArrayList kids;
    private boolean kid;
    private Graphics2D dg2;
    private boolean onlyShapes;
    private Stroke oldStroke;
    private Paint paintFill;
    private Paint paintStroke;
    private MediaTracker mediaTracker;
    protected boolean underline;
    protected PdfGState fillGState[];
    protected PdfGState strokeGState[];
    protected int currentFillGState;
    protected int currentStrokeGState;
    public static final int AFM_DIVISOR = 1000;
    private boolean convertImagesToJPEG;
    private float jpegQuality;
    private float alpha;
    private Composite composite;
    private Paint realPaint;

}
