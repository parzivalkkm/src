// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.internal.PdfAnnotationsImp;
import com.lowagie.text.pdf.internal.PdfXConformanceImp;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.print.PrinterJob;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            ByteBuffer, ExtendedColor, PdfImage, PdfDictionary, 
//            PdfName, PdfArray, PdfTextArray, PdfPatternPainter, 
//            PdfTemplate, PdfAppearance, GrayColor, CMYKColor, 
//            SpotColor, PatternColor, ShadingColor, PdfGraphics2D, 
//            PdfPrinterGraphics2D, PdfIndirectReference, PdfLayer, PdfLayerMembership, 
//            PdfWriter, PdfObject, PdfIndirectObject, PageResources, 
//            FontDetails, BaseFont, PdfDocument, PdfPSXObject, 
//            ColorDetails, PdfShading, PdfShadingPattern, PdfOCG, 
//            PdfStructureElement, PdfOutline, PdfSpotColor, PdfDestination, 
//            PdfAction, FontMapper, PdfGState, PdfAnnotation

public class PdfContentByte
{
    static class GraphicState
    {

        FontDetails fontDetails;
        ColorDetails colorDetails;
        float size;
        protected float xTLM;
        protected float yTLM;
        protected float leading;
        protected float scale;
        protected float charSpace;
        protected float wordSpace;

        GraphicState()
        {
            xTLM = 0.0F;
            yTLM = 0.0F;
            leading = 0.0F;
            scale = 100F;
            charSpace = 0.0F;
            wordSpace = 0.0F;
        }

        GraphicState(GraphicState graphicstate)
        {
            xTLM = 0.0F;
            yTLM = 0.0F;
            leading = 0.0F;
            scale = 100F;
            charSpace = 0.0F;
            wordSpace = 0.0F;
            fontDetails = graphicstate.fontDetails;
            colorDetails = graphicstate.colorDetails;
            size = graphicstate.size;
            xTLM = graphicstate.xTLM;
            yTLM = graphicstate.yTLM;
            leading = graphicstate.leading;
            scale = graphicstate.scale;
            charSpace = graphicstate.charSpace;
            wordSpace = graphicstate.wordSpace;
        }
    }


    public PdfContentByte(PdfWriter pdfwriter)
    {
        content = new ByteBuffer();
        state = new GraphicState();
        stateList = new ArrayList();
        separator = 10;
        if(pdfwriter != null)
        {
            writer = pdfwriter;
            pdf = writer.getPdfDocument();
        }
    }

    public String toString()
    {
        return content.toString();
    }

    public ByteBuffer getInternalBuffer()
    {
        return content;
    }

    public byte[] toPdf(PdfWriter pdfwriter)
    {
        return content.toByteArray();
    }

    public void add(PdfContentByte pdfcontentbyte)
    {
        if(pdfcontentbyte.writer != null && writer != pdfcontentbyte.writer)
        {
            throw new RuntimeException("Inconsistent writers. Are you mixing two documents?");
        } else
        {
            content.append(pdfcontentbyte.content);
            return;
        }
    }

    public float getXTLM()
    {
        return state.xTLM;
    }

    public float getYTLM()
    {
        return state.yTLM;
    }

    public float getLeading()
    {
        return state.leading;
    }

    public float getCharacterSpacing()
    {
        return state.charSpace;
    }

    public float getWordSpacing()
    {
        return state.wordSpace;
    }

    public float getHorizontalScaling()
    {
        return state.scale;
    }

    public void setFlatness(float f)
    {
        if(f >= 0.0F && f <= 100F)
            content.append(f).append(" i").append_i(separator);
    }

    public void setLineCap(int i)
    {
        if(i >= 0 && i <= 2)
            content.append(i).append(" J").append_i(separator);
    }

    public void setLineDash(float f)
    {
        content.append("[] ").append(f).append(" d").append_i(separator);
    }

    public void setLineDash(float f, float f1)
    {
        content.append("[").append(f).append("] ").append(f1).append(" d").append_i(separator);
    }

    public void setLineDash(float f, float f1, float f2)
    {
        content.append("[").append(f).append(' ').append(f1).append("] ").append(f2).append(" d").append_i(separator);
    }

    public final void setLineDash(float af[], float f)
    {
        content.append("[");
        for(int i = 0; i < af.length; i++)
        {
            content.append(af[i]);
            if(i < af.length - 1)
                content.append(' ');
        }

        content.append("] ").append(f).append(" d").append_i(separator);
    }

    public void setLineJoin(int i)
    {
        if(i >= 0 && i <= 2)
            content.append(i).append(" j").append_i(separator);
    }

    public void setLineWidth(float f)
    {
        content.append(f).append(" w").append_i(separator);
    }

    public void setMiterLimit(float f)
    {
        if(f > 1.0F)
            content.append(f).append(" M").append_i(separator);
    }

    public void clip()
    {
        content.append("W").append_i(separator);
    }

    public void eoClip()
    {
        content.append("W*").append_i(separator);
    }

    public void setGrayFill(float f)
    {
        content.append(f).append(" g").append_i(separator);
    }

    public void resetGrayFill()
    {
        content.append("0 g").append_i(separator);
    }

    public void setGrayStroke(float f)
    {
        content.append(f).append(" G").append_i(separator);
    }

    public void resetGrayStroke()
    {
        content.append("0 G").append_i(separator);
    }

    private void HelperRGB(float f, float f1, float f2)
    {
        PdfXConformanceImp.checkPDFXConformance(writer, 3, null);
        if(f < 0.0F)
            f = 0.0F;
        else
        if(f > 1.0F)
            f = 1.0F;
        if(f1 < 0.0F)
            f1 = 0.0F;
        else
        if(f1 > 1.0F)
            f1 = 1.0F;
        if(f2 < 0.0F)
            f2 = 0.0F;
        else
        if(f2 > 1.0F)
            f2 = 1.0F;
        content.append(f).append(' ').append(f1).append(' ').append(f2);
    }

    public void setRGBColorFillF(float f, float f1, float f2)
    {
        HelperRGB(f, f1, f2);
        content.append(" rg").append_i(separator);
    }

    public void resetRGBColorFill()
    {
        content.append("0 g").append_i(separator);
    }

    public void setRGBColorStrokeF(float f, float f1, float f2)
    {
        HelperRGB(f, f1, f2);
        content.append(" RG").append_i(separator);
    }

    public void resetRGBColorStroke()
    {
        content.append("0 G").append_i(separator);
    }

    private void HelperCMYK(float f, float f1, float f2, float f3)
    {
        if(f < 0.0F)
            f = 0.0F;
        else
        if(f > 1.0F)
            f = 1.0F;
        if(f1 < 0.0F)
            f1 = 0.0F;
        else
        if(f1 > 1.0F)
            f1 = 1.0F;
        if(f2 < 0.0F)
            f2 = 0.0F;
        else
        if(f2 > 1.0F)
            f2 = 1.0F;
        if(f3 < 0.0F)
            f3 = 0.0F;
        else
        if(f3 > 1.0F)
            f3 = 1.0F;
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ').append(f3);
    }

    public void setCMYKColorFillF(float f, float f1, float f2, float f3)
    {
        HelperCMYK(f, f1, f2, f3);
        content.append(" k").append_i(separator);
    }

    public void resetCMYKColorFill()
    {
        content.append("0 0 0 1 k").append_i(separator);
    }

    public void setCMYKColorStrokeF(float f, float f1, float f2, float f3)
    {
        HelperCMYK(f, f1, f2, f3);
        content.append(" K").append_i(separator);
    }

    public void resetCMYKColorStroke()
    {
        content.append("0 0 0 1 K").append_i(separator);
    }

    public void moveTo(float f, float f1)
    {
        content.append(f).append(' ').append(f1).append(" m").append_i(separator);
    }

    public void lineTo(float f, float f1)
    {
        content.append(f).append(' ').append(f1).append(" l").append_i(separator);
    }

    public void curveTo(float f, float f1, float f2, float f3, float f4, float f5)
    {
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ').append(f3).append(' ').append(f4).append(' ').append(f5).append(" c").append_i(separator);
    }

    public void curveTo(float f, float f1, float f2, float f3)
    {
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ').append(f3).append(" v").append_i(separator);
    }

