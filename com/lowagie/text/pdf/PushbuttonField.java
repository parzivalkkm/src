// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseField, PdfTemplate, PdfDictionary, PdfBorderDictionary, 
//            PdfDashPattern, PdfAppearance, BaseFont, PdfName, 
//            PdfWriter, PdfReader, PdfArray, PdfNumber, 
//            PdfFormField, PdfAnnotation, PRIndirectReference

public class PushbuttonField extends BaseField
{

    public PushbuttonField(PdfWriter pdfwriter, Rectangle rectangle, String s)
    {
        super(pdfwriter, rectangle, s);
        layout = 1;
        scaleIcon = 1;
        proportionalIcon = true;
        iconVerticalAdjustment = 0.5F;
        iconHorizontalAdjustment = 0.5F;
    }

    public int getLayout()
    {
        return layout;
    }

    public void setLayout(int i)
    {
        if(i < 1 || i > 7)
        {
            throw new IllegalArgumentException("Layout out of bounds.");
        } else
        {
            layout = i;
            return;
        }
    }

    public Image getImage()
    {
        return image;
    }

    public void setImage(Image image1)
    {
        image = image1;
        template = null;
    }

    public PdfTemplate getTemplate()
    {
        return template;
    }

    public void setTemplate(PdfTemplate pdftemplate)
    {
        template = pdftemplate;
        image = null;
    }

    public int getScaleIcon()
    {
        return scaleIcon;
    }

    public void setScaleIcon(int i)
    {
        if(i < 1 || i > 4)
            i = 1;
        scaleIcon = i;
    }

    public boolean isProportionalIcon()
    {
        return proportionalIcon;
    }

    public void setProportionalIcon(boolean flag)
    {
        proportionalIcon = flag;
    }

    public float getIconVerticalAdjustment()
    {
        return iconVerticalAdjustment;
    }

    public void setIconVerticalAdjustment(float f)
    {
        if(f < 0.0F)
            f = 0.0F;
        else
        if(f > 1.0F)
            f = 1.0F;
        iconVerticalAdjustment = f;
    }

    public float getIconHorizontalAdjustment()
    {
        return iconHorizontalAdjustment;
    }

    public void setIconHorizontalAdjustment(float f)
    {
        if(f < 0.0F)
            f = 0.0F;
        else
        if(f > 1.0F)
            f = 1.0F;
        iconHorizontalAdjustment = f;
    }

    private float calculateFontSize(float f, float f1)
        throws IOException, DocumentException
    {
        BaseFont basefont = getRealFont();
        float f2 = fontSize;
        if(f2 == 0.0F)
        {
            float f3 = basefont.getWidthPoint(text, 1.0F);
            if(f3 == 0.0F)
                f2 = 12F;
            else
                f2 = f / f3;
            float f4 = f1 / (1.0F - basefont.getFontDescriptor(3, 1.0F));
            f2 = Math.min(f2, f4);
            if(f2 < 4F)
                f2 = 4F;
        }
        return f2;
    }

