// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.awt.Color;
import java.io.IOException;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseField, FontSelector, BaseFont, ColumnText, 
//            PdfBorderDictionary, PdfDashPattern, PdfAppearance, PdfNumber, 
//            GrayColor, PdfFormField, PdfAnnotation, PdfName, 
//            PdfWriter

public class TextField extends BaseField
{

    public TextField(PdfWriter pdfwriter, Rectangle rectangle, String s)
    {
        super(pdfwriter, rectangle, s);
    }

    private static boolean checkRTL(String s)
    {
        if(s == null || s.length() == 0)
            return false;
        char ac[] = s.toCharArray();
        for(int i = 0; i < ac.length; i++)
        {
            char c = ac[i];
            if(c >= '\u0590' && c < '\u0780')
                return true;
        }

        return false;
    }

    private static void changeFontSize(Phrase phrase, float f)
    {
        for(int i = 0; i < phrase.size(); i++)
            ((Chunk)phrase.get(i)).getFont().setSize(f);

    }

    private Phrase composePhrase(String s, BaseFont basefont, Color color, float f)
    {
        Phrase phrase = null;
        if(extensionFont == null && (substitutionFonts == null || substitutionFonts.isEmpty()))
        {
            phrase = new Phrase(new Chunk(s, new Font(basefont, f, 0, color)));
        } else
        {
            FontSelector fontselector = new FontSelector();
            fontselector.addFont(new Font(basefont, f, 0, color));
            if(extensionFont != null)
                fontselector.addFont(new Font(extensionFont, f, 0, color));
            if(substitutionFonts != null)
            {
                for(int i = 0; i < substitutionFonts.size(); i++)
                    fontselector.addFont(new Font((BaseFont)substitutionFonts.get(i), f, 0, color));

            }
            phrase = fontselector.process(s);
        }
        return phrase;
    }

    public static String removeCRLF(String s)
    {
        if(s.indexOf('\n') >= 0 || s.indexOf('\r') >= 0)
        {
            char ac[] = s.toCharArray();
            StringBuffer stringbuffer = new StringBuffer(ac.length);
            for(int i = 0; i < ac.length; i++)
            {
                char c = ac[i];
                if(c == '\n')
                {
                    stringbuffer.append(' ');
                    continue;
                }
                if(c == '\r')
                {
                    stringbuffer.append(' ');
                    if(i < ac.length - 1 && ac[i + 1] == '\n')
                        i++;
                } else
                {
                    stringbuffer.append(c);
                }
            }

            return stringbuffer.toString();
        } else
        {
            return s;
        }
    }

    public static String obfuscatePassword(String s)
    {
        char ac[] = new char[s.length()];
        for(int i = 0; i < s.length(); i++)
            ac[i] = '*';

        return new String(ac);
    }

