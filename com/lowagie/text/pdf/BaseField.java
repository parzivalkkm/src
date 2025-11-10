// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.Rectangle;
import java.awt.Color;
import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfName, BaseFont, PdfAppearance, PdfDictionary, 
//            PdfCopyFieldsImp, PdfWriter

public abstract class BaseField
{

    public BaseField(PdfWriter pdfwriter, Rectangle rectangle, String s)
    {
        borderWidth = 1.0F;
        borderStyle = 0;
        fontSize = 0.0F;
        alignment = 0;
        rotation = 0;
        writer = pdfwriter;
        setBox(rectangle);
        fieldName = s;
    }

    protected BaseFont getRealFont()
        throws IOException, DocumentException
    {
        if(font == null)
            return BaseFont.createFont("Helvetica", "Cp1252", false);
        else
            return font;
    }

    protected PdfAppearance getBorderAppearance()
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, box.getWidth(), box.getHeight());
        switch(rotation)
        {
        case 90: // 'Z'
            pdfappearance.setMatrix(0.0F, 1.0F, -1F, 0.0F, box.getHeight(), 0.0F);
            break;

        case 180: 
            pdfappearance.setMatrix(-1F, 0.0F, 0.0F, -1F, box.getWidth(), box.getHeight());
            break;

        case 270: 
            pdfappearance.setMatrix(0.0F, -1F, 1.0F, 0.0F, 0.0F, box.getWidth());
            break;
        }
        pdfappearance.saveState();
        if(backgroundColor != null)
        {
            pdfappearance.setColorFill(backgroundColor);
            pdfappearance.rectangle(0.0F, 0.0F, box.getWidth(), box.getHeight());
            pdfappearance.fill();
        }
        if(borderStyle == 4)
        {
            if(borderWidth != 0.0F && borderColor != null)
            {
                pdfappearance.setColorStroke(borderColor);
                pdfappearance.setLineWidth(borderWidth);
                pdfappearance.moveTo(0.0F, borderWidth / 2.0F);
                pdfappearance.lineTo(box.getWidth(), borderWidth / 2.0F);
                pdfappearance.stroke();
            }
        } else
        if(borderStyle == 2)
        {
            if(borderWidth != 0.0F && borderColor != null)
            {
                pdfappearance.setColorStroke(borderColor);
                pdfappearance.setLineWidth(borderWidth);
                pdfappearance.rectangle(borderWidth / 2.0F, borderWidth / 2.0F, box.getWidth() - borderWidth, box.getHeight() - borderWidth);
                pdfappearance.stroke();
            }
            Color color = backgroundColor;
            if(color == null)
                color = Color.white;
            pdfappearance.setGrayFill(1.0F);
            drawTopFrame(pdfappearance);
            pdfappearance.setColorFill(color.darker());
            drawBottomFrame(pdfappearance);
        } else
        if(borderStyle == 3)
        {
            if(borderWidth != 0.0F && borderColor != null)
            {
                pdfappearance.setColorStroke(borderColor);
                pdfappearance.setLineWidth(borderWidth);
                pdfappearance.rectangle(borderWidth / 2.0F, borderWidth / 2.0F, box.getWidth() - borderWidth, box.getHeight() - borderWidth);
                pdfappearance.stroke();
            }
            pdfappearance.setGrayFill(0.5F);
            drawTopFrame(pdfappearance);
            pdfappearance.setGrayFill(0.75F);
            drawBottomFrame(pdfappearance);
        } else
        if(borderWidth != 0.0F && borderColor != null)
        {
            if(borderStyle == 1)
                pdfappearance.setLineDash(3F, 0.0F);
            pdfappearance.setColorStroke(borderColor);
            pdfappearance.setLineWidth(borderWidth);
            pdfappearance.rectangle(borderWidth / 2.0F, borderWidth / 2.0F, box.getWidth() - borderWidth, box.getHeight() - borderWidth);
            pdfappearance.stroke();
            if((options & 0x1000000) != 0 && maxCharacterLength > 1)
            {
                float f = box.getWidth() / (float)maxCharacterLength;
                float f1 = borderWidth / 2.0F;
                float f2 = box.getHeight() - borderWidth / 2.0F;
                for(int i = 1; i < maxCharacterLength; i++)
                {
                    float f3 = f * (float)i;
                    pdfappearance.moveTo(f3, f1);
                    pdfappearance.lineTo(f3, f2);
                }

                pdfappearance.stroke();
            }
        }
        pdfappearance.restoreState();
        return pdfappearance;
    }

    protected static ArrayList getHardBreaks(String s)
    {
        ArrayList arraylist = new ArrayList();
        char ac[] = s.toCharArray();
        int i = ac.length;
        StringBuffer stringbuffer = new StringBuffer();
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            if(c == '\r')
            {
                if(j + 1 < i && ac[j + 1] == '\n')
                    j++;
                arraylist.add(stringbuffer.toString());
                stringbuffer = new StringBuffer();
                continue;
            }
            if(c == '\n')
            {
                arraylist.add(stringbuffer.toString());
                stringbuffer = new StringBuffer();
            } else
            {
                stringbuffer.append(c);
            }
        }

        arraylist.add(stringbuffer.toString());
        return arraylist;
    }

    protected static void trimRight(StringBuffer stringbuffer)
    {
        int i = stringbuffer.length();
        do
        {
            if(i == 0)
                return;
            if(stringbuffer.charAt(--i) != ' ')
                return;
            stringbuffer.setLength(i);
        } while(true);
    }

    protected static ArrayList breakLines(ArrayList arraylist, BaseFont basefont, float f, float f1)
    {
        ArrayList arraylist1 = new ArrayList();
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < arraylist.size(); i++)
        {
            stringbuffer.setLength(0);
            float f2 = 0.0F;
            char ac[] = ((String)arraylist.get(i)).toCharArray();
            int j = ac.length;
            int k = 0;
            int l = -1;
            boolean flag = false;
            int i1 = 0;
            for(int j1 = 0; j1 < j; j1++)
            {
                char c = ac[j1];
                switch(k)
                {
                default:
                    break;

                case 0: // '\0'
                    f2 += basefont.getWidthPoint(c, f);
                    stringbuffer.append(c);
                    if(f2 > f1)
                    {
                        f2 = 0.0F;
                        if(stringbuffer.length() > 1)
                        {
                            j1--;
                            stringbuffer.setLength(stringbuffer.length() - 1);
                        }
                        arraylist1.add(stringbuffer.toString());
                        stringbuffer.setLength(0);
                        i1 = j1;
                        if(c == ' ')
                            k = 2;
                        else
                            k = 1;
                    } else
                    if(c != ' ')
                        k = 1;
                    break;

                case 1: // '\001'
                    f2 += basefont.getWidthPoint(c, f);
                    stringbuffer.append(c);
                    if(c == ' ')
                        l = j1;
                    if(f2 <= f1)
                        break;
                    f2 = 0.0F;
                    if(l >= 0)
                    {
                        j1 = l;
                        stringbuffer.setLength(l - i1);
                        trimRight(stringbuffer);
                        arraylist1.add(stringbuffer.toString());
                        stringbuffer.setLength(0);
                        i1 = j1;
                        l = -1;
                        k = 2;
                        break;
                    }
                    if(stringbuffer.length() > 1)
                    {
                        j1--;
                        stringbuffer.setLength(stringbuffer.length() - 1);
                    }
                    arraylist1.add(stringbuffer.toString());
                    stringbuffer.setLength(0);
                    i1 = j1;
                    if(c == ' ')
                        k = 2;
                    break;

                case 2: // '\002'
                    if(c != ' ')
                    {
                        f2 = 0.0F;
                        j1--;
                        k = 1;
                    }
                    break;
                }
            }

            trimRight(stringbuffer);
            arraylist1.add(stringbuffer.toString());
        }

        return arraylist1;
    }

    private void drawTopFrame(PdfAppearance pdfappearance)
    {
        pdfappearance.moveTo(borderWidth, borderWidth);
        pdfappearance.lineTo(borderWidth, box.getHeight() - borderWidth);
        pdfappearance.lineTo(box.getWidth() - borderWidth, box.getHeight() - borderWidth);
        pdfappearance.lineTo(box.getWidth() - 2.0F * borderWidth, box.getHeight() - 2.0F * borderWidth);
        pdfappearance.lineTo(2.0F * borderWidth, box.getHeight() - 2.0F * borderWidth);
        pdfappearance.lineTo(2.0F * borderWidth, 2.0F * borderWidth);
        pdfappearance.lineTo(borderWidth, borderWidth);
        pdfappearance.fill();
    }

    private void drawBottomFrame(PdfAppearance pdfappearance)
    {
        pdfappearance.moveTo(borderWidth, borderWidth);
        pdfappearance.lineTo(box.getWidth() - borderWidth, borderWidth);
        pdfappearance.lineTo(box.getWidth() - borderWidth, box.getHeight() - borderWidth);
        pdfappearance.lineTo(box.getWidth() - 2.0F * borderWidth, box.getHeight() - 2.0F * borderWidth);
        pdfappearance.lineTo(box.getWidth() - 2.0F * borderWidth, 2.0F * borderWidth);
        pdfappearance.lineTo(2.0F * borderWidth, 2.0F * borderWidth);
        pdfappearance.lineTo(borderWidth, borderWidth);
        pdfappearance.fill();
    }

    public float getBorderWidth()
    {
        return borderWidth;
    }

    public void setBorderWidth(float f)
    {
        borderWidth = f;
    }

    public int getBorderStyle()
    {
        return borderStyle;
    }

    public void setBorderStyle(int i)
    {
        borderStyle = i;
    }

    public Color getBorderColor()
    {
        return borderColor;
    }

    public void setBorderColor(Color color)
    {
        borderColor = color;
    }

    public Color getBackgroundColor()
    {
        return backgroundColor;
    }

    public void setBackgroundColor(Color color)
    {
        backgroundColor = color;
    }

    public Color getTextColor()
    {
        return textColor;
    }

    public void setTextColor(Color color)
    {
        textColor = color;
    }

    public BaseFont getFont()
    {
        return font;
    }

    public void setFont(BaseFont basefont)
    {
        font = basefont;
    }

    public float getFontSize()
    {
        return fontSize;
    }

    public void setFontSize(float f)
    {
        fontSize = f;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public String getText()
    {
        return text;
    }

    public void setText(String s)
    {
        text = s;
    }

    public Rectangle getBox()
    {
        return box;
    }

    public void setBox(Rectangle rectangle)
    {
        if(rectangle == null)
        {
            box = null;
        } else
        {
            box = new Rectangle(rectangle);
            box.normalize();
        }
    }

    public int getRotation()
    {
        return rotation;
    }

    public void setRotation(int i)
    {
        if(i % 90 != 0)
            throw new IllegalArgumentException("Rotation must be a multiple of 90.");
        i %= 360;
        if(i < 0)
            i += 360;
        rotation = i;
    }

    public void setRotationFromPage(Rectangle rectangle)
    {
        setRotation(rectangle.getRotation());
    }

    public int getVisibility()
    {
        return visibility;
    }

    public void setVisibility(int i)
    {
        visibility = i;
    }

    public String getFieldName()
    {
        return fieldName;
    }

    public void setFieldName(String s)
    {
        fieldName = s;
    }

    public int getOptions()
    {
        return options;
    }

    public void setOptions(int i)
    {
        options = i;
    }

    public int getMaxCharacterLength()
    {
        return maxCharacterLength;
    }

    public void setMaxCharacterLength(int i)
    {
        maxCharacterLength = i;
    }

    public PdfWriter getWriter()
    {
        return writer;
    }

    public void setWriter(PdfWriter pdfwriter)
    {
        writer = pdfwriter;
    }

    public static void moveFields(PdfDictionary pdfdictionary, PdfDictionary pdfdictionary1)
    {
        Iterator iterator = pdfdictionary.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            if(fieldKeys.containsKey(pdfname))
            {
                if(pdfdictionary1 != null)
                    pdfdictionary1.put(pdfname, pdfdictionary.get(pdfname));
                iterator.remove();
            }
        } while(true);
    }

    public static final float BORDER_WIDTH_THIN = 1F;
    public static final float BORDER_WIDTH_MEDIUM = 2F;
    public static final float BORDER_WIDTH_THICK = 3F;
    public static final int VISIBLE = 0;
    public static final int HIDDEN = 1;
    public static final int VISIBLE_BUT_DOES_NOT_PRINT = 2;
    public static final int HIDDEN_BUT_PRINTABLE = 3;
    public static final int READ_ONLY = 1;
    public static final int REQUIRED = 2;
    public static final int MULTILINE = 4096;
    public static final int DO_NOT_SCROLL = 0x800000;
    public static final int PASSWORD = 8192;
    public static final int FILE_SELECTION = 0x100000;
    public static final int DO_NOT_SPELL_CHECK = 0x400000;
    public static final int EDIT = 0x40000;
    public static final int COMB = 0x1000000;
    protected float borderWidth;
    protected int borderStyle;
    protected Color borderColor;
    protected Color backgroundColor;
    protected Color textColor;
    protected BaseFont font;
    protected float fontSize;
    protected int alignment;
    protected PdfWriter writer;
    protected String text;
    protected Rectangle box;
    protected int rotation;
    protected int visibility;
    protected String fieldName;
    protected int options;
    protected int maxCharacterLength;
    private static final HashMap fieldKeys;

    static 
    {
        fieldKeys = new HashMap();
        fieldKeys.putAll(PdfCopyFieldsImp.fieldKeys);
        fieldKeys.put(PdfName.T, new Integer(1));
    }
}
