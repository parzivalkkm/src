// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, PdfString, PdfName, PdfDictionary, 
//            FdfReader, PdfReader, AcroFields, PdfAction, 
//            PdfWriter, PdfDocument, PdfArray, OutputStreamCounter, 
//            PdfIndirectObject

public class FdfWriter
{
    static class Wrt extends PdfWriter
    {

        void writeTo()
            throws IOException
        {
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.FIELDS, calculate(fdf.fields));
            if(fdf.file != null)
                pdfdictionary.put(PdfName.F, new PdfString(fdf.file, "UnicodeBig"));
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            pdfdictionary1.put(PdfName.FDF, pdfdictionary);
            PdfIndirectReference pdfindirectreference = addToBody(pdfdictionary1).getIndirectReference();
            os.write(getISOBytes("trailer\n"));
            PdfDictionary pdfdictionary2 = new PdfDictionary();
            pdfdictionary2.put(PdfName.ROOT, pdfindirectreference);
            pdfdictionary2.toPdf(null, os);
            os.write(getISOBytes("\n%%EOF\n"));
            os.close();
        }

        PdfArray calculate(HashMap hashmap)
            throws IOException
        {
            PdfArray pdfarray = new PdfArray();
            PdfDictionary pdfdictionary;
            for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext(); pdfarray.add(pdfdictionary))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                String s = (String)entry.getKey();
                Object obj = entry.getValue();
                pdfdictionary = new PdfDictionary();
                pdfdictionary.put(PdfName.T, new PdfString(s, "UnicodeBig"));
                if(obj instanceof HashMap)
                {
                    pdfdictionary.put(PdfName.KIDS, calculate((HashMap)obj));
                    continue;
                }
                if(obj instanceof PdfAction)
                    pdfdictionary.put(PdfName.A, (PdfAction)obj);
                else
                    pdfdictionary.put(PdfName.V, (PdfObject)obj);
            }

            return pdfarray;
        }

        private FdfWriter fdf;

        Wrt(OutputStream outputstream, FdfWriter fdfwriter)
            throws IOException
        {
            super(new PdfDocument(), outputstream);
            fdf = fdfwriter;
            os.write(FdfWriter.HEADER_FDF);
            body = new PdfWriter.PdfBody(this);
        }
    }


    public FdfWriter()
    {
        fields = new HashMap();
    }

    public void writeTo(OutputStream outputstream)
        throws IOException
    {
        Wrt wrt = new Wrt(outputstream, this);
        wrt.writeTo();
    }

    boolean setField(String s, PdfObject pdfobject)
    {
        HashMap hashmap = fields;
        StringTokenizer stringtokenizer = new StringTokenizer(s, ".");
        if(!stringtokenizer.hasMoreTokens())
            return false;
        String s1;
        Object obj;
        do
        {
            s1 = stringtokenizer.nextToken();
            obj = hashmap.get(s1);
            if(!stringtokenizer.hasMoreTokens())
                break;
            if(obj == null)
            {
                obj = new HashMap();
                hashmap.put(s1, obj);
                hashmap = (HashMap)obj;
            } else
            if(obj instanceof HashMap)
                hashmap = (HashMap)obj;
            else
                return false;
        } while(true);
        if(!(obj instanceof HashMap))
        {
            hashmap.put(s1, pdfobject);
            return true;
        } else
        {
            return false;
        }
    }

    void iterateFields(HashMap hashmap, HashMap hashmap1, String s)
    {
        for(Iterator iterator = hashmap1.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s1 = (String)entry.getKey();
            Object obj = entry.getValue();
            if(obj instanceof HashMap)
                iterateFields(hashmap, (HashMap)obj, s + "." + s1);
            else
                hashmap.put((s + "." + s1).substring(1), obj);
        }

    }

    public boolean removeField(String s)
    {
        HashMap hashmap = fields;
        StringTokenizer stringtokenizer = new StringTokenizer(s, ".");
        if(!stringtokenizer.hasMoreTokens())
            return false;
        ArrayList arraylist = new ArrayList();
        Object obj;
        do
        {
            String s1 = stringtokenizer.nextToken();
            obj = hashmap.get(s1);
            if(obj == null)
                return false;
            arraylist.add(hashmap);
            arraylist.add(s1);
            if(!stringtokenizer.hasMoreTokens())
                break;
            if(obj instanceof HashMap)
                hashmap = (HashMap)obj;
            else
                return false;
        } while(true);
        if(obj instanceof HashMap)
            return false;
        int i = arraylist.size() - 2;
        do
        {
            if(i < 0)
                break;
            HashMap hashmap1 = (HashMap)arraylist.get(i);
            String s2 = (String)arraylist.get(i + 1);
            hashmap1.remove(s2);
            if(!hashmap1.isEmpty())
                break;
            i -= 2;
        } while(true);
        return true;
    }

    public HashMap getFields()
    {
        HashMap hashmap = new HashMap();
        iterateFields(hashmap, fields, "");
        return hashmap;
    }

    public String getField(String s)
    {
        HashMap hashmap = fields;
        StringTokenizer stringtokenizer = new StringTokenizer(s, ".");
        if(!stringtokenizer.hasMoreTokens())
            return null;
        Object obj;
        do
        {
            String s1 = stringtokenizer.nextToken();
            obj = hashmap.get(s1);
            if(obj == null)
                return null;
            if(!stringtokenizer.hasMoreTokens())
                break;
            if(obj instanceof HashMap)
                hashmap = (HashMap)obj;
            else
                return null;
        } while(true);
        if(obj instanceof HashMap)
            return null;
        if(((PdfObject)obj).isString())
            return ((PdfString)obj).toUnicodeString();
        else
            return PdfName.decodeName(obj.toString());
    }

    public boolean setFieldAsName(String s, String s1)
    {
        return setField(s, new PdfName(s1));
    }

    public boolean setFieldAsString(String s, String s1)
    {
        return setField(s, new PdfString(s1, "UnicodeBig"));
    }

    public boolean setFieldAsAction(String s, PdfAction pdfaction)
    {
        return setField(s, pdfaction);
    }

    public void setFields(FdfReader fdfreader)
    {
        HashMap hashmap = fdfreader.getFields();
        Iterator iterator = hashmap.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s = (String)entry.getKey();
            PdfDictionary pdfdictionary = (PdfDictionary)entry.getValue();
            PdfObject pdfobject = pdfdictionary.get(PdfName.V);
            if(pdfobject != null)
                setField(s, pdfobject);
            pdfobject = pdfdictionary.get(PdfName.A);
            if(pdfobject != null)
                setField(s, pdfobject);
        } while(true);
    }

    public void setFields(PdfReader pdfreader)
    {
        setFields(pdfreader.getAcroFields());
    }

    public void setFields(AcroFields acrofields)
    {
        Iterator iterator = acrofields.getFields().entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s = (String)entry.getKey();
            AcroFields.Item item = (AcroFields.Item)entry.getValue();
            PdfDictionary pdfdictionary = item.getMerged(0);
            PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.V));
            if(pdfobject != null)
            {
                PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.FT));
                if(pdfobject1 != null && !PdfName.SIG.equals(pdfobject1))
                    setField(s, pdfobject);
            }
        } while(true);
    }

    public String getFile()
    {
        return file;
    }

    public void setFile(String s)
    {
        file = s;
    }

    private static final byte HEADER_FDF[] = DocWriter.getISOBytes("%FDF-1.2\n%\342\343\317\323\n");
    HashMap fields;
    private String file;



}