    public PdfAppearance getAppearance()
        throws IOException, DocumentException
    {
        PdfAppearance pdfappearance = getBorderAppearance();
        pdfappearance.beginVariableText();
        if(text == null || text.length() == 0)
        {
            pdfappearance.endVariableText();
            return pdfappearance;
        }
        boolean flag = borderStyle == 2 || borderStyle == 3;
        float f = box.getHeight() - borderWidth * 2.0F - extraMarginTop;
        float f1 = borderWidth;
        if(flag)
        {
            f -= borderWidth * 2.0F;
            f1 *= 2.0F;
        }
        float f2 = Math.max(f1, 1.0F);
        float f3 = Math.min(f1, f2);
        pdfappearance.saveState();
        pdfappearance.rectangle(f3, f3, box.getWidth() - 2.0F * f3, box.getHeight() - 2.0F * f3);
        pdfappearance.clip();
        pdfappearance.newPath();
        String s;
        if((options & 0x2000) != 0)
            s = obfuscatePassword(text);
        else
        if((options & 0x1000) == 0)
            s = removeCRLF(text);
        else
            s = text;
        BaseFont basefont = getRealFont();
        Object obj = textColor != null ? ((Object) (textColor)) : ((Object) (GrayColor.GRAYBLACK));
        byte byte0 = ((byte)(checkRTL(s) ? 2 : 1));
        float f4 = fontSize;
        Phrase phrase = composePhrase(s, basefont, ((Color) (obj)), f4);
        if((options & 0x1000) != 0)
        {
            float f5 = box.getWidth() - 4F * f2 - extraMarginLeft;
            float f8 = basefont.getFontDescriptor(8, 1.0F) - basefont.getFontDescriptor(6, 1.0F);
            ColumnText columntext = new ColumnText(null);
            if(f4 == 0.0F)
            {
                f4 = f / f8;
                if(f4 > 4F)
                {
                    if(f4 > 12F)
                        f4 = 12F;
                    float f13 = Math.max((f4 - 4F) / 10F, 0.2F);
                    columntext.setSimpleColumn(0.0F, -f, f5, 0.0F);
                    columntext.setAlignment(alignment);
                    columntext.setRunDirection(byte0);
                    do
                    {
                        if(f4 <= 4F)
                            break;
                        columntext.setYLine(0.0F);
                        changeFontSize(phrase, f4);
                        columntext.setText(phrase);
                        columntext.setLeading(f8 * f4);
                        int k = columntext.go(true);
                        if((k & 2) == 0)
                            break;
                        f4 -= f13;
                    } while(true);
                }
                if(f4 < 4F)
                    f4 = 4F;
            }
            changeFontSize(phrase, f4);
            columntext.setCanvas(pdfappearance);
            float f14 = f4 * f8;
            float f16 = (f2 + f) - basefont.getFontDescriptor(8, f4);
            columntext.setSimpleColumn(extraMarginLeft + 2.0F * f2, -20000F, box.getWidth() - 2.0F * f2, f16 + f14);
            columntext.setLeading(f14);
            columntext.setAlignment(alignment);
            columntext.setRunDirection(byte0);
            columntext.setText(phrase);
            columntext.go();
        } else
        {
            if(f4 == 0.0F)
            {
                float f6 = f / (basefont.getFontDescriptor(7, 1.0F) - basefont.getFontDescriptor(6, 1.0F));
                changeFontSize(phrase, 1.0F);
                float f9 = ColumnText.getWidth(phrase, byte0, 0);
                if(f9 == 0.0F)
                    f4 = f6;
                else
                    f4 = Math.min(f6, (box.getWidth() - extraMarginLeft - 4F * f2) / f9);
                if(f4 < 4F)
                    f4 = 4F;
            }
            changeFontSize(phrase, f4);
            float f7 = f3 + (box.getHeight() - 2.0F * f3 - basefont.getFontDescriptor(1, f4)) / 2.0F;
            if(f7 < f3)
                f7 = f3;
            if(f7 - f3 < -basefont.getFontDescriptor(3, f4))
            {
                float f10 = -basefont.getFontDescriptor(3, f4) + f3;
                float f12 = box.getHeight() - f3 - basefont.getFontDescriptor(1, f4);
                f7 = Math.min(f10, Math.max(f7, f12));
            }
            if((options & 0x1000000) != 0 && maxCharacterLength > 0)
            {
                int i = Math.min(maxCharacterLength, s.length());
                int j = 0;
                if(alignment == 2)
                    j = maxCharacterLength - i;
                else
                if(alignment == 1)
                    j = (maxCharacterLength - i) / 2;
                float f15 = (box.getWidth() - extraMarginLeft) / (float)maxCharacterLength;
                float f17 = f15 / 2.0F + (float)j * f15;
                if(textColor == null)
                    pdfappearance.setGrayFill(0.0F);
                else
                    pdfappearance.setColorFill(textColor);
                pdfappearance.beginText();
                for(int l = 0; l < phrase.size(); l++)
                {
                    Chunk chunk = (Chunk)phrase.get(l);
                    BaseFont basefont1 = chunk.getFont().getBaseFont();
                    pdfappearance.setFontAndSize(basefont1, f4);
                    StringBuffer stringbuffer = chunk.append("");
                    for(int i1 = 0; i1 < stringbuffer.length(); i1++)
                    {
                        String s1 = stringbuffer.substring(i1, i1 + 1);
                        float f18 = basefont1.getWidthPoint(s1, f4);
                        pdfappearance.setTextMatrix((extraMarginLeft + f17) - f18 / 2.0F, f7 - extraMarginTop);
                        pdfappearance.showText(s1);
                        f17 += f15;
                    }

                }

                pdfappearance.endText();
            } else
            {
                float f11;
                switch(alignment)
                {
                case 2: // '\002'
                    f11 = (extraMarginLeft + box.getWidth()) - 2.0F * f2;
                    break;

                case 1: // '\001'
                    f11 = extraMarginLeft + box.getWidth() / 2.0F;
                    break;

                default:
                    f11 = extraMarginLeft + 2.0F * f2;
                    break;
                }
                ColumnText.showTextAligned(pdfappearance, alignment, phrase, f11, f7 - extraMarginTop, 0.0F, byte0, 0);
            }
        }
        pdfappearance.restoreState();
        pdfappearance.endVariableText();
        return pdfappearance;
    }

