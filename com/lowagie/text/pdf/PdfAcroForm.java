// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Rectangle;
import java.awt.Color;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PdfBoolean, PdfNumber, 
//            PdfTemplate, PdfString, PdfFormField, PdfAppearance, 
//            PdfBorderDictionary, PdfName, PdfWriter, PdfAction, 
//            PdfAnnotation, BaseFont, PdfIndirectReference, PdfContentByte

public class PdfAcroForm extends PdfDictionary
{

    public PdfAcroForm(PdfWriter pdfwriter)
    {
        fieldTemplates = new HashMap();
        documentFields = new PdfArray();
        calculationOrder = new PdfArray();
        sigFlags = 0;
        writer = pdfwriter;
    }

    public void setNeedAppearances(boolean flag)
    {
        put(PdfName.NEEDAPPEARANCES, new PdfBoolean(flag));
    }

    public void addFieldTemplates(HashMap hashmap)
    {
        fieldTemplates.putAll(hashmap);
    }

    public void addDocumentField(PdfIndirectReference pdfindirectreference)
    {
        documentFields.add(pdfindirectreference);
    }

    public boolean isValid()
    {
        if(documentFields.size() == 0)
            return false;
        put(PdfName.FIELDS, documentFields);
        if(sigFlags != 0)
            put(PdfName.SIGFLAGS, new PdfNumber(sigFlags));
        if(calculationOrder.size() > 0)
            put(PdfName.CO, calculationOrder);
        if(fieldTemplates.isEmpty())
            return true;
        PdfDictionary pdfdictionary = new PdfDictionary();
        PdfTemplate pdftemplate;
        for(Iterator iterator = fieldTemplates.keySet().iterator(); iterator.hasNext(); PdfFormField.mergeResources(pdfdictionary, (PdfDictionary)pdftemplate.getResources()))
            pdftemplate = (PdfTemplate)iterator.next();

        put(PdfName.DR, pdfdictionary);
        put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
        PdfDictionary pdfdictionary1 = (PdfDictionary)pdfdictionary.get(PdfName.FONT);
        if(pdfdictionary1 != null)
            writer.eliminateFontSubset(pdfdictionary1);
        return true;
    }

    public void addCalculationOrder(PdfFormField pdfformfield)
    {
        calculationOrder.add(pdfformfield.getIndRef());
    }

    public void setSigFlags(int i)
    {
        sigFlags |= i;
    }

    public void addFormField(PdfFormField pdfformfield)
    {
        writer.addAnnotation(pdfformfield);
    }

