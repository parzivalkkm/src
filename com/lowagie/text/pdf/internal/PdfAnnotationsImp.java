// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.internal;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

public class PdfAnnotationsImp
{

    public PdfAnnotationsImp(PdfWriter pdfwriter)
    {
        delayedAnnotations = new ArrayList();
        acroForm = new PdfAcroForm(pdfwriter);
    }

    public boolean hasValidAcroForm()
    {
        return acroForm.isValid();
    }

    public PdfAcroForm getAcroForm()
    {
        return acroForm;
    }

    public void setSigFlags(int i)
    {
        acroForm.setSigFlags(i);
    }

    public void addCalculationOrder(PdfFormField pdfformfield)
    {
        acroForm.addCalculationOrder(pdfformfield);
    }

    public void addAnnotation(PdfAnnotation pdfannotation)
    {
        if(pdfannotation.isForm())
        {
            PdfFormField pdfformfield = (PdfFormField)pdfannotation;
            if(pdfformfield.getParent() == null)
                addFormFieldRaw(pdfformfield);
        } else
        {
            annotations.add(pdfannotation);
        }
    }

    public void addPlainAnnotation(PdfAnnotation pdfannotation)
    {
        annotations.add(pdfannotation);
    }

    void addFormFieldRaw(PdfFormField pdfformfield)
    {
        annotations.add(pdfformfield);
        ArrayList arraylist = pdfformfield.getKids();
        if(arraylist != null)
        {
            for(int i = 0; i < arraylist.size(); i++)
                addFormFieldRaw((PdfFormField)arraylist.get(i));

        }
    }

    public boolean hasUnusedAnnotations()
    {
        return !annotations.isEmpty();
    }

    public void resetAnnotations()
    {
        annotations = delayedAnnotations;
        delayedAnnotations = new ArrayList();
    }

    public PdfArray rotateAnnotations(PdfWriter pdfwriter, Rectangle rectangle)
    {
        PdfArray pdfarray = new PdfArray();
        int i = rectangle.getRotation() % 360;
        int j = pdfwriter.getCurrentPageNumber();
        for(int k = 0; k < annotations.size(); k++)
        {
            PdfAnnotation pdfannotation = (PdfAnnotation)annotations.get(k);
            int l = pdfannotation.getPlaceInPage();
            if(l > j)
            {
                delayedAnnotations.add(pdfannotation);
                continue;
            }
            if(pdfannotation.isForm())
            {
                if(!pdfannotation.isUsed())
                {
                    HashMap hashmap = pdfannotation.getTemplates();
                    if(hashmap != null)
                        acroForm.addFieldTemplates(hashmap);
                }
                PdfFormField pdfformfield = (PdfFormField)pdfannotation;
                if(pdfformfield.getParent() == null)
                    acroForm.addDocumentField(pdfformfield.getIndRef());
            }
            if(pdfannotation.isAnnotation())
            {
                pdfarray.add(pdfannotation.getIndRef());
                if(!pdfannotation.isUsed())
                {
                    PdfRectangle pdfrectangle = (PdfRectangle)pdfannotation.get(PdfName.RECT);
                    if(pdfrectangle != null)
                        switch(i)
                        {
                        case 90: // 'Z'
                            pdfannotation.put(PdfName.RECT, new PdfRectangle(rectangle.getTop() - pdfrectangle.bottom(), pdfrectangle.left(), rectangle.getTop() - pdfrectangle.top(), pdfrectangle.right()));
                            break;

                        case 180: 
                            pdfannotation.put(PdfName.RECT, new PdfRectangle(rectangle.getRight() - pdfrectangle.left(), rectangle.getTop() - pdfrectangle.bottom(), rectangle.getRight() - pdfrectangle.right(), rectangle.getTop() - pdfrectangle.top()));
                            break;

                        case 270: 
                            pdfannotation.put(PdfName.RECT, new PdfRectangle(pdfrectangle.bottom(), rectangle.getRight() - pdfrectangle.left(), pdfrectangle.top(), rectangle.getRight() - pdfrectangle.right()));
                            break;
                        }
                }
            }
            if(pdfannotation.isUsed())
                continue;
            pdfannotation.setUsed();
            try
            {
                pdfwriter.addToBody(pdfannotation, pdfannotation.getIndRef());
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
        }

        return pdfarray;
    }

    public static PdfAnnotation convertAnnotation(PdfWriter pdfwriter, Annotation annotation, Rectangle rectangle)
        throws IOException
    {
        switch(annotation.annotationType())
        {
        case 1: // '\001'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction((URL)annotation.attributes().get("url")));

        case 2: // '\002'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction((String)annotation.attributes().get("file")));

        case 3: // '\003'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction((String)annotation.attributes().get("file"), (String)annotation.attributes().get("destination")));

        case 7: // '\007'
            boolean aflag[] = (boolean[])annotation.attributes().get("parameters");
            String s = (String)annotation.attributes().get("file");
            String s1 = (String)annotation.attributes().get("mime");
            PdfFileSpecification pdffilespecification;
            if(aflag[0])
                pdffilespecification = PdfFileSpecification.fileEmbedded(pdfwriter, s, s, null);
            else
                pdffilespecification = PdfFileSpecification.fileExtern(pdfwriter, s);
            PdfAnnotation pdfannotation = PdfAnnotation.createScreen(pdfwriter, new Rectangle(annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury()), s, pdffilespecification, s1, aflag[1]);
            return pdfannotation;

        case 4: // '\004'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction((String)annotation.attributes().get("file"), ((Integer)annotation.attributes().get("page")).intValue()));

        case 5: // '\005'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction(((Integer)annotation.attributes().get("named")).intValue()));

        case 6: // '\006'
            return new PdfAnnotation(pdfwriter, annotation.llx(), annotation.lly(), annotation.urx(), annotation.ury(), new PdfAction((String)annotation.attributes().get("application"), (String)annotation.attributes().get("parameters"), (String)annotation.attributes().get("operation"), (String)annotation.attributes().get("defaultdir")));
        }
        return new PdfAnnotation(pdfwriter, rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), new PdfString(annotation.title(), "UnicodeBig"), new PdfString(annotation.content(), "UnicodeBig"));
    }

    protected PdfAcroForm acroForm;
    protected ArrayList annotations;
    protected ArrayList delayedAnnotations;
}
