// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.xmp;

import com.lowagie.text.pdf.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.xml.xmp:
//            DublinCoreSchema, PdfSchema, XmpBasicSchema, PdfA1Schema, 
//            XmpSchema

public class XmpWriter
{

    public XmpWriter(OutputStream outputstream, String s, int i)
        throws IOException
    {
        end = 'w';
        extraSpace = i;
        writer = new OutputStreamWriter(outputstream, s);
        writer.write("<?xpacket begin=\"\uFEFF\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n");
        writer.write("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\">\n");
        writer.write("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">\n");
        about = "";
    }

    public XmpWriter(OutputStream outputstream)
        throws IOException
    {
        this(outputstream, "UTF-8", 20);
    }

    public void setReadOnly()
    {
        end = 'r';
    }

    public void setAbout(String s)
    {
        about = s;
    }

    public void addRdfDescription(String s, String s1)
        throws IOException
    {
        writer.write("<rdf:Description rdf:about=\"");
        writer.write(about);
        writer.write("\" ");
        writer.write(s);
        writer.write(">");
        writer.write(s1);
        writer.write("</rdf:Description>\n");
    }

    public void addRdfDescription(XmpSchema xmpschema)
        throws IOException
    {
        writer.write("<rdf:Description rdf:about=\"");
        writer.write(about);
        writer.write("\" ");
        writer.write(xmpschema.getXmlns());
        writer.write(">");
        writer.write(xmpschema.toString());
        writer.write("</rdf:Description>\n");
    }

    public void close()
        throws IOException
    {
        writer.write("</rdf:RDF>");
        writer.write("</x:xmpmeta>\n");
        for(int i = 0; i < extraSpace; i++)
            writer.write("                                                                                                   \n");

        writer.write("<?xpacket end=\"" + end + "\"?>");
        writer.flush();
        writer.close();
    }

    public XmpWriter(OutputStream outputstream, PdfDictionary pdfdictionary, int i)
        throws IOException
    {
        this(outputstream);
        if(pdfdictionary != null)
        {
            DublinCoreSchema dublincoreschema = new DublinCoreSchema();
            PdfSchema pdfschema = new PdfSchema();
            XmpBasicSchema xmpbasicschema = new XmpBasicSchema();
            Iterator iterator = pdfdictionary.getKeys().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PdfName pdfname = (PdfName)iterator.next();
                com.lowagie.text.pdf.PdfObject pdfobject = pdfdictionary.get(pdfname);
                if(pdfobject != null)
                {
                    if(PdfName.TITLE.equals(pdfname))
                        dublincoreschema.addTitle(((PdfString)pdfobject).toUnicodeString());
                    if(PdfName.AUTHOR.equals(pdfname))
                        dublincoreschema.addAuthor(((PdfString)pdfobject).toUnicodeString());
                    if(PdfName.SUBJECT.equals(pdfname))
                    {
                        dublincoreschema.addSubject(((PdfString)pdfobject).toUnicodeString());
                        dublincoreschema.addDescription(((PdfString)pdfobject).toUnicodeString());
                    }
                    if(PdfName.KEYWORDS.equals(pdfname))
                        pdfschema.addKeywords(((PdfString)pdfobject).toUnicodeString());
                    if(PdfName.CREATOR.equals(pdfname))
                        xmpbasicschema.addCreatorTool(((PdfString)pdfobject).toUnicodeString());
                    if(PdfName.PRODUCER.equals(pdfname))
                        pdfschema.addProducer(((PdfString)pdfobject).toUnicodeString());
                    if(PdfName.CREATIONDATE.equals(pdfname))
                        xmpbasicschema.addCreateDate(((PdfDate)pdfobject).getW3CDate());
                    if(PdfName.MODDATE.equals(pdfname))
                        xmpbasicschema.addModDate(((PdfDate)pdfobject).getW3CDate());
                }
            } while(true);
            if(dublincoreschema.size() > 0)
                addRdfDescription(dublincoreschema);
            if(pdfschema.size() > 0)
                addRdfDescription(pdfschema);
            if(xmpbasicschema.size() > 0)
                addRdfDescription(xmpbasicschema);
            if(i == 3 || i == 4)
            {
                PdfA1Schema pdfa1schema = new PdfA1Schema();
                if(i == 3)
                    pdfa1schema.addConformance("A");
                else
                    pdfa1schema.addConformance("B");
                addRdfDescription(pdfa1schema);
            }
        }
    }

    public XmpWriter(OutputStream outputstream, Map map)
        throws IOException
    {
        this(outputstream);
        if(map != null)
        {
            DublinCoreSchema dublincoreschema = new DublinCoreSchema();
            PdfSchema pdfschema = new PdfSchema();
            XmpBasicSchema xmpbasicschema = new XmpBasicSchema();
            Iterator iterator = map.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                String s = (String)entry.getKey();
                String s1 = (String)entry.getValue();
                if(s1 != null)
                {
                    if("Title".equals(s))
                        dublincoreschema.addTitle(s1);
                    if("Author".equals(s))
                        dublincoreschema.addAuthor(s1);
                    if("Subject".equals(s))
                    {
                        dublincoreschema.addSubject(s1);
                        dublincoreschema.addDescription(s1);
                    }
                    if("Keywords".equals(s))
                        pdfschema.addKeywords(s1);
                    if("Creator".equals(s))
                        xmpbasicschema.addCreatorTool(s1);
                    if("Producer".equals(s))
                        pdfschema.addProducer(s1);
                    if("CreationDate".equals(s))
                        xmpbasicschema.addCreateDate(PdfDate.getW3CDate(s1));
                    if("ModDate".equals(s))
                        xmpbasicschema.addModDate(PdfDate.getW3CDate(s1));
                }
            } while(true);
            if(dublincoreschema.size() > 0)
                addRdfDescription(dublincoreschema);
            if(pdfschema.size() > 0)
                addRdfDescription(pdfschema);
            if(xmpbasicschema.size() > 0)
                addRdfDescription(xmpbasicschema);
        }
    }

    public static final String UTF8 = "UTF-8";
    public static final String UTF16 = "UTF-16";
    public static final String UTF16BE = "UTF-16BE";
    public static final String UTF16LE = "UTF-16LE";
    public static final String EXTRASPACE = "                                                                                                   \n";
    protected int extraSpace;
    protected OutputStreamWriter writer;
    protected String about;
    protected char end;
}
