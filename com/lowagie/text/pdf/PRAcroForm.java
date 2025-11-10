// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfDictionary, PdfArray, PRIndirectReference, PdfString, 
//            PdfName, PdfReader

public class PRAcroForm extends PdfDictionary
{
    public static class FieldInformation
    {

        public String getName()
        {
            return name;
        }

        public PdfDictionary getInfo()
        {
            return info;
        }

        public PRIndirectReference getRef()
        {
            return ref;
        }

        String name;
        PdfDictionary info;
        PRIndirectReference ref;

        FieldInformation(String s, PdfDictionary pdfdictionary, PRIndirectReference prindirectreference)
        {
            name = s;
            info = pdfdictionary;
            ref = prindirectreference;
        }
    }


    public PRAcroForm(PdfReader pdfreader)
    {
        reader = pdfreader;
        fields = new ArrayList();
        fieldByName = new HashMap();
        stack = new ArrayList();
    }

    public int size()
    {
        return fields.size();
    }

    public ArrayList getFields()
    {
        return fields;
    }

    public FieldInformation getField(String s)
    {
        return (FieldInformation)fieldByName.get(s);
    }

    public PRIndirectReference getRefByName(String s)
    {
        FieldInformation fieldinformation = (FieldInformation)fieldByName.get(s);
        if(fieldinformation == null)
            return null;
        else
            return fieldinformation.getRef();
    }

    public void readAcroForm(PdfDictionary pdfdictionary)
    {
        if(pdfdictionary == null)
        {
            return;
        } else
        {
            hashMap = pdfdictionary.hashMap;
            pushAttrib(pdfdictionary);
            PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.FIELDS));
            iterateFields(pdfarray, null, null);
            return;
        }
    }

    protected void iterateFields(PdfArray pdfarray, PRIndirectReference prindirectreference, String s)
    {
        java.util.ListIterator listiterator = pdfarray.listIterator();
        do
        {
            if(!listiterator.hasNext())
                break;
            PRIndirectReference prindirectreference1 = (PRIndirectReference)listiterator.next();
            PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(prindirectreference1);
            PRIndirectReference prindirectreference2 = prindirectreference;
            String s1 = s;
            PdfString pdfstring = (PdfString)pdfdictionary.get(PdfName.T);
            boolean flag = pdfstring != null;
            if(flag)
            {
                prindirectreference2 = prindirectreference1;
                if(s == null)
                    s1 = pdfstring.toString();
                else
                    s1 = s + '.' + pdfstring.toString();
            }
            PdfArray pdfarray1 = (PdfArray)pdfdictionary.get(PdfName.KIDS);
            if(pdfarray1 != null)
            {
                pushAttrib(pdfdictionary);
                iterateFields(pdfarray1, prindirectreference2, s1);
                stack.remove(stack.size() - 1);
            } else
            if(prindirectreference2 != null)
            {
                PdfDictionary pdfdictionary1 = (PdfDictionary)stack.get(stack.size() - 1);
                if(flag)
                    pdfdictionary1 = mergeAttrib(pdfdictionary1, pdfdictionary);
                pdfdictionary1.put(PdfName.T, new PdfString(s1));
                FieldInformation fieldinformation = new FieldInformation(s1, pdfdictionary1, prindirectreference2);
                fields.add(fieldinformation);
                fieldByName.put(s1, fieldinformation);
            }
        } while(true);
    }

    protected PdfDictionary mergeAttrib(PdfDictionary pdfdictionary, PdfDictionary pdfdictionary1)
    {
        PdfDictionary pdfdictionary2 = new PdfDictionary();
        if(pdfdictionary != null)
            pdfdictionary2.putAll(pdfdictionary);
        Iterator iterator = pdfdictionary1.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            if(pdfname.equals(PdfName.DR) || pdfname.equals(PdfName.DA) || pdfname.equals(PdfName.Q) || pdfname.equals(PdfName.FF) || pdfname.equals(PdfName.DV) || pdfname.equals(PdfName.V) || pdfname.equals(PdfName.FT) || pdfname.equals(PdfName.F))
                pdfdictionary2.put(pdfname, pdfdictionary1.get(pdfname));
        } while(true);
        return pdfdictionary2;
    }

    protected void pushAttrib(PdfDictionary pdfdictionary)
    {
        PdfDictionary pdfdictionary1 = null;
        if(!stack.isEmpty())
            pdfdictionary1 = (PdfDictionary)stack.get(stack.size() - 1);
        pdfdictionary1 = mergeAttrib(pdfdictionary1, pdfdictionary);
        stack.add(pdfdictionary1);
    }

    ArrayList fields;
    ArrayList stack;
    HashMap fieldByName;
    PdfReader reader;
}