    PdfAppearance getListAppearance()
        throws IOException, DocumentException
    {
        PdfAppearance pdfappearance = getBorderAppearance();
        pdfappearance.beginVariableText();
        if(choices == null || choices.length == 0)
        {
            pdfappearance.endVariableText();
            return pdfappearance;
        }
        int i = choiceSelection;
        if(i >= choices.length)
            i = choices.length - 1;
        if(i < 0)
            i = 0;
        BaseFont basefont = getRealFont();
        float f = fontSize;
        if(f == 0.0F)
            f = 12F;
        boolean flag = borderStyle == 2 || borderStyle == 3;
        float f1 = box.getHeight() - borderWidth * 2.0F;
        float f2 = borderWidth;
        if(flag)
        {
            f1 -= borderWidth * 2.0F;
            f2 *= 2.0F;
        }
        float f3 = basefont.getFontDescriptor(8, f) - basefont.getFontDescriptor(6, f);
        int j = (int)(f1 / f3) + 1;
        int k = 0;
        int l = 0;
        l = i + j / 2 + 1;
        k = l - j;
        if(k < 0)
        {
            l += k;
            k = 0;
        }
        l = k + j;
        if(l > choices.length)
            l = choices.length;
        topFirst = k;
        pdfappearance.saveState();
        pdfappearance.rectangle(f2, f2, box.getWidth() - 2.0F * f2, box.getHeight() - 2.0F * f2);
        pdfappearance.clip();
        pdfappearance.newPath();
        Object obj = textColor != null ? ((Object) (textColor)) : ((Object) (GrayColor.GRAYBLACK));
        pdfappearance.setColorFill(new Color(10, 36, 106));
        pdfappearance.rectangle(f2, (f2 + f1) - (float)((i - k) + 1) * f3, box.getWidth() - 2.0F * f2, f3);
        pdfappearance.fill();
        float f4 = f2 * 2.0F;
        float f5 = (f2 + f1) - basefont.getFontDescriptor(8, f);
        for(int i1 = k; i1 < l;)
        {
            String s = choices[i1];
            byte byte0 = ((byte)(checkRTL(s) ? 2 : 1));
            s = removeCRLF(s);
            Phrase phrase = composePhrase(s, basefont, ((Color) (i1 != i ? ((Color) (obj)) : ((Color) (GrayColor.GRAYWHITE)))), f);
            ColumnText.showTextAligned(pdfappearance, 0, phrase, f4, f5, 0.0F, byte0, 0);
            i1++;
            f5 -= f3;
        }

        pdfappearance.restoreState();
        pdfappearance.endVariableText();
        return pdfappearance;
    }

    public PdfFormField getTextField()
        throws IOException, DocumentException
    {
        if(maxCharacterLength <= 0)
            options &= 0xfeffffff;
        if((options & 0x1000000) != 0)
            options &= 0xffffefff;
        PdfFormField pdfformfield = PdfFormField.createTextField(writer, false, false, maxCharacterLength);
        pdfformfield.setWidget(box, PdfAnnotation.HIGHLIGHT_INVERT);
        switch(alignment)
        {
        case 1: // '\001'
            pdfformfield.setQuadding(1);
            break;

        case 2: // '\002'
            pdfformfield.setQuadding(2);
            break;
        }
        if(rotation != 0)
            pdfformfield.setMKRotation(rotation);
        if(fieldName != null)
        {
            pdfformfield.setFieldName(fieldName);
            if(!"".equals(text))
                pdfformfield.setValueAsString(text);
            if(defaultText != null)
                pdfformfield.setDefaultValueAsString(defaultText);
            if((options & 1) != 0)
                pdfformfield.setFieldFlags(1);
            if((options & 2) != 0)
                pdfformfield.setFieldFlags(2);
            if((options & 0x1000) != 0)
                pdfformfield.setFieldFlags(4096);
            if((options & 0x800000) != 0)
                pdfformfield.setFieldFlags(0x800000);
            if((options & 0x2000) != 0)
                pdfformfield.setFieldFlags(8192);
            if((options & 0x100000) != 0)
                pdfformfield.setFieldFlags(0x100000);
            if((options & 0x400000) != 0)
                pdfformfield.setFieldFlags(0x400000);
            if((options & 0x1000000) != 0)
                pdfformfield.setFieldFlags(0x1000000);
        }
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
        return pdfformfield;
    }