    public PdfAppearance getAppearance()
        throws IOException, DocumentException
    {
        PdfAppearance pdfappearance;
        Rectangle rectangle;
        BaseFont basefont;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i;
        Rectangle rectangle1;
        pdfappearance = getBorderAppearance();
        rectangle = new Rectangle(pdfappearance.getBoundingBox());
        if((text == null || text.length() == 0) && (layout == 1 || image == null && template == null && iconReference == null))
            return pdfappearance;
        if(layout == 2 && image == null && template == null && iconReference == null)
            return pdfappearance;
        basefont = getRealFont();
        boolean flag = borderStyle == 2 || borderStyle == 3;
        float f = rectangle.getHeight() - borderWidth * 2.0F;
        float f1 = borderWidth;
        if(flag)
        {
            f -= borderWidth * 2.0F;
            f1 *= 2.0F;
        }
        float f2 = flag ? 2.0F * borderWidth : borderWidth;
        f2 = Math.max(f2, 1.0F);
        f3 = Math.min(f1, f2);
        tp = null;
        f4 = (0.0F / 0.0F);
        f5 = 0.0F;
        f6 = fontSize;
        f7 = rectangle.getWidth() - 2.0F * f3 - 2.0F;
        f8 = rectangle.getHeight() - 2.0F * f3;
        f9 = iconFitToBounds ? 0.0F : f3 + 1.0F;
        i = layout;
        if(image == null && template == null && iconReference == null)
            i = 1;
        rectangle1 = null;
_L9:
        i;
        JVM INSTR tableswitch 1 7: default 1112
    //                   1 340
    //                   2 416
    //                   3 469
    //                   4 611
    //                   5 939
    //                   6 770
    //                   7 340;
           goto _L1 _L2 _L3 _L4 _L5 _L6 _L7 _L2
_L1:
        break MISSING_BLOCK_LABEL_1115;
_L2:
        if(text != null && text.length() > 0 && f7 > 0.0F && f8 > 0.0F)
        {
            f6 = calculateFontSize(f7, f8);
            f4 = (rectangle.getWidth() - basefont.getWidthPoint(text, f6)) / 2.0F;
            f5 = (rectangle.getHeight() - basefont.getFontDescriptor(1, f6)) / 2.0F;
        }
_L3:
        if(i == 7 || i == 2)
            rectangle1 = new Rectangle(rectangle.getLeft() + f9, rectangle.getBottom() + f9, rectangle.getRight() - f9, rectangle.getTop() - f9);
        break MISSING_BLOCK_LABEL_1115;
_L4:
        if(text == null || text.length() == 0 || f7 <= 0.0F || f8 <= 0.0F)
        {
            i = 2;
            continue; /* Loop/switch isn't completed */
        }
        float f10 = rectangle.getHeight() * 0.35F - f3;
        if(f10 > 0.0F)
            f6 = calculateFontSize(f7, f10);
        else
            f6 = 4F;
        f4 = (rectangle.getWidth() - basefont.getWidthPoint(text, f6)) / 2.0F;
        f5 = f3 - basefont.getFontDescriptor(3, f6);
        rectangle1 = new Rectangle(rectangle.getLeft() + f9, f5 + f6, rectangle.getRight() - f9, rectangle.getTop() - f9);
        break MISSING_BLOCK_LABEL_1115;
_L5:
        if(text == null || text.length() == 0 || f7 <= 0.0F || f8 <= 0.0F)
        {
            i = 2;
            continue; /* Loop/switch isn't completed */
        }
        float f11 = rectangle.getHeight() * 0.35F - f3;
        if(f11 > 0.0F)
            f6 = calculateFontSize(f7, f11);
        else
            f6 = 4F;
        f4 = (rectangle.getWidth() - basefont.getWidthPoint(text, f6)) / 2.0F;
        f5 = rectangle.getHeight() - f3 - f6;
        if(f5 < f3)
            f5 = f3;
        rectangle1 = new Rectangle(rectangle.getLeft() + f9, rectangle.getBottom() + f9, rectangle.getRight() - f9, f5 + basefont.getFontDescriptor(3, f6));
        break MISSING_BLOCK_LABEL_1115;
_L7:
        if(text == null || text.length() == 0 || f7 <= 0.0F || f8 <= 0.0F)
        {
            i = 2;
            continue; /* Loop/switch isn't completed */
        }
        float f12 = rectangle.getWidth() * 0.35F - f3;
        if(f12 > 0.0F)
            f6 = calculateFontSize(f7, f12);
        else
            f6 = 4F;
        if(basefont.getWidthPoint(text, f6) >= f7)
        {
            i = 1;
            f6 = fontSize;
            continue; /* Loop/switch isn't completed */
        }
        f4 = f3 + 1.0F;
        f5 = (rectangle.getHeight() - basefont.getFontDescriptor(1, f6)) / 2.0F;
        rectangle1 = new Rectangle(f4 + basefont.getWidthPoint(text, f6), rectangle.getBottom() + f9, rectangle.getRight() - f9, rectangle.getTop() - f9);
        break MISSING_BLOCK_LABEL_1115;
_L6:
        if(text == null || text.length() == 0 || f7 <= 0.0F || f8 <= 0.0F)
        {
            i = 2;
            continue; /* Loop/switch isn't completed */
        }
        float f13 = rectangle.getWidth() * 0.35F - f3;
        if(f13 > 0.0F)
            f6 = calculateFontSize(f7, f13);
        else
            f6 = 4F;
        if(basefont.getWidthPoint(text, f6) < f7)
            break; /* Loop/switch isn't completed */
        i = 1;
        f6 = fontSize;
        if(true) goto _L9; else goto _L8
_L8:
        f4 = rectangle.getWidth() - basefont.getWidthPoint(text, f6) - f3 - 1.0F;
        f5 = (rectangle.getHeight() - basefont.getFontDescriptor(1, f6)) / 2.0F;
        rectangle1 = new Rectangle(rectangle.getLeft() + f9, rectangle.getBottom() + f9, f4 - 1.0F, rectangle.getTop() - f9);
        if(f5 < rectangle.getBottom() + f3)
            f5 = rectangle.getBottom() + f3;
        if(rectangle1 != null && (rectangle1.getWidth() <= 0.0F || rectangle1.getHeight() <= 0.0F))
            rectangle1 = null;
        boolean flag1 = false;
        float f14 = 0.0F;
        float f15 = 0.0F;
        PdfArray pdfarray = null;
        if(rectangle1 != null)
            if(image != null)
            {
                tp = new PdfTemplate(writer);
                tp.setBoundingBox(new Rectangle(image));
                writer.addDirectTemplateSimple(tp, PdfName.FRM);
                tp.addImage(image, image.getWidth(), 0.0F, 0.0F, image.getHeight(), 0.0F, 0.0F);
                flag1 = true;
                f14 = tp.getBoundingBox().getWidth();
                f15 = tp.getBoundingBox().getHeight();
            } else
            if(template != null)
            {
                tp = new PdfTemplate(writer);
                tp.setBoundingBox(new Rectangle(template.getWidth(), template.getHeight()));
                writer.addDirectTemplateSimple(tp, PdfName.FRM);
                tp.addTemplate(template, template.getBoundingBox().getLeft(), template.getBoundingBox().getBottom());
                flag1 = true;
                f14 = tp.getBoundingBox().getWidth();
                f15 = tp.getBoundingBox().getHeight();
            } else
            if(iconReference != null)
            {
                PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObject(iconReference);
                if(pdfdictionary != null)
                {
                    Rectangle rectangle2 = PdfReader.getNormalizedRectangle(pdfdictionary.getAsArray(PdfName.BBOX));
                    pdfarray = pdfdictionary.getAsArray(PdfName.MATRIX);
                    flag1 = true;
                    f14 = rectangle2.getWidth();
                    f15 = rectangle2.getHeight();
                }
            }
        if(flag1)
        {
            float f16 = rectangle1.getWidth() / f14;
            float f17 = rectangle1.getHeight() / f15;
            if(proportionalIcon)
            {
                switch(scaleIcon)
                {
                case 3: // '\003'
                    f16 = Math.min(f16, f17);
                    f16 = Math.min(f16, 1.0F);
                    break;

                case 4: // '\004'
                    f16 = Math.min(f16, f17);
                    f16 = Math.max(f16, 1.0F);
                    break;

                case 2: // '\002'
                    f16 = 1.0F;
                    break;

                default:
                    f16 = Math.min(f16, f17);
                    break;
                }
                f17 = f16;
            } else
            {
                switch(scaleIcon)
                {
                case 3: // '\003'
                    f16 = Math.min(f16, 1.0F);
                    f17 = Math.min(f17, 1.0F);
                    break;

                case 4: // '\004'
                    f16 = Math.max(f16, 1.0F);
                    f17 = Math.max(f17, 1.0F);
                    break;

                case 2: // '\002'
                    f16 = f17 = 1.0F;
                    break;
                }
            }
            float f18 = rectangle1.getLeft() + (rectangle1.getWidth() - f14 * f16) * iconHorizontalAdjustment;
            float f19 = rectangle1.getBottom() + (rectangle1.getHeight() - f15 * f17) * iconVerticalAdjustment;
            pdfappearance.saveState();
            pdfappearance.rectangle(rectangle1.getLeft(), rectangle1.getBottom(), rectangle1.getWidth(), rectangle1.getHeight());
            pdfappearance.clip();
            pdfappearance.newPath();
            if(tp != null)
            {
                pdfappearance.addTemplate(tp, f16, 0.0F, 0.0F, f17, f18, f19);
            } else
            {
                float f20 = 0.0F;
                float f21 = 0.0F;
                if(pdfarray != null && pdfarray.size() == 6)
                {
                    PdfNumber pdfnumber = pdfarray.getAsNumber(4);
                    if(pdfnumber != null)
                        f20 = pdfnumber.floatValue();
                    pdfnumber = pdfarray.getAsNumber(5);
                    if(pdfnumber != null)
                        f21 = pdfnumber.floatValue();
                }
                pdfappearance.addTemplateReference(iconReference, PdfName.FRM, f16, 0.0F, 0.0F, f17, f18 - f20 * f16, f19 - f21 * f17);
            }
            pdfappearance.restoreState();
        }
        if(!Float.isNaN(f4))
        {
            pdfappearance.saveState();
            pdfappearance.rectangle(f3, f3, rectangle.getWidth() - 2.0F * f3, rectangle.getHeight() - 2.0F * f3);
            pdfappearance.clip();
            pdfappearance.newPath();
            if(textColor == null)
                pdfappearance.resetGrayFill();
            else
                pdfappearance.setColorFill(textColor);
            pdfappearance.beginText();
            pdfappearance.setFontAndSize(basefont, f6);
            pdfappearance.setTextMatrix(f4, f5);
            pdfappearance.showText(text);
            pdfappearance.endText();
            pdfappearance.restoreState();
        }
        return pdfappearance;
    }

