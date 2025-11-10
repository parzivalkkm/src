// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.xml.simpleparser.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            IntHashtable, PdfArray, PdfName, PdfNumber, 
//            PdfDictionary, PdfReader, PRIndirectReference, PdfIndirectReference, 
//            PdfObject, PdfWriter, PdfNull, PdfIndirectObject, 
//            PdfNameTree

public final class SimpleNamedDestination
    implements SimpleXMLDocHandler
{

    private SimpleNamedDestination()
    {
    }

    public static HashMap getNamedDestination(PdfReader pdfreader, boolean flag)
    {
        IntHashtable inthashtable = new IntHashtable();
        int i = pdfreader.getNumberOfPages();
        for(int j = 1; j <= i; j++)
            inthashtable.put(pdfreader.getPageOrigRef(j).getNumber(), j);

        HashMap hashmap = flag ? pdfreader.getNamedDestinationFromNames() : pdfreader.getNamedDestinationFromStrings();
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            PdfArray pdfarray = (PdfArray)entry.getValue();
            StringBuffer stringbuffer = new StringBuffer();
            try
            {
                stringbuffer.append(inthashtable.get(pdfarray.getAsIndirectObject(0).getNumber()));
                stringbuffer.append(' ').append(pdfarray.getPdfObject(1).toString().substring(1));
                for(int k = 2; k < pdfarray.size(); k++)
                    stringbuffer.append(' ').append(pdfarray.getPdfObject(k).toString());

                entry.setValue(stringbuffer.toString());
            }
            catch(Exception exception)
            {
                iterator.remove();
            }
        }

        return hashmap;
    }

    public static void exportToXML(HashMap hashmap, OutputStream outputstream, String s, boolean flag)
        throws IOException
    {
        String s1 = IanaEncodings.getJavaEncoding(s);
        BufferedWriter bufferedwriter = new BufferedWriter(new OutputStreamWriter(outputstream, s1));
        exportToXML(hashmap, ((Writer) (bufferedwriter)), s, flag);
    }

    public static void exportToXML(HashMap hashmap, Writer writer, String s, boolean flag)
        throws IOException
    {
        writer.write("<?xml version=\"1.0\" encoding=\"");
        writer.write(SimpleXMLParser.escapeXML(s, flag));
        writer.write("\"?>\n<Destination>\n");
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext(); writer.write("</Name>\n"))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s1 = (String)entry.getKey();
            String s2 = (String)entry.getValue();
            writer.write("  <Name Page=\"");
            writer.write(SimpleXMLParser.escapeXML(s2, flag));
            writer.write("\">");
            writer.write(SimpleXMLParser.escapeXML(escapeBinaryString(s1), flag));
        }

        writer.write("</Destination>\n");
        writer.flush();
    }

    public static HashMap importFromXML(InputStream inputstream)
        throws IOException
    {
        SimpleNamedDestination simplenameddestination = new SimpleNamedDestination();
        SimpleXMLParser.parse(simplenameddestination, inputstream);
        return simplenameddestination.xmlNames;
    }

    public static HashMap importFromXML(Reader reader)
        throws IOException
    {
        SimpleNamedDestination simplenameddestination = new SimpleNamedDestination();
        SimpleXMLParser.parse(simplenameddestination, reader);
        return simplenameddestination.xmlNames;
    }

    static PdfArray createDestinationArray(String s, PdfWriter pdfwriter)
    {
        PdfArray pdfarray = new PdfArray();
        StringTokenizer stringtokenizer = new StringTokenizer(s);
        int i = Integer.parseInt(stringtokenizer.nextToken());
        pdfarray.add(pdfwriter.getPageReference(i));
        if(!stringtokenizer.hasMoreTokens())
        {
            pdfarray.add(PdfName.XYZ);
            pdfarray.add(new float[] {
                0.0F, 10000F, 0.0F
            });
        } else
        {
            String s1 = stringtokenizer.nextToken();
            if(s1.startsWith("/"))
                s1 = s1.substring(1);
            pdfarray.add(new PdfName(s1));
            for(int j = 0; j < 4 && stringtokenizer.hasMoreTokens(); j++)
            {
                String s2 = stringtokenizer.nextToken();
                if(s2.equals("null"))
                    pdfarray.add(PdfNull.PDFNULL);
                else
                    pdfarray.add(new PdfNumber(s2));
            }

        }
        return pdfarray;
    }

    public static PdfDictionary outputNamedDestinationAsNames(HashMap hashmap, PdfWriter pdfwriter)
    {
        PdfDictionary pdfdictionary = new PdfDictionary();
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            try
            {
                String s = (String)entry.getKey();
                String s1 = (String)entry.getValue();
                PdfArray pdfarray = createDestinationArray(s1, pdfwriter);
                PdfName pdfname = new PdfName(s);
                pdfdictionary.put(pdfname, pdfarray);
            }
            catch(Exception exception) { }
        }

        return pdfdictionary;
    }

    public static PdfDictionary outputNamedDestinationAsStrings(HashMap hashmap, PdfWriter pdfwriter)
        throws IOException
    {
        HashMap hashmap1 = new HashMap(hashmap);
        for(Iterator iterator = hashmap1.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            try
            {
                String s = (String)entry.getValue();
                PdfArray pdfarray = createDestinationArray(s, pdfwriter);
                entry.setValue(pdfwriter.addToBody(pdfarray).getIndirectReference());
            }
            catch(Exception exception)
            {
                iterator.remove();
            }
        }

        return PdfNameTree.writeTree(hashmap1, pdfwriter);
    }

    public static String escapeBinaryString(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        char ac[] = s.toCharArray();
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            if(c < ' ')
            {
                stringbuffer.append('\\');
                String s1 = "00" + Integer.toOctalString(c);
                stringbuffer.append(s1.substring(s1.length() - 3));
                continue;
            }
            if(c == '\\')
                stringbuffer.append("\\\\");
            else
                stringbuffer.append(c);
        }

        return stringbuffer.toString();
    }

    public static String unEscapeBinaryString(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        char ac[] = s.toCharArray();
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char c = ac[j];
            if(c == '\\')
            {
                if(++j >= i)
                {
                    stringbuffer.append('\\');
                    break;
                }
                c = ac[j];
                if(c >= '0' && c <= '7')
                {
                    int k = c - 48;
                    j++;
                    int l = 0;
                    do
                    {
                        if(l >= 2 || j >= i)
                            break;
                        c = ac[j];
                        if(c < '0' || c > '7')
                            break;
                        j++;
                        k = (k * 8 + c) - 48;
                        l++;
                    } while(true);
                    j--;
                    stringbuffer.append((char)k);
                } else
                {
                    stringbuffer.append(c);
                }
            } else
            {
                stringbuffer.append(c);
            }
        }

        return stringbuffer.toString();
    }

    public void endDocument()
    {
    }

    public void endElement(String s)
    {
        if(s.equals("Destination"))
            if(xmlLast == null && xmlNames != null)
                return;
            else
                throw new RuntimeException("Destination end tag out of place.");
        if(!s.equals("Name"))
            throw new RuntimeException("Invalid end tag - " + s);
        if(xmlLast == null || xmlNames == null)
            throw new RuntimeException("Name end tag out of place.");
        if(!xmlLast.containsKey("Page"))
        {
            throw new RuntimeException("Page attribute missing.");
        } else
        {
            xmlNames.put(unEscapeBinaryString((String)xmlLast.get("Name")), xmlLast.get("Page"));
            xmlLast = null;
            return;
        }
    }

    public void startDocument()
    {
    }

    public void startElement(String s, HashMap hashmap)
    {
        if(xmlNames == null)
            if(s.equals("Destination"))
            {
                xmlNames = new HashMap();
                return;
            } else
            {
                throw new RuntimeException("Root element is not Destination.");
            }
        if(!s.equals("Name"))
            throw new RuntimeException("Tag " + s + " not allowed.");
        if(xmlLast != null)
        {
            throw new RuntimeException("Nested tags are not allowed.");
        } else
        {
            xmlLast = new HashMap(hashmap);
            xmlLast.put("Name", "");
            return;
        }
    }

    public void text(String s)
    {
        if(xmlLast == null)
        {
            return;
        } else
        {
            String s1 = (String)xmlLast.get("Name");
            s1 = s1 + s;
            xmlLast.put("Name", s1);
            return;
        }
    }

    private HashMap xmlNames;
    private HashMap xmlLast;
}