    public void curveFromTo(float f, float f1, float f2, float f3)
    {
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ').append(f3).append(" y").append_i(separator);
    }

    public void circle(float f, float f1, float f2)
    {
        float f3 = 0.5523F;
        moveTo(f + f2, f1);
        curveTo(f + f2, f1 + f2 * f3, f + f2 * f3, f1 + f2, f, f1 + f2);
        curveTo(f - f2 * f3, f1 + f2, f - f2, f1 + f2 * f3, f - f2, f1);
        curveTo(f - f2, f1 - f2 * f3, f - f2 * f3, f1 - f2, f, f1 - f2);
        curveTo(f + f2 * f3, f1 - f2, f + f2, f1 - f2 * f3, f + f2, f1);
    }

    public void rectangle(float f, float f1, float f2, float f3)
    {
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ').append(f3).append(" re").append_i(separator);
    }

    private boolean compareColors(Color color, Color color1)
    {
        if(color == null && color1 == null)
            return true;
        if(color == null || color1 == null)
            return false;
        if(color instanceof ExtendedColor)
            return color.equals(color1);
        else
            return color1.equals(color);
    }

    public void variableRectangle(Rectangle rectangle1)
    {
        float f = rectangle1.getTop();
        float f1 = rectangle1.getBottom();
        float f2 = rectangle1.getRight();
        float f3 = rectangle1.getLeft();
        float f4 = rectangle1.getBorderWidthTop();
        float f5 = rectangle1.getBorderWidthBottom();
        float f6 = rectangle1.getBorderWidthRight();
        float f7 = rectangle1.getBorderWidthLeft();
        Color color = rectangle1.getBorderColorTop();
        Color color1 = rectangle1.getBorderColorBottom();
        Color color2 = rectangle1.getBorderColorRight();
        Color color3 = rectangle1.getBorderColorLeft();
        saveState();
        setLineCap(0);
        setLineJoin(0);
        float f8 = 0.0F;
        boolean flag = false;
        Color color4 = null;
        boolean flag1 = false;
        Color color5 = null;
        if(f4 > 0.0F)
        {
            setLineWidth(f8 = f4);
            flag = true;
            if(color == null)
                resetRGBColorStroke();
            else
                setColorStroke(color);
            color4 = color;
            moveTo(f3, f - f4 / 2.0F);
            lineTo(f2, f - f4 / 2.0F);
            stroke();
        }
        if(f5 > 0.0F)
        {
            if(f5 != f8)
                setLineWidth(f8 = f5);
            if(!flag || !compareColors(color4, color1))
            {
                flag = true;
                if(color1 == null)
                    resetRGBColorStroke();
                else
                    setColorStroke(color1);
                color4 = color1;
            }
            moveTo(f2, f1 + f5 / 2.0F);
            lineTo(f3, f1 + f5 / 2.0F);
            stroke();
        }
        if(f6 > 0.0F)
        {
            if(f6 != f8)
                setLineWidth(f8 = f6);
            if(!flag || !compareColors(color4, color2))
            {
                flag = true;
                if(color2 == null)
                    resetRGBColorStroke();
                else
                    setColorStroke(color2);
                color4 = color2;
            }
            boolean flag2 = compareColors(color, color2);
            boolean flag4 = compareColors(color1, color2);
            moveTo(f2 - f6 / 2.0F, flag2 ? f : f - f4);
            lineTo(f2 - f6 / 2.0F, flag4 ? f1 : f1 + f5);
            stroke();
            if(!flag2 || !flag4)
            {
                flag1 = true;
                if(color2 == null)
                    resetRGBColorFill();
                else
                    setColorFill(color2);
                color5 = color2;
                if(!flag2)
                {
                    moveTo(f2, f);
                    lineTo(f2, f - f4);
                    lineTo(f2 - f6, f - f4);
                    fill();
                }
                if(!flag4)
                {
                    moveTo(f2, f1);
                    lineTo(f2, f1 + f5);
                    lineTo(f2 - f6, f1 + f5);
                    fill();
                }
            }
        }
        if(f7 > 0.0F)
        {
            if(f7 != f8)
                setLineWidth(f7);
            if(!flag || !compareColors(color4, color3))
                if(color3 == null)
                    resetRGBColorStroke();
                else
                    setColorStroke(color3);
            boolean flag3 = compareColors(color, color3);
            boolean flag5 = compareColors(color1, color3);
            moveTo(f3 + f7 / 2.0F, flag3 ? f : f - f4);
            lineTo(f3 + f7 / 2.0F, flag5 ? f1 : f1 + f5);
            stroke();
            if(!flag3 || !flag5)
            {
                if(!flag1 || !compareColors(color5, color3))
                    if(color3 == null)
                        resetRGBColorFill();
                    else
                        setColorFill(color3);
                if(!flag3)
                {
                    moveTo(f3, f);
                    lineTo(f3, f - f4);
                    lineTo(f3 + f7, f - f4);
                    fill();
                }
                if(!flag5)
                {
                    moveTo(f3, f1);
                    lineTo(f3, f1 + f5);
                    lineTo(f3 + f7, f1 + f5);
                    fill();
                }
            }
        }
        restoreState();
    }

    public void rectangle(Rectangle rectangle1)
    {
        float f = rectangle1.getLeft();
        float f1 = rectangle1.getBottom();
        float f2 = rectangle1.getRight();
        float f3 = rectangle1.getTop();
        Color color = rectangle1.getBackgroundColor();
        if(color != null)
        {
            setColorFill(color);
            rectangle(f, f1, f2 - f, f3 - f1);
            fill();
            resetRGBColorFill();
        }
        if(!rectangle1.hasBorders())
            return;
        if(rectangle1.isUseVariableBorders())
        {
            variableRectangle(rectangle1);
        } else
        {
            if(rectangle1.getBorderWidth() != -1F)
                setLineWidth(rectangle1.getBorderWidth());
            Color color1 = rectangle1.getBorderColor();
            if(color1 != null)
                setColorStroke(color1);
            if(rectangle1.hasBorder(15))
            {
                rectangle(f, f1, f2 - f, f3 - f1);
            } else
            {
                if(rectangle1.hasBorder(8))
                {
                    moveTo(f2, f1);
                    lineTo(f2, f3);
                }
                if(rectangle1.hasBorder(4))
                {
                    moveTo(f, f1);
                    lineTo(f, f3);
                }
                if(rectangle1.hasBorder(2))
                {
                    moveTo(f, f1);
                    lineTo(f2, f1);
                }
                if(rectangle1.hasBorder(1))
                {
                    moveTo(f, f3);
                    lineTo(f2, f3);
                }
            }
            stroke();
            if(color1 != null)
                resetRGBColorStroke();
        }
    }

    public void closePath()
    {
        content.append("h").append_i(separator);
    }

    public void newPath()
    {
        content.append("n").append_i(separator);
    }

    public void stroke()
    {
        content.append("S").append_i(separator);
    }

    public void closePathStroke()
    {
        content.append("s").append_i(separator);
    }

    public void fill()
    {
        content.append("f").append_i(separator);
    }

    public void eoFill()
    {
        content.append("f*").append_i(separator);
    }

    public void fillStroke()
    {
        content.append("B").append_i(separator);
    }

    public void closePathFillStroke()
    {
        content.append("b").append_i(separator);
    }

    public void eoFillStroke()
    {
        content.append("B*").append_i(separator);
    }

    public void closePathEoFillStroke()
    {
        content.append("b*").append_i(separator);
    }

    public void addImage(Image image)
        throws DocumentException
    {
        addImage(image, false);
    }

    public void addImage(Image image, boolean flag)
        throws DocumentException
    {
        if(!image.hasAbsoluteY())
        {
            throw new DocumentException("The image must have absolute positioning.");
        } else
        {
            float af[] = image.matrix();
            af[4] = image.getAbsoluteX() - af[4];
            af[5] = image.getAbsoluteY() - af[5];
            addImage(image, af[0], af[1], af[2], af[3], af[4], af[5], flag);
            return;
        }
    }

    public void addImage(Image image, float f, float f1, float f2, float f3, float f4, float f5)
        throws DocumentException
    {
        addImage(image, f, f1, f2, f3, f4, f5, false);
    }