    public PdfFormField getComboField()
        throws IOException, DocumentException
    {
        return getChoiceField(false);
    }

    public PdfFormField getListField()
        throws IOException, DocumentException
    {
        return getChoiceField(true);
    }

    protected PdfFormField getChoiceField(boolean flag)
        throws IOException, DocumentException
    {
        options &= 0xfeffefff;
        String as[] = choices;
        if(as == null)
            as = new String[0];
        int i = choiceSelection;
        if(i >= as.length)
            i = as.length - 1;
        if(text == null)
            text = "";
        if(i >= 0)
            text = as[i];
        if(i < 0)
            i = 0;
        PdfFormField pdfformfield = null;
        String as1[][] = (String[][])null;
        if(choiceExports == null)
        {
            if(flag)
                pdfformfield = PdfFormField.createList(writer, as, i);
            else
                pdfformfield = PdfFormField.createCombo(writer, (options & 0x40000) != 0, as, i);
        } else
        {
            as1 = new String[as.length][2];
            for(int j = 0; j < as1.length; j++)
                as1[j][0] = as1[j][1] = as[j];

            int k = Math.min(as.length, choiceExports.length);
            for(int l = 0; l < k; l++)
                if(choiceExports[l] != null)
                    as1[l][0] = choiceExports[l];

            if(flag)
                pdfformfield = PdfFormField.createList(writer, as1, i);
            else
                pdfformfield = PdfFormField.createCombo(writer, (options & 0x40000) != 0, as1, i);
        }
        pdfformfield.setWidget(box, PdfAnnotation.HIGHLIGHT_INVERT);
        if(rotation != 0)
            pdfformfield.setMKRotation(rotation);
        if(fieldName != null)
        {
            pdfformfield.setFieldName(fieldName);
            if(as.length > 0)
                if(as1 != null)
                {
                    pdfformfield.setValueAsString(as1[i][0]);
                    pdfformfield.setDefaultValueAsString(as1[i][0]);
                } else
                {
                    pdfformfield.setValueAsString(text);
                    pdfformfield.setDefaultValueAsString(text);
                }
            if((options & 1) != 0)
                pdfformfield.setFieldFlags(1);
            if((options & 2) != 0)
                pdfformfield.setFieldFlags(2);
            if((options & 0x400000) != 0)
                pdfformfield.setFieldFlags(0x400000);
        }
        pdfformfield.setBorderStyle(new PdfBorderDictionary(borderWidth, borderStyle, new PdfDashPattern(3F)));
        PdfAppearance pdfappearance;
        if(flag)
        {
            pdfappearance = getListAppearance();
            if(topFirst > 0)
                pdfformfield.put(PdfName.TI, new PdfNumber(topFirst));
        } else
        {
            pdfappearance = getAppearance();
        }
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
        return pdfformfield;
    }

    public String getDefaultText()
    {
        return defaultText;
    }

    public void setDefaultText(String s)
    {
        defaultText = s;
    }

    public String[] getChoices()
    {
        return choices;
    }

    public void setChoices(String as[])
    {
        choices = as;
    }

    public String[] getChoiceExports()
    {
        return choiceExports;
    }

    public void setChoiceExports(String as[])
    {
        choiceExports = as;
    }

    public int getChoiceSelection()
    {
        return choiceSelection;
    }

    public void setChoiceSelection(int i)
    {
        choiceSelection = i;
    }

    int getTopFirst()
    {
        return topFirst;
    }

    public void setExtraMargin(float f, float f1)
    {
        extraMarginLeft = f;
        extraMarginTop = f1;
    }

    public ArrayList getSubstitutionFonts()
    {
        return substitutionFonts;
    }

    public void setSubstitutionFonts(ArrayList arraylist)
    {
        substitutionFonts = arraylist;
    }

    public BaseFont getExtensionFont()
    {
        return extensionFont;
    }

    public void setExtensionFont(BaseFont basefont)
    {
        extensionFont = basefont;
    }

    private String defaultText;
    private String choices[];
    private String choiceExports[];
    private int choiceSelection;
    private int topFirst;
    private float extraMarginLeft;
    private float extraMarginTop;
    private ArrayList substitutionFonts;
    private BaseFont extensionFont;
}