    public PdfFormField addHtmlPostButton(String s, String s1, String s2, String s3, BaseFont basefont, float f, float f1, 
            float f2, float f3, float f4)
    {
        PdfAction pdfaction = PdfAction.createSubmitForm(s3, null, 4);
        PdfFormField pdfformfield = new PdfFormField(writer, f1, f2, f3, f4, pdfaction);
        setButtonParams(pdfformfield, 0x10000, s, s2);
        drawButton(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addResetButton(String s, String s1, String s2, BaseFont basefont, float f, float f1, float f2, 
            float f3, float f4)
    {
        PdfAction pdfaction = PdfAction.createResetForm(null, 0);
        PdfFormField pdfformfield = new PdfFormField(writer, f1, f2, f3, f4, pdfaction);
        setButtonParams(pdfformfield, 0x10000, s, s2);
        drawButton(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addMap(String s, String s1, String s2, PdfContentByte pdfcontentbyte, float f, float f1, float f2, 
            float f3)
    {
        PdfAction pdfaction = PdfAction.createSubmitForm(s2, null, 20);
        PdfFormField pdfformfield = new PdfFormField(writer, f, f1, f2, f3, pdfaction);
        setButtonParams(pdfformfield, 0x10000, s, null);
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        pdfappearance.add(pdfcontentbyte);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public void setButtonParams(PdfFormField pdfformfield, int i, String s, String s1)
    {
        pdfformfield.setButton(i);
        pdfformfield.setFlags(4);
        pdfformfield.setPage();
        pdfformfield.setFieldName(s);
        if(s1 != null)
            pdfformfield.setValueAsString(s1);
    }

    public void drawButton(PdfFormField pdfformfield, String s, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f3 - f1, f4 - f2);
        pdfappearance.drawButton(0.0F, 0.0F, f3 - f1, f4 - f2, s, basefont, f);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
    }

    public PdfFormField addHiddenField(String s, String s1)
    {
        PdfFormField pdfformfield = PdfFormField.createEmpty(writer);
        pdfformfield.setFieldName(s);
        pdfformfield.setValueAsName(s1);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addSingleLineTextField(String s, String s1, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createTextField(writer, false, false, 0);
        setTextFieldParams(pdfformfield, s1, s, f1, f2, f3, f4);
        drawSingleLineOfText(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addMultiLineTextField(String s, String s1, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createTextField(writer, true, false, 0);
        setTextFieldParams(pdfformfield, s1, s, f1, f2, f3, f4);
        drawMultiLineOfText(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addSingleLinePasswordField(String s, String s1, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createTextField(writer, false, true, 0);
        setTextFieldParams(pdfformfield, s1, s, f1, f2, f3, f4);
        drawSingleLineOfText(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public void setTextFieldParams(PdfFormField pdfformfield, String s, String s1, float f, float f1, float f2, float f3)
    {
        pdfformfield.setWidget(new Rectangle(f, f1, f2, f3), PdfAnnotation.HIGHLIGHT_INVERT);
        pdfformfield.setValueAsString(s);
        pdfformfield.setDefaultValueAsString(s);
        pdfformfield.setFieldName(s1);
        pdfformfield.setFlags(4);
        pdfformfield.setPage();
    }

    public void drawSingleLineOfText(PdfFormField pdfformfield, String s, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f3 - f1, f4 - f2);
        PdfAppearance pdfappearance1 = (PdfAppearance)pdfappearance.getDuplicate();
        pdfappearance1.setFontAndSize(basefont, f);
        pdfappearance1.resetRGBColorFill();
        pdfformfield.setDefaultAppearanceString(pdfappearance1);
        pdfappearance.drawTextField(0.0F, 0.0F, f3 - f1, f4 - f2);
        pdfappearance.beginVariableText();
        pdfappearance.saveState();
        pdfappearance.rectangle(3F, 3F, f3 - f1 - 6F, f4 - f2 - 6F);
        pdfappearance.clip();
        pdfappearance.newPath();
        pdfappearance.beginText();
        pdfappearance.setFontAndSize(basefont, f);
        pdfappearance.resetRGBColorFill();
        pdfappearance.setTextMatrix(4F, (f4 - f2) / 2.0F - f * 0.3F);
        pdfappearance.showText(s);
        pdfappearance.endText();
        pdfappearance.restoreState();
        pdfappearance.endVariableText();
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
    }

    public void drawMultiLineOfText(PdfFormField pdfformfield, String s, BaseFont basefont, float f, float f1, float f2, float f3, 
            float f4)
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f3 - f1, f4 - f2);
        PdfAppearance pdfappearance1 = (PdfAppearance)pdfappearance.getDuplicate();
        pdfappearance1.setFontAndSize(basefont, f);
        pdfappearance1.resetRGBColorFill();
        pdfformfield.setDefaultAppearanceString(pdfappearance1);
        pdfappearance.drawTextField(0.0F, 0.0F, f3 - f1, f4 - f2);
        pdfappearance.beginVariableText();
        pdfappearance.saveState();
        pdfappearance.rectangle(3F, 3F, f3 - f1 - 6F, f4 - f2 - 6F);
        pdfappearance.clip();
        pdfappearance.newPath();
        pdfappearance.beginText();
        pdfappearance.setFontAndSize(basefont, f);
        pdfappearance.resetRGBColorFill();
        pdfappearance.setTextMatrix(4F, 5F);
        StringTokenizer stringtokenizer = new StringTokenizer(s, "\n");
        float f5 = f4 - f2;
        for(; stringtokenizer.hasMoreTokens(); pdfappearance.showTextAligned(0, stringtokenizer.nextToken(), 3F, f5, 0.0F))
            f5 -= f * 1.2F;

        pdfappearance.endText();
        pdfappearance.restoreState();
        pdfappearance.endVariableText();
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
    }

    public PdfFormField addCheckBox(String s, String s1, boolean flag, float f, float f1, float f2, float f3)
    {
        PdfFormField pdfformfield = PdfFormField.createCheckBox(writer);
        setCheckBoxParams(pdfformfield, s, s1, flag, f, f1, f2, f3);
        drawCheckBoxAppearences(pdfformfield, s1, f, f1, f2, f3);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public void setCheckBoxParams(PdfFormField pdfformfield, String s, String s1, boolean flag, float f, float f1, float f2, 
            float f3)
    {
        pdfformfield.setWidget(new Rectangle(f, f1, f2, f3), PdfAnnotation.HIGHLIGHT_TOGGLE);
        pdfformfield.setFieldName(s);
        if(flag)
        {
            pdfformfield.setValueAsName(s1);
            pdfformfield.setAppearanceState(s1);
        } else
        {
            pdfformfield.setValueAsName("Off");
            pdfformfield.setAppearanceState("Off");
        }
        pdfformfield.setFlags(4);
        pdfformfield.setPage();
        pdfformfield.setBorderStyle(new PdfBorderDictionary(1.0F, 0));
    }

    public void drawCheckBoxAppearences(PdfFormField pdfformfield, String s, float f, float f1, float f2, float f3)
    {
        BaseFont basefont = null;
        try
        {
            basefont = BaseFont.createFont("ZapfDingbats", "Cp1252", false);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        float f4 = f3 - f1;
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        PdfAppearance pdfappearance1 = (PdfAppearance)pdfappearance.getDuplicate();
        pdfappearance1.setFontAndSize(basefont, f4);
        pdfappearance1.resetRGBColorFill();
        pdfformfield.setDefaultAppearanceString(pdfappearance1);
        pdfappearance.drawTextField(0.0F, 0.0F, f2 - f, f3 - f1);
        pdfappearance.saveState();
        pdfappearance.resetRGBColorFill();
        pdfappearance.beginText();
        pdfappearance.setFontAndSize(basefont, f4);
        pdfappearance.showTextAligned(1, "4", (f2 - f) / 2.0F, (f3 - f1) / 2.0F - f4 * 0.3F, 0.0F);
        pdfappearance.endText();
        pdfappearance.restoreState();
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, s, pdfappearance);
        PdfAppearance pdfappearance2 = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        pdfappearance2.drawTextField(0.0F, 0.0F, f2 - f, f3 - f1);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, "Off", pdfappearance2);
    }

    public PdfFormField getRadioGroup(String s, String s1, boolean flag)
    {
        PdfFormField pdfformfield = PdfFormField.createRadioButton(writer, flag);
        pdfformfield.setFieldName(s);
        pdfformfield.setValueAsName(s1);
        return pdfformfield;
    }

    public void addRadioGroup(PdfFormField pdfformfield)
    {
        addFormField(pdfformfield);
    }

    public PdfFormField addRadioButton(PdfFormField pdfformfield, String s, float f, float f1, float f2, float f3)
    {
        PdfFormField pdfformfield1 = PdfFormField.createEmpty(writer);
        pdfformfield1.setWidget(new Rectangle(f, f1, f2, f3), PdfAnnotation.HIGHLIGHT_TOGGLE);
        String s1 = ((PdfName)pdfformfield.get(PdfName.V)).toString().substring(1);
        if(s1.equals(s))
            pdfformfield1.setAppearanceState(s);
        else
            pdfformfield1.setAppearanceState("Off");
        drawRadioAppearences(pdfformfield1, s, f, f1, f2, f3);
        pdfformfield.addKid(pdfformfield1);
        return pdfformfield1;
    }

    public void drawRadioAppearences(PdfFormField pdfformfield, String s, float f, float f1, float f2, float f3)
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        pdfappearance.drawRadioField(0.0F, 0.0F, f2 - f, f3 - f1, true);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, s, pdfappearance);
        PdfAppearance pdfappearance1 = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        pdfappearance1.drawRadioField(0.0F, 0.0F, f2 - f, f3 - f1, false);
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, "Off", pdfappearance1);
    }

    public PdfFormField addSelectList(String s, String as[], String s1, BaseFont basefont, float f, float f1, float f2, 
            float f3, float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createList(writer, as, 0);
        setChoiceParams(pdfformfield, s, s1, f1, f2, f3, f4);
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < as.length; i++)
            stringbuffer.append(as[i]).append('\n');

        drawMultiLineOfText(pdfformfield, stringbuffer.toString(), basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addSelectList(String s, String as[][], String s1, BaseFont basefont, float f, float f1, float f2, 
            float f3, float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createList(writer, as, 0);
        setChoiceParams(pdfformfield, s, s1, f1, f2, f3, f4);
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < as.length; i++)
            stringbuffer.append(as[i][1]).append('\n');

        drawMultiLineOfText(pdfformfield, stringbuffer.toString(), basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addComboBox(String s, String as[], String s1, boolean flag, BaseFont basefont, float f, float f1, 
            float f2, float f3, float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createCombo(writer, flag, as, 0);
        setChoiceParams(pdfformfield, s, s1, f1, f2, f3, f4);
        if(s1 == null)
            s1 = as[0];
        drawSingleLineOfText(pdfformfield, s1, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public PdfFormField addComboBox(String s, String as[][], String s1, boolean flag, BaseFont basefont, float f, float f1, 
            float f2, float f3, float f4)
    {
        PdfFormField pdfformfield = PdfFormField.createCombo(writer, flag, as, 0);
        setChoiceParams(pdfformfield, s, s1, f1, f2, f3, f4);
        String s2 = null;
        int i = 0;
        do
        {
            if(i >= as.length)
                break;
            if(as[i][0].equals(s1))
            {
                s2 = as[i][1];
                break;
            }
            i++;
        } while(true);
        if(s2 == null)
            s2 = as[0][1];
        drawSingleLineOfText(pdfformfield, s2, basefont, f, f1, f2, f3, f4);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public void setChoiceParams(PdfFormField pdfformfield, String s, String s1, float f, float f1, float f2, float f3)
    {
        pdfformfield.setWidget(new Rectangle(f, f1, f2, f3), PdfAnnotation.HIGHLIGHT_INVERT);
        if(s1 != null)
        {
            pdfformfield.setValueAsString(s1);
            pdfformfield.setDefaultValueAsString(s1);
        }
        pdfformfield.setFieldName(s);
        pdfformfield.setFlags(4);
        pdfformfield.setPage();
        pdfformfield.setBorderStyle(new PdfBorderDictionary(2.0F, 0));
    }

    public PdfFormField addSignature(String s, float f, float f1, float f2, float f3)
    {
        PdfFormField pdfformfield = PdfFormField.createSignature(writer);
        setSignatureParams(pdfformfield, s, f, f1, f2, f3);
        drawSignatureAppearences(pdfformfield, f, f1, f2, f3);
        addFormField(pdfformfield);
        return pdfformfield;
    }

    public void setSignatureParams(PdfFormField pdfformfield, String s, float f, float f1, float f2, float f3)
    {
        pdfformfield.setWidget(new Rectangle(f, f1, f2, f3), PdfAnnotation.HIGHLIGHT_INVERT);
        pdfformfield.setFieldName(s);
        pdfformfield.setFlags(4);
        pdfformfield.setPage();
        pdfformfield.setMKBorderColor(Color.black);
        pdfformfield.setMKBackgroundColor(Color.white);
    }

    public void drawSignatureAppearences(PdfFormField pdfformfield, float f, float f1, float f2, float f3)
    {
        PdfAppearance pdfappearance = PdfAppearance.createAppearance(writer, f2 - f, f3 - f1);
        pdfappearance.setGrayFill(1.0F);
        pdfappearance.rectangle(0.0F, 0.0F, f2 - f, f3 - f1);
        pdfappearance.fill();
        pdfappearance.setGrayStroke(0.0F);
        pdfappearance.setLineWidth(1.0F);
        pdfappearance.rectangle(0.5F, 0.5F, f2 - f - 0.5F, f3 - f1 - 0.5F);
        pdfappearance.closePathStroke();
        pdfappearance.saveState();
        pdfappearance.rectangle(1.0F, 1.0F, f2 - f - 2.0F, f3 - f1 - 2.0F);
        pdfappearance.clip();
        pdfappearance.newPath();
        pdfappearance.restoreState();
        pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, pdfappearance);
    }

    private PdfWriter writer;
    private HashMap fieldTemplates;
    private PdfArray documentFields;
    private PdfArray calculationOrder;
    private int sigFlags;
}