    public void addImage(Image image, float f, float f1, float f2, float f3, float f4, float f5, 
            boolean flag)
        throws DocumentException
    {
        Annotation annotation;
        float af[];
        float f10;
        float f11;
        float f12;
        float f13;
        PdfAnnotation pdfannotation;
        try
        {
            if(image.getLayer() != null)
                beginLayer(image.getLayer());
            if(image.isImgTemplate())
            {
                writer.addDirectImageSimple(image);
                PdfTemplate pdftemplate = image.getTemplateData();
                float f7 = pdftemplate.getWidth();
                float f9 = pdftemplate.getHeight();
                addTemplate(pdftemplate, f / f7, f1 / f7, f2 / f9, f3 / f9, f4, f5);
            } else
            {
                content.append("q ");
                content.append(f).append(' ');
                content.append(f1).append(' ');
                content.append(f2).append(' ');
                content.append(f3).append(' ');
                content.append(f4).append(' ');
                content.append(f5).append(" cm");
                if(flag)
                {
                    content.append("\nBI\n");
                    PdfImage pdfimage = new PdfImage(image, "", null);
                    if(image instanceof ImgJBIG2)
                    {
                        byte abyte0[] = ((ImgJBIG2)image).getGlobalBytes();
                        if(abyte0 != null)
                        {
                            PdfDictionary pdfdictionary = new PdfDictionary();
                            pdfdictionary.put(PdfName.JBIG2GLOBALS, writer.getReferenceJBIG2Globals(abyte0));
                            pdfimage.put(PdfName.DECODEPARMS, pdfdictionary);
                        }
                    }
                    Iterator iterator = pdfimage.getKeys().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        PdfName pdfname2 = (PdfName)iterator.next();
                        Object obj = pdfimage.get(pdfname2);
                        String s = (String)abrev.get(pdfname2);
                        if(s != null)
                        {
                            content.append(s);
                            boolean flag1 = true;
                            if(pdfname2.equals(PdfName.COLORSPACE) && ((PdfObject) (obj)).isArray())
                            {
                                PdfArray pdfarray = (PdfArray)obj;
                                if(pdfarray.size() == 4 && PdfName.INDEXED.equals(pdfarray.getAsName(0)) && pdfarray.getPdfObject(1).isName() && pdfarray.getPdfObject(2).isNumber() && pdfarray.getPdfObject(3).isString())
                                    flag1 = false;
                            }
                            if(flag1 && pdfname2.equals(PdfName.COLORSPACE) && !((PdfObject) (obj)).isName())
                            {
                                PdfName pdfname3 = writer.getColorspaceName();
                                PageResources pageresources1 = getPageResources();
                                pageresources1.addColor(pdfname3, writer.addToBody(((PdfObject) (obj))).getIndirectReference());
                                obj = pdfname3;
                            }
                            ((PdfObject) (obj)).toPdf(null, content);
                            content.append('\n');
                        }
                    } while(true);
                    content.append("ID\n");
                    pdfimage.writeContent(content);
                    content.append("\nEI\nQ").append_i(separator);
                } else
                {
                    PageResources pageresources = getPageResources();
                    Image image1 = image.getImageMask();
                    if(image1 != null)
                    {
                        PdfName pdfname = writer.addDirectImageSimple(image1);
                        pageresources.addXObject(pdfname, writer.getImageReference(pdfname));
                    }
                    PdfName pdfname1 = writer.addDirectImageSimple(image);
                    pdfname1 = pageresources.addXObject(pdfname1, writer.getImageReference(pdfname1));
                    content.append(' ').append(pdfname1.getBytes()).append(" Do Q").append_i(separator);
                }
            }
            if(image.hasBorders())
            {
                saveState();
                float f6 = image.getWidth();
                float f8 = image.getHeight();
                concatCTM(f / f6, f1 / f6, f2 / f8, f3 / f8, f4, f5);
                rectangle(image);
                restoreState();
            }
            if(image.getLayer() != null)
                endLayer();
            annotation = image.getAnnotation();
            if(annotation == null)
                return;
        }
        catch(Exception exception)
        {
            throw new DocumentException(exception);
        }
        af = new float[unitRect.length];
        for(int i = 0; i < unitRect.length; i += 2)
        {
            af[i] = f * unitRect[i] + f2 * unitRect[i + 1] + f4;
            af[i + 1] = f1 * unitRect[i] + f3 * unitRect[i + 1] + f5;
        }

        f10 = af[0];
        f11 = af[1];
        f12 = f10;
        f13 = f11;
        for(int j = 2; j < af.length; j += 2)
        {
            f10 = Math.min(f10, af[j]);
            f11 = Math.min(f11, af[j + 1]);
            f12 = Math.max(f12, af[j]);
            f13 = Math.max(f13, af[j + 1]);
        }

