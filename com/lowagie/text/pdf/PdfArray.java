// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, PdfNumber, PdfDictionary, PdfStream, 
//            PdfString, PdfName, PdfBoolean, PdfIndirectReference, 
//            PdfNull, PdfReader, PdfWriter

public class PdfArray extends PdfObject
{

    public PdfArray()
    {
        super(5);
        arrayList = new ArrayList();
    }

    public PdfArray(PdfObject pdfobject)
    {
        super(5);
        arrayList = new ArrayList();
        arrayList.add(pdfobject);
    }

    public PdfArray(float af[])
    {
        super(5);
        arrayList = new ArrayList();
        add(af);
    }

    public PdfArray(int ai[])
    {
        super(5);
        arrayList = new ArrayList();
        add(ai);
    }

    public PdfArray(ArrayList arraylist)
    {
        this();
        for(Iterator iterator = arraylist.iterator(); iterator.hasNext(); add((PdfObject)iterator.next()));
    }

    public PdfArray(PdfArray pdfarray)
    {
        super(5);
        arrayList = new ArrayList(pdfarray.arrayList);
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(91);
        Iterator iterator = arrayList.iterator();
        boolean flag = false;
        if(iterator.hasNext())
        {
            Object obj = (PdfObject)iterator.next();
            if(obj == null)
                obj = PdfNull.PDFNULL;
            ((PdfObject) (obj)).toPdf(pdfwriter, outputstream);
        }
        Object obj1;
        for(; iterator.hasNext(); ((PdfObject) (obj1)).toPdf(pdfwriter, outputstream))
        {
            obj1 = (PdfObject)iterator.next();
            if(obj1 == null)
                obj1 = PdfNull.PDFNULL;
            int i = ((PdfObject) (obj1)).type();
            if(i != 5 && i != 6 && i != 4 && i != 3)
                outputstream.write(32);
        }

        outputstream.write(93);
    }

    public String toString()
    {
        return arrayList.toString();
    }

    public PdfObject set(int i, PdfObject pdfobject)
    {
        return (PdfObject)arrayList.set(i, pdfobject);
    }

    public PdfObject remove(int i)
    {
        return (PdfObject)arrayList.remove(i);
    }

    /**
     * @deprecated Method getArrayList is deprecated
     */

    public ArrayList getArrayList()
    {
        return arrayList;
    }

    public int size()
    {
        return arrayList.size();
    }

    public boolean isEmpty()
    {
        return arrayList.isEmpty();
    }

    public boolean add(PdfObject pdfobject)
    {
        return arrayList.add(pdfobject);
    }

    public boolean add(float af[])
    {
        for(int i = 0; i < af.length; i++)
            arrayList.add(new PdfNumber(af[i]));

        return true;
    }

    public boolean add(int ai[])
    {
        for(int i = 0; i < ai.length; i++)
            arrayList.add(new PdfNumber(ai[i]));

        return true;
    }

    public void add(int i, PdfObject pdfobject)
    {
        arrayList.add(i, pdfobject);
    }

    public void addFirst(PdfObject pdfobject)
    {
        arrayList.add(0, pdfobject);
    }

    public boolean contains(PdfObject pdfobject)
    {
        return arrayList.contains(pdfobject);
    }

    public ListIterator listIterator()
    {
        return arrayList.listIterator();
    }

    public PdfObject getPdfObject(int i)
    {
        return (PdfObject)arrayList.get(i);
    }

    public PdfObject getDirectObject(int i)
    {
        return PdfReader.getPdfObject(getPdfObject(i));
    }

    public PdfDictionary getAsDict(int i)
    {
        PdfDictionary pdfdictionary = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isDictionary())
            pdfdictionary = (PdfDictionary)pdfobject;
        return pdfdictionary;
    }

    public PdfArray getAsArray(int i)
    {
        PdfArray pdfarray = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isArray())
            pdfarray = (PdfArray)pdfobject;
        return pdfarray;
    }

    public PdfStream getAsStream(int i)
    {
        PdfStream pdfstream = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isStream())
            pdfstream = (PdfStream)pdfobject;
        return pdfstream;
    }

    public PdfString getAsString(int i)
    {
        PdfString pdfstring = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isString())
            pdfstring = (PdfString)pdfobject;
        return pdfstring;
    }

    public PdfNumber getAsNumber(int i)
    {
        PdfNumber pdfnumber = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isNumber())
            pdfnumber = (PdfNumber)pdfobject;
        return pdfnumber;
    }

    public PdfName getAsName(int i)
    {
        PdfName pdfname = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isName())
            pdfname = (PdfName)pdfobject;
        return pdfname;
    }

    public PdfBoolean getAsBoolean(int i)
    {
        PdfBoolean pdfboolean = null;
        PdfObject pdfobject = getDirectObject(i);
        if(pdfobject != null && pdfobject.isBoolean())
            pdfboolean = (PdfBoolean)pdfobject;
        return pdfboolean;
    }

    public PdfIndirectReference getAsIndirectObject(int i)
    {
        PdfIndirectReference pdfindirectreference = null;
        PdfObject pdfobject = getPdfObject(i);
        if(pdfobject != null && pdfobject.isIndirect())
            pdfindirectreference = (PdfIndirectReference)pdfobject;
        return pdfindirectreference;
    }

    protected ArrayList arrayList;
}