    public PdfFormField getField()
        throws IOException, DocumentException
    {
        PdfFormField pdfformfield = PdfFormField.createPushButton(writer);
        pdfformfield.setWidget(box, PdfAnnotation.HIGHLIGHT_INVERT);
        if(fieldName != null)
        {
            pdfformfield.setFieldName(fieldName);
            if((options & 1) != 0)
                pdfformfield.setFieldFlags(1);
            if((options & 2) != 0)
                pdfformfield.setFieldFlags(2);
        }
        if(text != null)
            pdfformfield.setMKNormalCaption(text);
        if(rotation != 0)
            pdfformfield.setMKRotation(rotation);
        pdfformfield.setBorderStyle(new PdfBorderDictionary(borderWidth, borderStyle, new PdfDashPattern(3F)));
        PdfAppearance pdfappearance = getAppearance();
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
        PdfAppearance pdfappearance1 = (PdfAppearance)pdfappearance.getDuplicate();
        pdfappearance1.setFontAndSize(getRealFont(), fontSize);
        if(textColor == null)
            pdfappearance1.setGrayFill(0.0F);
        else
            pdfappearance1.setColorFill(textColor);
        pdfformfield.setDefaultAppearanceString(pdfappearance1);
        if(borderColor != null)
            pdfformfield.setMKBorderColor(borderColor);
        if(backgroundColor != null)
            pdfformfield.setMKBackgroundColor(backgroundColor);
        switch(visibility)
        {
        case 1: // '\001'
            pdfformfield.setFlags(6);
            break;

        case 3: // '\003'
            pdfformfield.setFlags(36);
            break;

        default:
            pdfformfield.setFlags(4);
            break;

        case 2: // '\002'
            break;
        }
        if(tp != null)
            pdfformfield.setMKNormalIcon(tp);
        pdfformfield.setMKTextPosition(layout - 1);
        PdfName pdfname = PdfName.A;
        if(scaleIcon == 3)
            pdfname = PdfName.B;
        else
        if(scaleIcon == 4)
            pdfname = PdfName.S;
        else
        if(scaleIcon == 2)
            pdfname = PdfName.N;
        pdfformfield.setMKIconFit(pdfname, proportionalIcon ? PdfName.P : PdfName.A, iconHorizontalAdjustment, iconVerticalAdjustment, iconFitToBounds);
        return pdfformfield;
    }