        annotation = new Annotation(annotation);
        annotation.setDimensions(f10, f11, f12, f13);
        pdfannotation = PdfAnnotationsImp.convertAnnotation(writer, annotation, new Rectangle(f10, f11, f12, f13));
        if(pdfannotation == null)
            return;
        addAnnotation(pdfannotation);
    }

    public void reset()
    {
        content.reset();
        stateList.clear();
        state = new GraphicState();
    }

    public void beginText()
    {
        state.xTLM = 0.0F;
        state.yTLM = 0.0F;
        content.append("BT").append_i(separator);
    }

    public void endText()
    {
        content.append("ET").append_i(separator);
    }

    public void saveState()
    {
        content.append("q").append_i(separator);
        stateList.add(new GraphicState(state));
    }

    public void restoreState()
    {
        content.append("Q").append_i(separator);
        int i = stateList.size() - 1;
        if(i < 0)
        {
            throw new RuntimeException("Unbalanced save/restore state operators.");
        } else
        {
            state = (GraphicState)stateList.get(i);
            stateList.remove(i);
            return;
        }
    }

    public void setCharacterSpacing(float f)
    {
        state.charSpace = f;
        content.append(f).append(" Tc").append_i(separator);
    }

    public void setWordSpacing(float f)
    {
        state.wordSpace = f;
        content.append(f).append(" Tw").append_i(separator);
    }

    public void setHorizontalScaling(float f)
    {
        state.scale = f;
        content.append(f).append(" Tz").append_i(separator);
    }

    public void setLeading(float f)
    {
        state.leading = f;
        content.append(f).append(" TL").append_i(separator);
    }

    public void setFontAndSize(BaseFont basefont, float f)
    {
        checkWriter();
        if(f < 0.0001F && f > -0.0001F)
        {
            throw new IllegalArgumentException("Font size too small: " + f);
        } else
        {
            state.size = f;
            state.fontDetails = writer.addSimple(basefont);
            PageResources pageresources = getPageResources();
            PdfName pdfname = state.fontDetails.getFontName();
            pdfname = pageresources.addFont(pdfname, state.fontDetails.getIndirectReference());
            content.append(pdfname.getBytes()).append(' ').append(f).append(" Tf").append_i(separator);
            return;
        }
    }

    public void setTextRenderingMode(int i)
    {
        content.append(i).append(" Tr").append_i(separator);
    }

    public void setTextRise(float f)
    {
        content.append(f).append(" Ts").append_i(separator);
    }

    private void showText2(String s)
    {
        if(state.fontDetails == null)
        {
            throw new NullPointerException("Font and size must be set before writing any text");
        } else
        {
            byte abyte0[] = state.fontDetails.convertToBytes(s);
            escapeString(abyte0, content);
            return;
        }
    }

    public void showText(String s)
    {
        showText2(s);
        content.append("Tj").append_i(separator);
    }

    public static PdfTextArray getKernArray(String s, BaseFont basefont)
    {
        PdfTextArray pdftextarray = new PdfTextArray();
        StringBuffer stringbuffer = new StringBuffer();
        int i = s.length() - 1;
        char ac[] = s.toCharArray();
        if(i >= 0)
            stringbuffer.append(ac, 0, 1);
        for(int j = 0; j < i; j++)
        {
            char c = ac[j + 1];
            int k = basefont.getKerning(ac[j], c);
            if(k == 0)
            {
                stringbuffer.append(c);
            } else
            {
                pdftextarray.add(stringbuffer.toString());
                stringbuffer.setLength(0);
                stringbuffer.append(ac, j + 1, 1);
                pdftextarray.add(-k);
            }
        }

        pdftextarray.add(stringbuffer.toString());
        return pdftextarray;
    }

    public void showTextKerned(String s)
    {
        if(state.fontDetails == null)
            throw new NullPointerException("Font and size must be set before writing any text");
        BaseFont basefont = state.fontDetails.getBaseFont();
        if(basefont.hasKernPairs())
            showText(getKernArray(s, basefont));
        else
            showText(s);
    }

    public void newlineShowText(String s)
    {
        state.yTLM -= state.leading;
        showText2(s);
        content.append("'").append_i(separator);
    }

    public void newlineShowText(float f, float f1, String s)
    {
        state.yTLM -= state.leading;
        content.append(f).append(' ').append(f1);
        showText2(s);
        content.append("\"").append_i(separator);
        state.charSpace = f1;
        state.wordSpace = f;
    }

    public void setTextMatrix(float f, float f1, float f2, float f3, float f4, float f5)
    {
        state.xTLM = f4;
        state.yTLM = f5;
        content.append(f).append(' ').append(f1).append_i(32).append(f2).append_i(32).append(f3).append_i(32).append(f4).append_i(32).append(f5).append(" Tm").append_i(separator);
    }

    public void setTextMatrix(float f, float f1)
    {
        setTextMatrix(1.0F, 0.0F, 0.0F, 1.0F, f, f1);
    }

    public void moveText(float f, float f1)
    {
        state.xTLM += f;
        state.yTLM += f1;
        content.append(f).append(' ').append(f1).append(" Td").append_i(separator);
    }

    public void moveTextWithLeading(float f, float f1)
    {
        state.xTLM += f;
        state.yTLM += f1;
        state.leading = -f1;
        content.append(f).append(' ').append(f1).append(" TD").append_i(separator);
    }

    public void newlineText()
    {
        state.yTLM -= state.leading;
        content.append("T*").append_i(separator);
    }

    int size()
    {
        return content.size();
    }

    static byte[] escapeString(byte abyte0[])
    {
        ByteBuffer bytebuffer = new ByteBuffer();
        escapeString(abyte0, bytebuffer);
        return bytebuffer.toByteArray();
    }

    static void escapeString(byte abyte0[], ByteBuffer bytebuffer)
    {
        bytebuffer.append_i(40);
        for(int i = 0; i < abyte0.length; i++)
        {
            byte byte0 = abyte0[i];
            switch(byte0)
            {
            case 13: // '\r'
                bytebuffer.append("\\r");
                break;

            case 10: // '\n'
                bytebuffer.append("\\n");
                break;

            case 9: // '\t'
                bytebuffer.append("\\t");
                break;

            case 8: // '\b'
                bytebuffer.append("\\b");
                break;

            case 12: // '\f'
                bytebuffer.append("\\f");
                break;

            case 40: // '('
            case 41: // ')'
            case 92: // '\\'
                bytebuffer.append_i(92).append_i(byte0);
                break;

            default:
                bytebuffer.append_i(byte0);
                break;
            }
        }

        bytebuffer.append(")");
    }

    public void addOutline(PdfOutline pdfoutline, String s)
    {
        checkWriter();
        pdf.addOutline(pdfoutline, s);
    }

    public PdfOutline getRootOutline()
    {
        checkWriter();
        return pdf.getRootOutline();
    }

    public float getEffectiveStringWidth(String s, boolean flag)
    {
        BaseFont basefont = state.fontDetails.getBaseFont();
        float f;
        if(flag)
            f = basefont.getWidthPointKerned(s, state.size);
        else
            f = basefont.getWidthPoint(s, state.size);
        if(state.charSpace != 0.0F && s.length() > 1)
            f += state.charSpace * (float)(s.length() - 1);
        int i = basefont.getFontType();
        if(state.wordSpace != 0.0F && (i == 0 || i == 1 || i == 5))
        {
            for(int j = 0; j < s.length() - 1; j++)
                if(s.charAt(j) == ' ')
                    f += state.wordSpace;

        }
        if((double)state.scale != 100D)
            f = (f * state.scale) / 100F;
        return f;
    }

    public void showTextAligned(int i, String s, float f, float f1, float f2)
    {
        showTextAligned(i, s, f, f1, f2, false);
    }

    private void showTextAligned(int i, String s, float f, float f1, float f2, boolean flag)
    {
        if(state.fontDetails == null)
            throw new NullPointerException("Font and size must be set before writing any text");
        if(f2 == 0.0F)
        {
            switch(i)
            {
            case 1: // '\001'
                f -= getEffectiveStringWidth(s, flag) / 2.0F;
                break;

            case 2: // '\002'
                f -= getEffectiveStringWidth(s, flag);
                break;
            }
            setTextMatrix(f, f1);
            if(flag)
                showTextKerned(s);
            else
                showText(s);
        } else
        {
            double d = ((double)f2 * 3.1415926535897931D) / 180D;
            float f3 = (float)Math.cos(d);
            float f4 = (float)Math.sin(d);
            switch(i)
            {
            case 1: // '\001'
                float f5 = getEffectiveStringWidth(s, flag) / 2.0F;
                f -= f5 * f3;
                f1 -= f5 * f4;
                break;

            case 2: // '\002'
                float f6 = getEffectiveStringWidth(s, flag);
                f -= f6 * f3;
                f1 -= f6 * f4;
                break;
            }
            setTextMatrix(f3, f4, -f4, f3, f, f1);
            if(flag)
                showTextKerned(s);
            else
                showText(s);
            setTextMatrix(0.0F, 0.0F);
        }
    }

    public void showTextAlignedKerned(int i, String s, float f, float f1, float f2)
    {
        showTextAligned(i, s, f, f1, f2, true);
    }

    public void concatCTM(float f, float f1, float f2, float f3, float f4, float f5)
    {
        content.append(f).append(' ').append(f1).append(' ').append(f2).append(' ');
        content.append(f3).append(' ').append(f4).append(' ').append(f5).append(" cm").append_i(separator);
    }

    public static ArrayList bezierArc(float f, float f1, float f2, float f3, float f4, float f5)
    {
        if(f > f2)
        {
            float f6 = f;
            f = f2;
            f2 = f6;
        }
        if(f3 > f1)
        {
            float f7 = f1;
            f1 = f3;
            f3 = f7;
        }
        float f8;
        int i;
        if(Math.abs(f5) <= 90F)
        {
            f8 = f5;
            i = 1;
        } else
        {
            i = (int)Math.ceil(Math.abs(f5) / 90F);
            f8 = f5 / (float)i;
        }
        float f9 = (f + f2) / 2.0F;
        float f10 = (f1 + f3) / 2.0F;
        float f11 = (f2 - f) / 2.0F;
        float f12 = (f3 - f1) / 2.0F;
        float f13 = (float)(((double)f8 * 3.1415926535897931D) / 360D);
        float f14 = (float)Math.abs((1.3333333333333333D * (1.0D - Math.cos(f13))) / Math.sin(f13));
        ArrayList arraylist = new ArrayList();
        for(int j = 0; j < i; j++)
        {
            float f15 = (float)(((double)(f4 + (float)j * f8) * 3.1415926535897931D) / 180D);
            float f16 = (float)(((double)(f4 + (float)(j + 1) * f8) * 3.1415926535897931D) / 180D);
            float f17 = (float)Math.cos(f15);
            float f18 = (float)Math.cos(f16);
            float f19 = (float)Math.sin(f15);
            float f20 = (float)Math.sin(f16);
            if(f8 > 0.0F)
                arraylist.add(new float[] {
                    f9 + f11 * f17, f10 - f12 * f19, f9 + f11 * (f17 - f14 * f19), f10 - f12 * (f19 + f14 * f17), f9 + f11 * (f18 + f14 * f20), f10 - f12 * (f20 - f14 * f18), f9 + f11 * f18, f10 - f12 * f20
                });
            else
                arraylist.add(new float[] {
                    f9 + f11 * f17, f10 - f12 * f19, f9 + f11 * (f17 + f14 * f19), f10 - f12 * (f19 - f14 * f17), f9 + f11 * (f18 - f14 * f20), f10 - f12 * (f20 + f14 * f18), f9 + f11 * f18, f10 - f12 * f20
                });
        }

        return arraylist;
    }

    public void arc(float f, float f1, float f2, float f3, float f4, float f5)
    {
        ArrayList arraylist = bezierArc(f, f1, f2, f3, f4, f5);
        if(arraylist.isEmpty())
            return;
        float af[] = (float[])arraylist.get(0);
        moveTo(af[0], af[1]);
        for(int i = 0; i < arraylist.size(); i++)
        {
            float af1[] = (float[])arraylist.get(i);
            curveTo(af1[2], af1[3], af1[4], af1[5], af1[6], af1[7]);
        }

    }

    public void ellipse(float f, float f1, float f2, float f3)
    {
        arc(f, f1, f2, f3, 0.0F, 360F);
    }

    public PdfPatternPainter createPattern(float f, float f1, float f2, float f3)
    {
        checkWriter();
        if(f2 == 0.0F || f3 == 0.0F)
        {
            throw new RuntimeException("XStep or YStep can not be ZERO.");
        } else
        {
            PdfPatternPainter pdfpatternpainter = new PdfPatternPainter(writer);
            pdfpatternpainter.setWidth(f);
            pdfpatternpainter.setHeight(f1);
            pdfpatternpainter.setXStep(f2);
            pdfpatternpainter.setYStep(f3);
            writer.addSimplePattern(pdfpatternpainter);
            return pdfpatternpainter;
        }
    }

    public PdfPatternPainter createPattern(float f, float f1)
    {
        return createPattern(f, f1, f, f1);
    }

    public PdfPatternPainter createPattern(float f, float f1, float f2, float f3, Color color)
    {
        checkWriter();
        if(f2 == 0.0F || f3 == 0.0F)
        {
            throw new RuntimeException("XStep or YStep can not be ZERO.");
        } else
        {
            PdfPatternPainter pdfpatternpainter = new PdfPatternPainter(writer, color);
            pdfpatternpainter.setWidth(f);
            pdfpatternpainter.setHeight(f1);
            pdfpatternpainter.setXStep(f2);
            pdfpatternpainter.setYStep(f3);
            writer.addSimplePattern(pdfpatternpainter);
            return pdfpatternpainter;
        }
    }

    public PdfPatternPainter createPattern(float f, float f1, Color color)
    {
        return createPattern(f, f1, f, f1, color);
    }

    public PdfTemplate createTemplate(float f, float f1)
    {
        return createTemplate(f, f1, null);
    }

    PdfTemplate createTemplate(float f, float f1, PdfName pdfname)
    {
        checkWriter();
        PdfTemplate pdftemplate = new PdfTemplate(writer);
        pdftemplate.setWidth(f);
        pdftemplate.setHeight(f1);
        writer.addDirectTemplateSimple(pdftemplate, pdfname);
        return pdftemplate;
    }

    public PdfAppearance createAppearance(float f, float f1)
    {
        return createAppearance(f, f1, null);
    }

    PdfAppearance createAppearance(float f, float f1, PdfName pdfname)
    {
        checkWriter();
        PdfAppearance pdfappearance = new PdfAppearance(writer);
        pdfappearance.setWidth(f);
        pdfappearance.setHeight(f1);
        writer.addDirectTemplateSimple(pdfappearance, pdfname);
        return pdfappearance;
    }

    public void addPSXObject(PdfPSXObject pdfpsxobject)
    {
        checkWriter();
        PdfName pdfname = writer.addDirectTemplateSimple(pdfpsxobject, null);
        PageResources pageresources = getPageResources();
        pdfname = pageresources.addXObject(pdfname, pdfpsxobject.getIndirectReference());
        content.append(pdfname.getBytes()).append(" Do").append_i(separator);
    }

    public void addTemplate(PdfTemplate pdftemplate, float f, float f1, float f2, float f3, float f4, float f5)
    {
        checkWriter();
        checkNoPattern(pdftemplate);
        PdfName pdfname = writer.addDirectTemplateSimple(pdftemplate, null);
        PageResources pageresources = getPageResources();
        pdfname = pageresources.addXObject(pdfname, pdftemplate.getIndirectReference());
        content.append("q ");
        content.append(f).append(' ');
        content.append(f1).append(' ');
        content.append(f2).append(' ');
        content.append(f3).append(' ');
        content.append(f4).append(' ');
        content.append(f5).append(" cm ");
        content.append(pdfname.getBytes()).append(" Do Q").append_i(separator);
    }

    void addTemplateReference(PdfIndirectReference pdfindirectreference, PdfName pdfname, float f, float f1, float f2, float f3, float f4, 
            float f5)
    {
        checkWriter();
        PageResources pageresources = getPageResources();
        pdfname = pageresources.addXObject(pdfname, pdfindirectreference);
        content.append("q ");
        content.append(f).append(' ');
        content.append(f1).append(' ');
        content.append(f2).append(' ');
        content.append(f3).append(' ');
        content.append(f4).append(' ');
        content.append(f5).append(" cm ");
        content.append(pdfname.getBytes()).append(" Do Q").append_i(separator);
    }

    public void addTemplate(PdfTemplate pdftemplate, float f, float f1)
    {
        addTemplate(pdftemplate, 1.0F, 0.0F, 0.0F, 1.0F, f, f1);
    }

    public void setCMYKColorFill(int i, int j, int k, int l)
    {
        content.append((float)(i & 0xff) / 255F);
        content.append(' ');
        content.append((float)(j & 0xff) / 255F);
        content.append(' ');
        content.append((float)(k & 0xff) / 255F);
        content.append(' ');
        content.append((float)(l & 0xff) / 255F);
        content.append(" k").append_i(separator);
    }

    public void setCMYKColorStroke(int i, int j, int k, int l)
    {
        content.append((float)(i & 0xff) / 255F);
        content.append(' ');
        content.append((float)(j & 0xff) / 255F);
        content.append(' ');
        content.append((float)(k & 0xff) / 255F);
        content.append(' ');
        content.append((float)(l & 0xff) / 255F);
        content.append(" K").append_i(separator);
    }

    public void setRGBColorFill(int i, int j, int k)
    {
        HelperRGB((float)(i & 0xff) / 255F, (float)(j & 0xff) / 255F, (float)(k & 0xff) / 255F);
        content.append(" rg").append_i(separator);
    }

    public void setRGBColorStroke(int i, int j, int k)
    {
        HelperRGB((float)(i & 0xff) / 255F, (float)(j & 0xff) / 255F, (float)(k & 0xff) / 255F);
        content.append(" RG").append_i(separator);
    }

    public void setColorStroke(Color color)
    {
        PdfXConformanceImp.checkPDFXConformance(writer, 1, color);
        int i = ExtendedColor.getType(color);
        switch(i)
        {
        case 1: // '\001'
            setGrayStroke(((GrayColor)color).getGray());
            break;

        case 2: // '\002'
            CMYKColor cmykcolor = (CMYKColor)color;
            setCMYKColorStrokeF(cmykcolor.getCyan(), cmykcolor.getMagenta(), cmykcolor.getYellow(), cmykcolor.getBlack());
            break;

        case 3: // '\003'
            SpotColor spotcolor = (SpotColor)color;
            setColorStroke(spotcolor.getPdfSpotColor(), spotcolor.getTint());
            break;

        case 4: // '\004'
            PatternColor patterncolor = (PatternColor)color;
            setPatternStroke(patterncolor.getPainter());
            break;

        case 5: // '\005'
            ShadingColor shadingcolor = (ShadingColor)color;
            setShadingStroke(shadingcolor.getPdfShadingPattern());
            break;

        default:
            setRGBColorStroke(color.getRed(), color.getGreen(), color.getBlue());
            break;
        }
    }

    public void setColorFill(Color color)
    {
        PdfXConformanceImp.checkPDFXConformance(writer, 1, color);
        int i = ExtendedColor.getType(color);
        switch(i)
        {
        case 1: // '\001'
            setGrayFill(((GrayColor)color).getGray());
            break;

        case 2: // '\002'
            CMYKColor cmykcolor = (CMYKColor)color;
            setCMYKColorFillF(cmykcolor.getCyan(), cmykcolor.getMagenta(), cmykcolor.getYellow(), cmykcolor.getBlack());
            break;

        case 3: // '\003'
            SpotColor spotcolor = (SpotColor)color;
            setColorFill(spotcolor.getPdfSpotColor(), spotcolor.getTint());
            break;

        case 4: // '\004'
            PatternColor patterncolor = (PatternColor)color;
            setPatternFill(patterncolor.getPainter());
            break;

        case 5: // '\005'
            ShadingColor shadingcolor = (ShadingColor)color;
            setShadingFill(shadingcolor.getPdfShadingPattern());
            break;

        default:
            setRGBColorFill(color.getRed(), color.getGreen(), color.getBlue());
            break;
        }
    }

    public void setColorFill(PdfSpotColor pdfspotcolor, float f)
    {
        checkWriter();
        state.colorDetails = writer.addSimple(pdfspotcolor);
        PageResources pageresources = getPageResources();
        PdfName pdfname = state.colorDetails.getColorName();
        pdfname = pageresources.addColor(pdfname, state.colorDetails.getIndirectReference());
        content.append(pdfname.getBytes()).append(" cs ").append(f).append(" scn").append_i(separator);
    }

    public void setColorStroke(PdfSpotColor pdfspotcolor, float f)
    {
        checkWriter();
        state.colorDetails = writer.addSimple(pdfspotcolor);
        PageResources pageresources = getPageResources();
        PdfName pdfname = state.colorDetails.getColorName();
        pdfname = pageresources.addColor(pdfname, state.colorDetails.getIndirectReference());
        content.append(pdfname.getBytes()).append(" CS ").append(f).append(" SCN").append_i(separator);
    }

    public void setPatternFill(PdfPatternPainter pdfpatternpainter)
    {
        if(pdfpatternpainter.isStencil())
        {
            setPatternFill(pdfpatternpainter, pdfpatternpainter.getDefaultColor());
            return;
        } else
        {
            checkWriter();
            PageResources pageresources = getPageResources();
            PdfName pdfname = writer.addSimplePattern(pdfpatternpainter);
            pdfname = pageresources.addPattern(pdfname, pdfpatternpainter.getIndirectReference());
            content.append(PdfName.PATTERN.getBytes()).append(" cs ").append(pdfname.getBytes()).append(" scn").append_i(separator);
            return;
        }
    }

    void outputColorNumbers(Color color, float f)
    {
        PdfXConformanceImp.checkPDFXConformance(writer, 1, color);
        int i = ExtendedColor.getType(color);
        switch(i)
        {
        case 0: // '\0'
            content.append((float)color.getRed() / 255F);
            content.append(' ');
            content.append((float)color.getGreen() / 255F);
            content.append(' ');
            content.append((float)color.getBlue() / 255F);
            break;

        case 1: // '\001'
            content.append(((GrayColor)color).getGray());
            break;

        case 2: // '\002'
            CMYKColor cmykcolor = (CMYKColor)color;
            content.append(cmykcolor.getCyan()).append(' ').append(cmykcolor.getMagenta());
            content.append(' ').append(cmykcolor.getYellow()).append(' ').append(cmykcolor.getBlack());
            break;

        case 3: // '\003'
            content.append(f);
            break;

        default:
            throw new RuntimeException("Invalid color type.");
        }
    }

    public void setPatternFill(PdfPatternPainter pdfpatternpainter, Color color)
    {
        if(ExtendedColor.getType(color) == 3)
            setPatternFill(pdfpatternpainter, color, ((SpotColor)color).getTint());
        else
            setPatternFill(pdfpatternpainter, color, 0.0F);
    }

    public void setPatternFill(PdfPatternPainter pdfpatternpainter, Color color, float f)
    {
        checkWriter();
        if(!pdfpatternpainter.isStencil())
        {
            throw new RuntimeException("An uncolored pattern was expected.");
        } else
        {
            PageResources pageresources = getPageResources();
            PdfName pdfname = writer.addSimplePattern(pdfpatternpainter);
            pdfname = pageresources.addPattern(pdfname, pdfpatternpainter.getIndirectReference());
            ColorDetails colordetails = writer.addSimplePatternColorspace(color);
            PdfName pdfname1 = pageresources.addColor(colordetails.getColorName(), colordetails.getIndirectReference());
            content.append(pdfname1.getBytes()).append(" cs").append_i(separator);
            outputColorNumbers(color, f);
            content.append(' ').append(pdfname.getBytes()).append(" scn").append_i(separator);
            return;
        }
    }

    public void setPatternStroke(PdfPatternPainter pdfpatternpainter, Color color)
    {
        if(ExtendedColor.getType(color) == 3)
            setPatternStroke(pdfpatternpainter, color, ((SpotColor)color).getTint());
        else
            setPatternStroke(pdfpatternpainter, color, 0.0F);
    }

    public void setPatternStroke(PdfPatternPainter pdfpatternpainter, Color color, float f)
    {
        checkWriter();
        if(!pdfpatternpainter.isStencil())
        {
            throw new RuntimeException("An uncolored pattern was expected.");
        } else
        {
            PageResources pageresources = getPageResources();
            PdfName pdfname = writer.addSimplePattern(pdfpatternpainter);
            pdfname = pageresources.addPattern(pdfname, pdfpatternpainter.getIndirectReference());
            ColorDetails colordetails = writer.addSimplePatternColorspace(color);
            PdfName pdfname1 = pageresources.addColor(colordetails.getColorName(), colordetails.getIndirectReference());
            content.append(pdfname1.getBytes()).append(" CS").append_i(separator);
            outputColorNumbers(color, f);
            content.append(' ').append(pdfname.getBytes()).append(" SCN").append_i(separator);
            return;
        }
    }

    public void setPatternStroke(PdfPatternPainter pdfpatternpainter)
    {
        if(pdfpatternpainter.isStencil())
        {
            setPatternStroke(pdfpatternpainter, pdfpatternpainter.getDefaultColor());
            return;
        } else
        {
            checkWriter();
            PageResources pageresources = getPageResources();
            PdfName pdfname = writer.addSimplePattern(pdfpatternpainter);
            pdfname = pageresources.addPattern(pdfname, pdfpatternpainter.getIndirectReference());
            content.append(PdfName.PATTERN.getBytes()).append(" CS ").append(pdfname.getBytes()).append(" SCN").append_i(separator);
            return;
        }
    }

    public void paintShading(PdfShading pdfshading)
    {
        writer.addSimpleShading(pdfshading);
        PageResources pageresources = getPageResources();
        PdfName pdfname = pageresources.addShading(pdfshading.getShadingName(), pdfshading.getShadingReference());
        content.append(pdfname.getBytes()).append(" sh").append_i(separator);
        ColorDetails colordetails = pdfshading.getColorDetails();
        if(colordetails != null)
            pageresources.addColor(colordetails.getColorName(), colordetails.getIndirectReference());
    }

    public void paintShading(PdfShadingPattern pdfshadingpattern)
    {
        paintShading(pdfshadingpattern.getShading());
    }

    public void setShadingFill(PdfShadingPattern pdfshadingpattern)
    {
        writer.addSimpleShadingPattern(pdfshadingpattern);
        PageResources pageresources = getPageResources();
        PdfName pdfname = pageresources.addPattern(pdfshadingpattern.getPatternName(), pdfshadingpattern.getPatternReference());
        content.append(PdfName.PATTERN.getBytes()).append(" cs ").append(pdfname.getBytes()).append(" scn").append_i(separator);
        ColorDetails colordetails = pdfshadingpattern.getColorDetails();
        if(colordetails != null)
            pageresources.addColor(colordetails.getColorName(), colordetails.getIndirectReference());
    }

    public void setShadingStroke(PdfShadingPattern pdfshadingpattern)
    {
        writer.addSimpleShadingPattern(pdfshadingpattern);
        PageResources pageresources = getPageResources();
        PdfName pdfname = pageresources.addPattern(pdfshadingpattern.getPatternName(), pdfshadingpattern.getPatternReference());
        content.append(PdfName.PATTERN.getBytes()).append(" CS ").append(pdfname.getBytes()).append(" SCN").append_i(separator);
        ColorDetails colordetails = pdfshadingpattern.getColorDetails();
        if(colordetails != null)
            pageresources.addColor(colordetails.getColorName(), colordetails.getIndirectReference());
    }

    protected void checkWriter()
    {
        if(writer == null)
            throw new NullPointerException("The writer in PdfContentByte is null.");
        else
            return;
    }

    public void showText(PdfTextArray pdftextarray)
    {
        if(state.fontDetails == null)
            throw new NullPointerException("Font and size must be set before writing any text");
        content.append("[");
        ArrayList arraylist = pdftextarray.getArrayList();
        boolean flag = false;
        for(int i = 0; i < arraylist.size(); i++)
        {
            Object obj = arraylist.get(i);
            if(obj instanceof String)
            {
                showText2((String)obj);
                flag = false;
                continue;
            }
            if(flag)
                content.append(' ');
            else
                flag = true;
            content.append(((Float)obj).floatValue());
        }

        content.append("]TJ").append_i(separator);
    }

    public PdfWriter getPdfWriter()
    {
        return writer;
    }

    public PdfDocument getPdfDocument()
    {
        return pdf;
    }

    public void localGoto(String s, float f, float f1, float f2, float f3)
    {
        pdf.localGoto(s, f, f1, f2, f3);
    }

    public boolean localDestination(String s, PdfDestination pdfdestination)
    {
        return pdf.localDestination(s, pdfdestination);
    }

    public PdfContentByte getDuplicate()
    {
        return new PdfContentByte(writer);
    }

    public void remoteGoto(String s, String s1, float f, float f1, float f2, float f3)
    {
        pdf.remoteGoto(s, s1, f, f1, f2, f3);
    }

    public void remoteGoto(String s, int i, float f, float f1, float f2, float f3)
    {
        pdf.remoteGoto(s, i, f, f1, f2, f3);
    }

    public void roundRectangle(float f, float f1, float f2, float f3, float f4)
    {
        if(f2 < 0.0F)
        {
            f += f2;
            f2 = -f2;
        }
        if(f3 < 0.0F)
        {
            f1 += f3;
            f3 = -f3;
        }
        if(f4 < 0.0F)
            f4 = -f4;
        float f5 = 0.4477F;
        moveTo(f + f4, f1);
        lineTo((f + f2) - f4, f1);
        curveTo((f + f2) - f4 * f5, f1, f + f2, f1 + f4 * f5, f + f2, f1 + f4);
        lineTo(f + f2, (f1 + f3) - f4);
        curveTo(f + f2, (f1 + f3) - f4 * f5, (f + f2) - f4 * f5, f1 + f3, (f + f2) - f4, f1 + f3);
        lineTo(f + f4, f1 + f3);
        curveTo(f + f4 * f5, f1 + f3, f, (f1 + f3) - f4 * f5, f, (f1 + f3) - f4);
        lineTo(f, f1 + f4);
        curveTo(f, f1 + f4 * f5, f + f4 * f5, f1, f + f4, f1);
    }

    public void setAction(PdfAction pdfaction, float f, float f1, float f2, float f3)
    {
        pdf.setAction(pdfaction, f, f1, f2, f3);
    }

    public void setLiteral(String s)
    {
        content.append(s);
    }

    public void setLiteral(char c)
    {
        content.append(c);
    }

    public void setLiteral(float f)
    {
        content.append(f);
    }

    void checkNoPattern(PdfTemplate pdftemplate)
    {
        if(pdftemplate.getType() == 3)
            throw new RuntimeException("Invalid use of a pattern. A template was expected.");
        else
            return;
    }

    public void drawRadioField(float f, float f1, float f2, float f3, boolean flag)
    {
        if(f > f2)
        {
            float f4 = f;
            f = f2;
            f2 = f4;
        }
        if(f1 > f3)
        {
            float f5 = f1;
            f1 = f3;
            f3 = f5;
        }
        setLineWidth(1.0F);
        setLineCap(1);
        setColorStroke(new Color(192, 192, 192));
        arc(f + 1.0F, f1 + 1.0F, f2 - 1.0F, f3 - 1.0F, 0.0F, 360F);
        stroke();
        setLineWidth(1.0F);
        setLineCap(1);
        setColorStroke(new Color(160, 160, 160));
        arc(f + 0.5F, f1 + 0.5F, f2 - 0.5F, f3 - 0.5F, 45F, 180F);
        stroke();
        setLineWidth(1.0F);
        setLineCap(1);
        setColorStroke(new Color(0, 0, 0));
        arc(f + 1.5F, f1 + 1.5F, f2 - 1.5F, f3 - 1.5F, 45F, 180F);
        stroke();
        if(flag)
        {
            setLineWidth(1.0F);
            setLineCap(1);
            setColorFill(new Color(0, 0, 0));
            arc(f + 4F, f1 + 4F, f2 - 4F, f3 - 4F, 0.0F, 360F);
            fill();
        }
    }

    public void drawTextField(float f, float f1, float f2, float f3)
    {
        if(f > f2)
        {
            float f4 = f;
            f = f2;
            f2 = f4;
        }
        if(f1 > f3)
        {
            float f5 = f1;
            f1 = f3;
            f3 = f5;
        }
        setColorStroke(new Color(192, 192, 192));
        setLineWidth(1.0F);
        setLineCap(0);
        rectangle(f, f1, f2 - f, f3 - f1);
        stroke();
        setLineWidth(1.0F);
        setLineCap(0);
        setColorFill(new Color(255, 255, 255));
        rectangle(f + 0.5F, f1 + 0.5F, f2 - f - 1.0F, f3 - f1 - 1.0F);
        fill();
        setColorStroke(new Color(192, 192, 192));
        setLineWidth(1.0F);
        setLineCap(0);
        moveTo(f + 1.0F, f1 + 1.5F);
        lineTo(f2 - 1.5F, f1 + 1.5F);
        lineTo(f2 - 1.5F, f3 - 1.0F);
        stroke();
        setColorStroke(new Color(160, 160, 160));
        setLineWidth(1.0F);
        setLineCap(0);
        moveTo(f + 1.0F, f1 + 1.0F);
        lineTo(f + 1.0F, f3 - 1.0F);
        lineTo(f2 - 1.0F, f3 - 1.0F);
        stroke();
        setColorStroke(new Color(0, 0, 0));
        setLineWidth(1.0F);
        setLineCap(0);
        moveTo(f + 2.0F, f1 + 2.0F);
        lineTo(f + 2.0F, f3 - 2.0F);
        lineTo(f2 - 2.0F, f3 - 2.0F);
        stroke();
    }

    public void drawButton(float f, float f1, float f2, float f3, String s, BaseFont basefont, float f4)
    {
        if(f > f2)
        {
            float f5 = f;
            f = f2;
            f2 = f5;
        }
        if(f1 > f3)
        {
            float f6 = f1;
            f1 = f3;
            f3 = f6;
        }
        setColorStroke(new Color(0, 0, 0));
        setLineWidth(1.0F);
        setLineCap(0);
        rectangle(f, f1, f2 - f, f3 - f1);
        stroke();
        setLineWidth(1.0F);
        setLineCap(0);
        setColorFill(new Color(192, 192, 192));
        rectangle(f + 0.5F, f1 + 0.5F, f2 - f - 1.0F, f3 - f1 - 1.0F);
        fill();
        setColorStroke(new Color(255, 255, 255));
        setLineWidth(1.0F);
        setLineCap(0);
        moveTo(f + 1.0F, f1 + 1.0F);
        lineTo(f + 1.0F, f3 - 1.0F);
        lineTo(f2 - 1.0F, f3 - 1.0F);
        stroke();
        setColorStroke(new Color(160, 160, 160));
        setLineWidth(1.0F);
        setLineCap(0);
        moveTo(f + 1.0F, f1 + 1.0F);
        lineTo(f2 - 1.0F, f1 + 1.0F);
        lineTo(f2 - 1.0F, f3 - 1.0F);
        stroke();
        resetRGBColorFill();
        beginText();
        setFontAndSize(basefont, f4);
        showTextAligned(1, s, f + (f2 - f) / 2.0F, f1 + (f3 - f1 - f4) / 2.0F, 0.0F);
        endText();
    }

    public Graphics2D createGraphicsShapes(float f, float f1)
    {
        return new PdfGraphics2D(this, f, f1, null, true, false, 0.0F);
    }

    public Graphics2D createPrinterGraphicsShapes(float f, float f1, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, null, true, false, 0.0F, printerjob);
    }

    public Graphics2D createGraphics(float f, float f1)
    {
        return new PdfGraphics2D(this, f, f1, null, false, false, 0.0F);
    }

    public Graphics2D createPrinterGraphics(float f, float f1, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, null, false, false, 0.0F, printerjob);
    }

    public Graphics2D createGraphics(float f, float f1, boolean flag, float f2)
    {
        return new PdfGraphics2D(this, f, f1, null, false, flag, f2);
    }

    public Graphics2D createPrinterGraphics(float f, float f1, boolean flag, float f2, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, null, false, flag, f2, printerjob);
    }

    public Graphics2D createGraphicsShapes(float f, float f1, boolean flag, float f2)
    {
        return new PdfGraphics2D(this, f, f1, null, true, flag, f2);
    }

    public Graphics2D createPrinterGraphicsShapes(float f, float f1, boolean flag, float f2, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, null, true, flag, f2, printerjob);
    }

    public Graphics2D createGraphics(float f, float f1, FontMapper fontmapper)
    {
        return new PdfGraphics2D(this, f, f1, fontmapper, false, false, 0.0F);
    }

    public Graphics2D createPrinterGraphics(float f, float f1, FontMapper fontmapper, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, fontmapper, false, false, 0.0F, printerjob);
    }

    public Graphics2D createGraphics(float f, float f1, FontMapper fontmapper, boolean flag, float f2)
    {
        return new PdfGraphics2D(this, f, f1, fontmapper, false, flag, f2);
    }

    public Graphics2D createPrinterGraphics(float f, float f1, FontMapper fontmapper, boolean flag, float f2, PrinterJob printerjob)
    {
        return new PdfPrinterGraphics2D(this, f, f1, fontmapper, false, flag, f2, printerjob);
    }

    PageResources getPageResources()
    {
        return pdf.getPageResources();
    }

    public void setGState(PdfGState pdfgstate)
    {
        PdfObject apdfobject[] = writer.addSimpleExtGState(pdfgstate);
        PageResources pageresources = getPageResources();
        PdfName pdfname = pageresources.addExtGState((PdfName)apdfobject[0], (PdfIndirectReference)apdfobject[1]);
        content.append(pdfname.getBytes()).append(" gs").append_i(separator);
    }

    public void beginLayer(PdfOCG pdfocg)
    {
        if((pdfocg instanceof PdfLayer) && ((PdfLayer)pdfocg).getTitle() != null)
            throw new IllegalArgumentException("A title is not a layer");
        if(layerDepth == null)
            layerDepth = new ArrayList();
        if(pdfocg instanceof PdfLayerMembership)
        {
            layerDepth.add(new Integer(1));
            beginLayer2(pdfocg);
            return;
        }
        int i = 0;
        for(PdfLayer pdflayer = (PdfLayer)pdfocg; pdflayer != null; pdflayer = pdflayer.getParent())
            if(pdflayer.getTitle() == null)
            {
                beginLayer2(pdflayer);
                i++;
            }

        layerDepth.add(new Integer(i));
    }

    private void beginLayer2(PdfOCG pdfocg)
    {
        PdfName pdfname = (PdfName)writer.addSimpleProperty(pdfocg, pdfocg.getRef())[0];
        PageResources pageresources = getPageResources();
        pdfname = pageresources.addProperty(pdfname, pdfocg.getRef());
        content.append("/OC ").append(pdfname.getBytes()).append(" BDC").append_i(separator);
    }

    public void endLayer()
    {
        int i = 1;
        if(layerDepth != null && !layerDepth.isEmpty())
        {
            i = ((Integer)layerDepth.get(layerDepth.size() - 1)).intValue();
            layerDepth.remove(layerDepth.size() - 1);
        }
        while(i-- > 0) 
            content.append("EMC").append_i(separator);
    }

    public void transform(AffineTransform affinetransform)
    {
        double ad[] = new double[6];
        affinetransform.getMatrix(ad);
        content.append(ad[0]).append(' ').append(ad[1]).append(' ').append(ad[2]).append(' ');
        content.append(ad[3]).append(' ').append(ad[4]).append(' ').append(ad[5]).append(" cm").append_i(separator);
    }

    void addAnnotation(PdfAnnotation pdfannotation)
    {
        writer.addAnnotation(pdfannotation);
    }

    public void setDefaultColorspace(PdfName pdfname, PdfObject pdfobject)
    {
        PageResources pageresources = getPageResources();
        pageresources.addDefaultColor(pdfname, pdfobject);
    }

    public void beginMarkedContentSequence(PdfStructureElement pdfstructureelement)
    {
        pdfstructureelement.setPageMark(writer.getPageNumber() - 1);
        pdfstructureelement.setMarkedContent(writer.getCurrentPage());
        int i = pdfstructureelement.getMCID();
        content.append(pdfstructureelement.get(PdfName.S).getBytes()).append(" <</MCID ").append(i).append(">> BDC").append_i(separator);
    }

    public void endMarkedContentSequence()
    {
        content.append("EMC").append_i(separator);
    }

    public void beginMarkedContentSequence(PdfName pdfname, PdfDictionary pdfdictionary, boolean flag)
    {
        if(pdfdictionary == null)
        {
            content.append(pdfname.getBytes()).append(" BMC").append_i(separator);
            return;
        }
        content.append(pdfname.getBytes()).append(' ');
        if(flag)
        {
            try
            {
                pdfdictionary.toPdf(writer, content);
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        } else
        {
            PdfObject apdfobject[];
            if(writer.propertyExists(pdfdictionary))
                apdfobject = writer.addSimpleProperty(pdfdictionary, null);
            else
                apdfobject = writer.addSimpleProperty(pdfdictionary, writer.getPdfIndirectReference());
            PdfName pdfname1 = (PdfName)apdfobject[0];
            PageResources pageresources = getPageResources();
            pdfname1 = pageresources.addProperty(pdfname1, (PdfIndirectReference)apdfobject[1]);
            content.append(pdfname1.getBytes());
        }
        content.append(" BDC").append_i(separator);
    }

    public void beginMarkedContentSequence(PdfName pdfname)
    {
        beginMarkedContentSequence(pdfname, null, false);
    }

    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_RIGHT = 2;
    public static final int LINE_CAP_BUTT = 0;
    public static final int LINE_CAP_ROUND = 1;
    public static final int LINE_CAP_PROJECTING_SQUARE = 2;
    public static final int LINE_JOIN_MITER = 0;
    public static final int LINE_JOIN_ROUND = 1;
    public static final int LINE_JOIN_BEVEL = 2;
    public static final int TEXT_RENDER_MODE_FILL = 0;
    public static final int TEXT_RENDER_MODE_STROKE = 1;
    public static final int TEXT_RENDER_MODE_FILL_STROKE = 2;
    public static final int TEXT_RENDER_MODE_INVISIBLE = 3;
    public static final int TEXT_RENDER_MODE_FILL_CLIP = 4;
    public static final int TEXT_RENDER_MODE_STROKE_CLIP = 5;
    public static final int TEXT_RENDER_MODE_FILL_STROKE_CLIP = 6;
    public static final int TEXT_RENDER_MODE_CLIP = 7;
    private static final float unitRect[] = {
        0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F, 1.0F
    };
    protected ByteBuffer content;
    protected PdfWriter writer;
    protected PdfDocument pdf;
    protected GraphicState state;
    protected ArrayList stateList;
    protected ArrayList layerDepth;
    protected int separator;
    private static HashMap abrev;

    static 
    {
        abrev = new HashMap();
        abrev.put(PdfName.BITSPERCOMPONENT, "/BPC ");
        abrev.put(PdfName.COLORSPACE, "/CS ");
        abrev.put(PdfName.DECODE, "/D ");
        abrev.put(PdfName.DECODEPARMS, "/DP ");
        abrev.put(PdfName.FILTER, "/F ");
        abrev.put(PdfName.HEIGHT, "/H ");
        abrev.put(PdfName.IMAGEMASK, "/IM ");
        abrev.put(PdfName.INTENT, "/Intent ");
        abrev.put(PdfName.INTERPOLATE, "/I ");
        abrev.put(PdfName.WIDTH, "/W ");
    }
}
