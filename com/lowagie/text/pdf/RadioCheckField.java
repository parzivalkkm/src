// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseField, PdfBorderDictionary, PdfDashPattern, PdfAppearance, 
//            BaseFont, PdfFormField, PdfAnnotation, PdfWriter

public class RadioCheckField extends BaseField
{

    public RadioCheckField(PdfWriter pdfwriter, Rectangle rectangle, String s, String s1)
    {
        super(pdfwriter, rectangle, s);
        setOnValue(s1);
        setCheckType(2);
    }

    public int getCheckType()
    {
        return checkType;
    }

    public void setCheckType(int i)
    {
        if(i < 1 || i > 6)
            i = 2;
        checkType = i;
        setText(typeChars[i - 1]);
        try
        {
            setFont(BaseFont.createFont("ZapfDingbats", "Cp1252", false));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public String getOnValue()
    {
        return onValue;
    }

    public void setOnValue(String s)
    {
        onValue = s;
    }

    public boolean isChecked()
    {
        return checked;
    }

    public void setChecked(boolean flag)
    {
        checked = flag;
    }

    public PdfAppearance getAppearance(boolean flag, boolean flag1)
        throws IOException, DocumentException
    {
        if(flag && checkType == 2)
            return getAppearanceRadioCircle(flag1);
        PdfAppearance pdfappearance = getBorderAppearance();
        if(!flag1)
            return pdfappearance;
        BaseFont basefont = getRealFont();
        boolean flag2 = borderStyle == 2 || borderStyle == 3;
        float f = box.getHeight() - borderWidth * 2.0F;
        float f1 = borderWidth;
        if(flag2)
        {
            f -= borderWidth * 2.0F;
            f1 *= 2.0F;
        }
        float f2 = flag2 ? 2.0F * borderWidth : borderWidth;
        f2 = Math.max(f2, 1.0F);
        float f3 = Math.min(f1, f2);
        float f4 = box.getWidth() - 2.0F * f3;
        float f5 = box.getHeight() - 2.0F * f3;
        float f6 = fontSize;
        if(f6 == 0.0F)
        {
            float f7 = basefont.getWidthPoint(text, 1.0F);
            if(f7 == 0.0F)
                f6 = 12F;
            else
                f6 = f4 / f7;
            float f8 = f / basefont.getFontDescriptor(1, 1.0F);
            f6 = Math.min(f6, f8);
        }
        pdfappearance.saveState();
        pdfappearance.rectangle(f3, f3, f4, f5);
        pdfappearance.clip();
        pdfappearance.newPath();
        if(textColor == null)
            pdfappearance.resetGrayFill();
        else
            pdfappearance.setColorFill(textColor);
        pdfappearance.beginText();
        pdfappearance.setFontAndSize(basefont, f6);
        pdfappearance.setTextMatrix((box.getWidth() - basefont.getWidthPoint(text, f6)) / 2.0F, (box.getHeight() - basefont.getAscentPoint(text, f6)) / 2.0F);
        pdfappearance.showText(text);
        pdfappearance.endText();
        pdfappearance.restoreState();
        return pdfappearance;
    }

    public PdfAppearance getAppearanceRadioCircle(boolean flag)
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
        Rectangle rectangle = new Rectangle(pdfappearance.getBoundingBox());
        float f = rectangle.getWidth() / 2.0F;
        float f1 = rectangle.getHeight() / 2.0F;
        float f2 = (Math.min(rectangle.getWidth(), rectangle.getHeight()) - borderWidth) / 2.0F;
        if(f2 <= 0.0F)
            return pdfappearance;
        if(backgroundColor != null)
        {
            pdfappearance.setColorFill(backgroundColor);
            pdfappearance.circle(f, f1, f2 + borderWidth / 2.0F);
            pdfappearance.fill();
        }
        if(borderWidth > 0.0F && borderColor != null)
        {
            pdfappearance.setLineWidth(borderWidth);
            pdfappearance.setColorStroke(borderColor);
            pdfappearance.circle(f, f1, f2);
            pdfappearance.stroke();
        }
        if(flag)
        {
            if(textColor == null)
                pdfappearance.resetGrayFill();
            else
                pdfappearance.setColorFill(textColor);
            pdfappearance.circle(f, f1, f2 / 2.0F);
            pdfappearance.fill();
        }
        return pdfappearance;
    }

    public PdfFormField getRadioGroup(boolean flag, boolean flag1)
    {
        PdfFormField pdfformfield = PdfFormField.createRadioButton(writer, flag);
        if(flag1)
            pdfformfield.setFieldFlags(0x2000000);
        pdfformfield.setFieldName(fieldName);
        if((options & 1) != 0)
            pdfformfield.setFieldFlags(1);
        if((options & 2) != 0)
            pdfformfield.setFieldFlags(2);
        pdfformfield.setValueAsName(checked ? onValue : "Off");
        return pdfformfield;
    }

    public PdfFormField getRadioField()
        throws IOException, DocumentException
    {
        return getField(true);
    }

    public PdfFormField getCheckField()
        throws IOException, DocumentException
    {
        return getField(false);
    }

    protected PdfFormField getField(boolean flag)
        throws IOException, DocumentException
    {
        PdfFormField pdfformfield = null;
        if(flag)
            pdfformfield = PdfFormField.createEmpty(writer);
        else
            pdfformfield = PdfFormField.createCheckBox(writer);
        pdfformfield.setWidget(box, PdfAnnotation.HIGHLIGHT_INVERT);
        if(!flag)
        {
            pdfformfield.setFieldName(fieldName);
            if((options & 1) != 0)
                pdfformfield.setFieldFlags(1);
            if((options & 2) != 0)
                pdfformfield.setFieldFlags(2);
            pdfformfield.setValueAsName(checked ? onValue : "Off");
        }
        if(text != null)
            pdfformfield.setMKNormalCaption(text);
        if(rotation != 0)
            pdfformfield.setMKRotation(rotation);
        pdfformfield.setBorderStyle(new PdfBorderDictionary(borderWidth, borderStyle, new PdfDashPattern(3F)));
        PdfAppearance pdfappearance = getAppearance(flag, true);
        PdfAppearance pdfappearance1 = getAppearance(flag, false);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, onValue, pdfappearance);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, "Off", pdfappearance1);
        pdfformfield.setAppearanceState(checked ? onValue : "Off");
        PdfAppearance pdfappearance2 = (PdfAppearance)pdfappearance.getDuplicate();
        pdfappearance2.setFontAndSize(getRealFont(), fontSize);
        if(textColor == null)
            pdfappearance2.setGrayFill(0.0F);
        else
            pdfappearance2.setColorFill(textColor);
        pdfformfield.setDefaultAppearanceString(pdfappearance2);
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
        return pdfformfield;
    }

    public static final int TYPE_CHECK = 1;
    public static final int TYPE_CIRCLE = 2;
    public static final int TYPE_CROSS = 3;
    public static final int TYPE_DIAMOND = 4;
    public static final int TYPE_SQUARE = 5;
    public static final int TYPE_STAR = 6;
    private static String typeChars[] = {
        "4", "l", "8", "u", "n", "H"
    };
    private int checkType;
    private String onValue;
    private boolean checked;

}