    public boolean isIconFitToBounds()
    {
        return iconFitToBounds;
    }

    public void setIconFitToBounds(boolean flag)
    {
        iconFitToBounds = flag;
    }

    public PRIndirectReference getIconReference()
    {
        return iconReference;
    }

    public void setIconReference(PRIndirectReference prindirectreference)
    {
        iconReference = prindirectreference;
    }

    public static final int LAYOUT_LABEL_ONLY = 1;
    public static final int LAYOUT_ICON_ONLY = 2;
    public static final int LAYOUT_ICON_TOP_LABEL_BOTTOM = 3;
    public static final int LAYOUT_LABEL_TOP_ICON_BOTTOM = 4;
    public static final int LAYOUT_ICON_LEFT_LABEL_RIGHT = 5;
    public static final int LAYOUT_LABEL_LEFT_ICON_RIGHT = 6;
    public static final int LAYOUT_LABEL_OVER_ICON = 7;
    public static final int SCALE_ICON_ALWAYS = 1;
    public static final int SCALE_ICON_NEVER = 2;
    public static final int SCALE_ICON_IS_TOO_BIG = 3;
    public static final int SCALE_ICON_IS_TOO_SMALL = 4;
    private int layout;
    private Image image;
    private PdfTemplate template;
    private int scaleIcon;
    private boolean proportionalIcon;
    private float iconVerticalAdjustment;
    private float iconHorizontalAdjustment;
    private boolean iconFitToBounds;
    private PdfTemplate tp;
    private PRIndirectReference iconReference;
}
