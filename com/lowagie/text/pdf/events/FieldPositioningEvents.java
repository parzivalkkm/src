// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.events;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.IOException;
import java.util.HashMap;

public class FieldPositioningEvents extends PdfPageEventHelper
    implements PdfPCellEvent
{

    public FieldPositioningEvents()
    {
        genericChunkFields = new HashMap();
        cellField = null;
        fieldWriter = null;
        parent = null;
    }

    public void addField(String s, PdfFormField pdfformfield)
    {
        genericChunkFields.put(s, pdfformfield);
    }

    public FieldPositioningEvents(PdfWriter pdfwriter, PdfFormField pdfformfield)
    {
        genericChunkFields = new HashMap();
        cellField = null;
        fieldWriter = null;
        parent = null;
        cellField = pdfformfield;
        fieldWriter = pdfwriter;
    }

    public FieldPositioningEvents(PdfFormField pdfformfield, PdfFormField pdfformfield1)
    {
        genericChunkFields = new HashMap();
        cellField = null;
        fieldWriter = null;
        parent = null;
        cellField = pdfformfield1;
        parent = pdfformfield;
    }

    public FieldPositioningEvents(PdfWriter pdfwriter, String s)
        throws IOException, DocumentException
    {
        genericChunkFields = new HashMap();
        cellField = null;
        fieldWriter = null;
        parent = null;
        fieldWriter = pdfwriter;
        TextField textfield = new TextField(pdfwriter, new Rectangle(0.0F, 0.0F), s);
        textfield.setFontSize(14F);
        cellField = textfield.getTextField();
    }

    public FieldPositioningEvents(PdfWriter pdfwriter, PdfFormField pdfformfield, String s)
        throws IOException, DocumentException
    {
        genericChunkFields = new HashMap();
        cellField = null;
        fieldWriter = null;
        parent = null;
        parent = pdfformfield;
        TextField textfield = new TextField(pdfwriter, new Rectangle(0.0F, 0.0F), s);
        textfield.setFontSize(14F);
        cellField = textfield.getTextField();
    }

    public void setPadding(float f)
    {
        padding = f;
    }

    public void setParent(PdfFormField pdfformfield)
    {
        parent = pdfformfield;
    }

    public void onGenericTag(PdfWriter pdfwriter, Document document, Rectangle rectangle, String s)
    {
        rectangle.setBottom(rectangle.getBottom() - 3F);
        PdfFormField pdfformfield = (PdfFormField)genericChunkFields.get(s);
        if(pdfformfield == null)
        {
            TextField textfield = new TextField(pdfwriter, new Rectangle(rectangle.getLeft(padding), rectangle.getBottom(padding), rectangle.getRight(padding), rectangle.getTop(padding)), s);
            textfield.setFontSize(14F);
            try
            {
                pdfformfield = textfield.getTextField();
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        } else
        {
            pdfformfield.put(PdfName.RECT, new PdfRectangle(rectangle.getLeft(padding), rectangle.getBottom(padding), rectangle.getRight(padding), rectangle.getTop(padding)));
        }
        if(parent == null)
            pdfwriter.addAnnotation(pdfformfield);
        else
            parent.addKid(pdfformfield);
    }

    public void cellLayout(PdfPCell pdfpcell, Rectangle rectangle, PdfContentByte apdfcontentbyte[])
    {
        if(cellField == null || fieldWriter == null && parent == null)
            throw new ExceptionConverter(new IllegalArgumentException("You have used the wrong constructor for this FieldPositioningEvents class."));
        cellField.put(PdfName.RECT, new PdfRectangle(rectangle.getLeft(padding), rectangle.getBottom(padding), rectangle.getRight(padding), rectangle.getTop(padding)));
        if(parent == null)
            fieldWriter.addAnnotation(cellField);
        else
            parent.addKid(cellField);
    }

    protected HashMap genericChunkFields;
    protected PdfFormField cellField;
    protected PdfWriter fieldWriter;
    protected PdfFormField parent;
    public float padding;
}
