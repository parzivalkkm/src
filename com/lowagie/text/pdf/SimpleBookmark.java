// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.xml.simpleparser.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfString, PdfArray, ByteBuffer, PdfNumber, 
//            PdfDictionary, PdfIndirectReference, IntHashtable, PdfName, 
//            PdfReader, PdfEncodings, PdfObject, PRIndirectReference, 
//            PdfWriter, PdfNull, PdfBoolean, SimpleNamedDestination

public final class SimpleBookmark
    implements SimpleXMLDocHandler
{

    private SimpleBookmark()
    {
        attr = new Stack();
    }

    private static List bookmarkDepth(PdfReader pdfreader, PdfDictionary pdfdictionary, IntHashtable inthashtable)
    {
        ArrayList arraylist = new ArrayList();
        for(; pdfdictionary != null; pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.NEXT)))
        {
            HashMap hashmap = new HashMap();
            PdfString pdfstring = (PdfString)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.TITLE));
            hashmap.put("Title", pdfstring.toUnicodeString());
            PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.C));
            if(pdfarray != null && pdfarray.size() == 3)
            {
                ByteBuffer bytebuffer = new ByteBuffer();
                bytebuffer.append(pdfarray.getAsNumber(0).floatValue()).append(' ');
                bytebuffer.append(pdfarray.getAsNumber(1).floatValue()).append(' ');
                bytebuffer.append(pdfarray.getAsNumber(2).floatValue());
                hashmap.put("Color", PdfEncodings.convertToString(bytebuffer.toByteArray(), null));
            }
            PdfNumber pdfnumber = (PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.F));
            if(pdfnumber != null)
            {
                int i = pdfnumber.intValue();
                String s = "";
                if((i & 1) != 0)
                    s = s + "italic ";
                if((i & 2) != 0)
                    s = s + "bold ";
                s = s.trim();
                if(s.length() != 0)
                    hashmap.put("Style", s);
            }
            PdfNumber pdfnumber1 = (PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.COUNT));
            if(pdfnumber1 != null && pdfnumber1.intValue() < 0)
                hashmap.put("Open", "false");
            try
            {
                PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.DEST));
                if(pdfobject != null)
                {
                    mapGotoBookmark(hashmap, pdfobject, inthashtable);
                } else
                {
                    PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.A));
                    if(pdfdictionary2 != null)
                        if(PdfName.GOTO.equals(PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.S))))
                        {
                            PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.D));
                            if(pdfobject1 != null)
                                mapGotoBookmark(hashmap, pdfobject1, inthashtable);
                        } else
                        if(PdfName.URI.equals(PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.S))))
                        {
                            hashmap.put("Action", "URI");
                            hashmap.put("URI", ((PdfString)PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.URI))).toUnicodeString());
                        } else
                        if(PdfName.GOTOR.equals(PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.S))))
                        {
                            PdfObject pdfobject2 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.D));
                            if(pdfobject2 != null)
                                if(pdfobject2.isString())
                                    hashmap.put("Named", pdfobject2.toString());
                                else
                                if(pdfobject2.isName())
                                    hashmap.put("NamedN", PdfName.decodeName(pdfobject2.toString()));
                                else
                                if(pdfobject2.isArray())
                                {
                                    PdfArray pdfarray1 = (PdfArray)pdfobject2;
                                    StringBuffer stringbuffer = new StringBuffer();
                                    stringbuffer.append(pdfarray1.getPdfObject(0).toString());
                                    stringbuffer.append(' ').append(pdfarray1.getPdfObject(1).toString());
                                    for(int j = 2; j < pdfarray1.size(); j++)
                                        stringbuffer.append(' ').append(pdfarray1.getPdfObject(j).toString());

                                    hashmap.put("Page", stringbuffer.toString());
                                }
                            hashmap.put("Action", "GoToR");
                            PdfObject pdfobject3 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.F));
                            if(pdfobject3 != null)
                                if(pdfobject3.isString())
                                    hashmap.put("File", ((PdfString)pdfobject3).toUnicodeString());
                                else
                                if(pdfobject3.isDictionary())
                                {
                                    pdfobject3 = PdfReader.getPdfObject(((PdfDictionary)pdfobject3).get(PdfName.F));
                                    if(pdfobject3.isString())
                                        hashmap.put("File", ((PdfString)pdfobject3).toUnicodeString());
                                }
                            PdfObject pdfobject5 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.NEWWINDOW));
                            if(pdfobject5 != null)
                                hashmap.put("NewWindow", pdfobject5.toString());
                        } else
                        if(PdfName.LAUNCH.equals(PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.S))))
                        {
                            hashmap.put("Action", "Launch");
                            PdfObject pdfobject4 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.F));
                            if(pdfobject4 == null)
                                pdfobject4 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.WIN));
                            if(pdfobject4 != null)
                                if(pdfobject4.isString())
                                    hashmap.put("File", ((PdfString)pdfobject4).toUnicodeString());
                                else
                                if(pdfobject4.isDictionary())
                                {
                                    pdfobject4 = PdfReader.getPdfObjectRelease(((PdfDictionary)pdfobject4).get(PdfName.F));
                                    if(pdfobject4.isString())
                                        hashmap.put("File", ((PdfString)pdfobject4).toUnicodeString());
                                }
                        }
                }
            }
            catch(Exception exception) { }
            PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.FIRST));
            if(pdfdictionary1 != null)
                hashmap.put("Kids", bookmarkDepth(pdfreader, pdfdictionary1, inthashtable));
            arraylist.add(hashmap);
        }

        return arraylist;
    }

    private static void mapGotoBookmark(HashMap hashmap, PdfObject pdfobject, IntHashtable inthashtable)
    {
        if(pdfobject.isString())
            hashmap.put("Named", pdfobject.toString());
        else
        if(pdfobject.isName())
            hashmap.put("Named", PdfName.decodeName(pdfobject.toString()));
        else
        if(pdfobject.isArray())
            hashmap.put("Page", makeBookmarkParam((PdfArray)pdfobject, inthashtable));
        hashmap.put("Action", "GoTo");
    }

    private static String makeBookmarkParam(PdfArray pdfarray, IntHashtable inthashtable)
    {
        StringBuffer stringbuffer = new StringBuffer();
        PdfObject pdfobject = pdfarray.getPdfObject(0);
        if(pdfobject.isNumber())
            stringbuffer.append(((PdfNumber)pdfobject).intValue() + 1);
        else
            stringbuffer.append(inthashtable.get(getNumber((PdfIndirectReference)pdfobject)));
        stringbuffer.append(' ').append(pdfarray.getPdfObject(1).toString().substring(1));
        for(int i = 2; i < pdfarray.size(); i++)
            stringbuffer.append(' ').append(pdfarray.getPdfObject(i).toString());

        return stringbuffer.toString();
    }

    private static int getNumber(PdfIndirectReference pdfindirectreference)
    {
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfindirectreference);
        if(pdfdictionary.contains(PdfName.TYPE) && pdfdictionary.get(PdfName.TYPE).equals(PdfName.PAGES) && pdfdictionary.contains(PdfName.KIDS))
        {
            PdfArray pdfarray = (PdfArray)pdfdictionary.get(PdfName.KIDS);
            pdfindirectreference = (PdfIndirectReference)pdfarray.getPdfObject(0);
        }
        return pdfindirectreference.getNumber();
    }

    public static List getBookmark(PdfReader pdfreader)
    {
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.OUTLINES));
        if(pdfobject == null || !pdfobject.isDictionary())
            return null;
        PdfDictionary pdfdictionary1 = (PdfDictionary)pdfobject;
        IntHashtable inthashtable = new IntHashtable();
        int i = pdfreader.getNumberOfPages();
        for(int j = 1; j <= i; j++)
        {
            inthashtable.put(pdfreader.getPageOrigRef(j).getNumber(), j);
            pdfreader.releasePage(j);
        }

        return bookmarkDepth(pdfreader, (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.FIRST)), inthashtable);
    }

    public static void eliminatePages(List list, int ai[])
    {
        if(list == null)
            return;
        java.util.ListIterator listiterator = list.listIterator();
        do
        {
            if(!listiterator.hasNext())
                break;
            HashMap hashmap = (HashMap)listiterator.next();
            boolean flag = false;
            if("GoTo".equals(hashmap.get("Action")))
            {
                String s = (String)hashmap.get("Page");
                if(s != null)
                {
                    s = s.trim();
                    int i = s.indexOf(' ');
                    int j;
                    if(i < 0)
                        j = Integer.parseInt(s);
                    else
                        j = Integer.parseInt(s.substring(0, i));
                    int k = ai.length & -2;
                    int l = 0;
                    do
                    {
                        if(l >= k)
                            break;
                        if(j >= ai[l] && j <= ai[l + 1])
                        {
                            flag = true;
                            break;
                        }
                        l += 2;
                    } while(true);
                }
            }
            List list1 = (List)hashmap.get("Kids");
            if(list1 != null)
            {
                eliminatePages(list1, ai);
                if(list1.isEmpty())
                {
                    hashmap.remove("Kids");
                    list1 = null;
                }
            }
            if(flag)
                if(list1 == null)
                {
                    listiterator.remove();
                } else
                {
                    hashmap.remove("Action");
                    hashmap.remove("Page");
                    hashmap.remove("Named");
                }
        } while(true);
    }

    public static void shiftPageNumbers(List list, int i, int ai[])
    {
        if(list == null)
            return;
        java.util.ListIterator listiterator = list.listIterator();
        do
        {
            if(!listiterator.hasNext())
                break;
            HashMap hashmap = (HashMap)listiterator.next();
            if("GoTo".equals(hashmap.get("Action")))
            {
                String s = (String)hashmap.get("Page");
                if(s != null)
                {
                    s = s.trim();
                    int j = s.indexOf(' ');
                    int k;
                    if(j < 0)
                        k = Integer.parseInt(s);
                    else
                        k = Integer.parseInt(s.substring(0, j));
                    boolean flag = false;
                    if(ai == null)
                    {
                        flag = true;
                    } else
                    {
                        int l = ai.length & -2;
                        int i1 = 0;
                        do
                        {
                            if(i1 >= l)
                                break;
                            if(k >= ai[i1] && k <= ai[i1 + 1])
                            {
                                flag = true;
                                break;
                            }
                            i1 += 2;
                        } while(true);
                    }
                    if(flag)
                        if(j < 0)
                            s = Integer.toString(k + i);
                        else
                            s = (k + i) + s.substring(j);
                    hashmap.put("Page", s);
                }
            }
            List list1 = (List)hashmap.get("Kids");
            if(list1 != null)
                shiftPageNumbers(list1, i, ai);
        } while(true);
    }

    static void createOutlineAction(PdfDictionary pdfdictionary, HashMap hashmap, PdfWriter pdfwriter, boolean flag)
    {
        try
        {
            String s = (String)hashmap.get("Action");
            String s1;
            if("GoTo".equals(s))
            {
                if((s1 = (String)hashmap.get("Named")) != null)
                {
                    if(flag)
                        pdfdictionary.put(PdfName.DEST, new PdfName(s1));
                    else
                        pdfdictionary.put(PdfName.DEST, new PdfString(s1, null));
                } else
                if((s1 = (String)hashmap.get("Page")) != null)
                {
                    PdfArray pdfarray = new PdfArray();
                    StringTokenizer stringtokenizer = new StringTokenizer(s1);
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
                        String s7 = stringtokenizer.nextToken();
                        if(s7.startsWith("/"))
                            s7 = s7.substring(1);
                        pdfarray.add(new PdfName(s7));
                        for(int j = 0; j < 4 && stringtokenizer.hasMoreTokens(); j++)
                        {
                            String s8 = stringtokenizer.nextToken();
                            if(s8.equals("null"))
                                pdfarray.add(PdfNull.PDFNULL);
                            else
                                pdfarray.add(new PdfNumber(s8));
                        }

                    }
                    pdfdictionary.put(PdfName.DEST, pdfarray);
                }
            } else
            if("GoToR".equals(s))
            {
                PdfDictionary pdfdictionary1 = new PdfDictionary();
                String s2;
                if((s2 = (String)hashmap.get("Named")) != null)
                    pdfdictionary1.put(PdfName.D, new PdfString(s2, null));
                else
                if((s2 = (String)hashmap.get("NamedN")) != null)
                    pdfdictionary1.put(PdfName.D, new PdfName(s2));
                else
                if((s2 = (String)hashmap.get("Page")) != null)
                {
                    PdfArray pdfarray1 = new PdfArray();
                    StringTokenizer stringtokenizer1 = new StringTokenizer(s2);
                    pdfarray1.add(new PdfNumber(stringtokenizer1.nextToken()));
                    if(!stringtokenizer1.hasMoreTokens())
                    {
                        pdfarray1.add(PdfName.XYZ);
                        pdfarray1.add(new float[] {
                            0.0F, 10000F, 0.0F
                        });
                    } else
                    {
                        String s9 = stringtokenizer1.nextToken();
                        if(s9.startsWith("/"))
                            s9 = s9.substring(1);
                        pdfarray1.add(new PdfName(s9));
                        for(int k = 0; k < 4 && stringtokenizer1.hasMoreTokens(); k++)
                        {
                            String s10 = stringtokenizer1.nextToken();
                            if(s10.equals("null"))
                                pdfarray1.add(PdfNull.PDFNULL);
                            else
                                pdfarray1.add(new PdfNumber(s10));
                        }

                    }
                    pdfdictionary1.put(PdfName.D, pdfarray1);
                }
                String s5 = (String)hashmap.get("File");
                if(pdfdictionary1.size() > 0 && s5 != null)
                {
                    pdfdictionary1.put(PdfName.S, PdfName.GOTOR);
                    pdfdictionary1.put(PdfName.F, new PdfString(s5));
                    String s6 = (String)hashmap.get("NewWindow");
                    if(s6 != null)
                        if(s6.equals("true"))
                            pdfdictionary1.put(PdfName.NEWWINDOW, PdfBoolean.PDFTRUE);
                        else
                        if(s6.equals("false"))
                            pdfdictionary1.put(PdfName.NEWWINDOW, PdfBoolean.PDFFALSE);
                    pdfdictionary.put(PdfName.A, pdfdictionary1);
                }
            } else
            if("URI".equals(s))
            {
                String s3 = (String)hashmap.get("URI");
                if(s3 != null)
                {
                    PdfDictionary pdfdictionary2 = new PdfDictionary();
                    pdfdictionary2.put(PdfName.S, PdfName.URI);
                    pdfdictionary2.put(PdfName.URI, new PdfString(s3));
                    pdfdictionary.put(PdfName.A, pdfdictionary2);
                }
            } else
            if("Launch".equals(s))
            {
                String s4 = (String)hashmap.get("File");
                if(s4 != null)
                {
                    PdfDictionary pdfdictionary3 = new PdfDictionary();
                    pdfdictionary3.put(PdfName.S, PdfName.LAUNCH);
                    pdfdictionary3.put(PdfName.F, new PdfString(s4));
                    pdfdictionary.put(PdfName.A, pdfdictionary3);
                }
            }
        }
        catch(Exception exception) { }
    }

    public static Object[] iterateOutlines(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, List list, boolean flag)
        throws IOException
    {
        PdfIndirectReference apdfindirectreference[] = new PdfIndirectReference[list.size()];
        for(int i = 0; i < apdfindirectreference.length; i++)
            apdfindirectreference[i] = pdfwriter.getPdfIndirectReference();

        int j = 0;
        int k = 0;
        for(java.util.ListIterator listiterator = list.listIterator(); listiterator.hasNext();)
        {
            HashMap hashmap = (HashMap)listiterator.next();
            Object aobj[] = null;
            List list1 = (List)hashmap.get("Kids");
            if(list1 != null && !list1.isEmpty())
                aobj = iterateOutlines(pdfwriter, apdfindirectreference[j], list1, flag);
            PdfDictionary pdfdictionary = new PdfDictionary();
            k++;
            if(aobj != null)
            {
                pdfdictionary.put(PdfName.FIRST, (PdfIndirectReference)aobj[0]);
                pdfdictionary.put(PdfName.LAST, (PdfIndirectReference)aobj[1]);
                int l = ((Integer)aobj[2]).intValue();
                if("false".equals(hashmap.get("Open")))
                {
                    pdfdictionary.put(PdfName.COUNT, new PdfNumber(-l));
                } else
                {
                    pdfdictionary.put(PdfName.COUNT, new PdfNumber(l));
                    k += l;
                }
            }
            pdfdictionary.put(PdfName.PARENT, pdfindirectreference);
            if(j > 0)
                pdfdictionary.put(PdfName.PREV, apdfindirectreference[j - 1]);
            if(j < apdfindirectreference.length - 1)
                pdfdictionary.put(PdfName.NEXT, apdfindirectreference[j + 1]);
            pdfdictionary.put(PdfName.TITLE, new PdfString((String)hashmap.get("Title"), "UnicodeBig"));
            String s = (String)hashmap.get("Color");
            if(s != null)
                try
                {
                    PdfArray pdfarray = new PdfArray();
                    StringTokenizer stringtokenizer = new StringTokenizer(s);
                    for(int j1 = 0; j1 < 3; j1++)
                    {
                        float f = Float.parseFloat(stringtokenizer.nextToken());
                        if(f < 0.0F)
                            f = 0.0F;
                        if(f > 1.0F)
                            f = 1.0F;
                        pdfarray.add(new PdfNumber(f));
                    }

                    pdfdictionary.put(PdfName.C, pdfarray);
                }
                catch(Exception exception) { }
            String s1 = (String)hashmap.get("Style");
            if(s1 != null)
            {
                s1 = s1.toLowerCase();
                int i1 = 0;
                if(s1.indexOf("italic") >= 0)
                    i1 |= 1;
                if(s1.indexOf("bold") >= 0)
                    i1 |= 2;
                if(i1 != 0)
                    pdfdictionary.put(PdfName.F, new PdfNumber(i1));
            }
            createOutlineAction(pdfdictionary, hashmap, pdfwriter, flag);
            pdfwriter.addToBody(pdfdictionary, apdfindirectreference[j]);
            j++;
        }

        return (new Object[] {
            apdfindirectreference[0], apdfindirectreference[apdfindirectreference.length - 1], new Integer(k)
        });
    }

    public static void exportToXMLNode(List list, Writer writer, int i, boolean flag)
        throws IOException
    {
        String s = "";
        for(int j = 0; j < i; j++)
            s = s + "  ";

        for(Iterator iterator = list.iterator(); iterator.hasNext(); writer.write("</Title>\n"))
        {
            HashMap hashmap = (HashMap)iterator.next();
            String s1 = null;
            writer.write(s);
            writer.write("<Title ");
            List list1 = null;
            for(Iterator iterator1 = hashmap.entrySet().iterator(); iterator1.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                String s2 = (String)entry.getKey();
                if(s2.equals("Title"))
                    s1 = (String)entry.getValue();
                else
                if(s2.equals("Kids"))
                {
                    list1 = (List)entry.getValue();
                } else
                {
                    writer.write(s2);
                    writer.write("=\"");
                    String s3 = (String)entry.getValue();
                    if(s2.equals("Named") || s2.equals("NamedN"))
                        s3 = SimpleNamedDestination.escapeBinaryString(s3);
                    writer.write(SimpleXMLParser.escapeXML(s3, flag));
                    writer.write("\" ");
                }
            }

            writer.write(">");
            if(s1 == null)
                s1 = "";
            writer.write(SimpleXMLParser.escapeXML(s1, flag));
            if(list1 != null)
            {
                writer.write("\n");
                exportToXMLNode(list1, writer, i + 1, flag);
                writer.write(s);
            }
        }

    }

    public static void exportToXML(List list, OutputStream outputstream, String s, boolean flag)
        throws IOException
    {
        String s1 = IanaEncodings.getJavaEncoding(s);
        BufferedWriter bufferedwriter = new BufferedWriter(new OutputStreamWriter(outputstream, s1));
        exportToXML(list, ((Writer) (bufferedwriter)), s, flag);
    }

    public static void exportToXML(List list, Writer writer, String s, boolean flag)
        throws IOException
    {
        writer.write("<?xml version=\"1.0\" encoding=\"");
        writer.write(SimpleXMLParser.escapeXML(s, flag));
        writer.write("\"?>\n<Bookmark>\n");
        exportToXMLNode(list, writer, 1, flag);
        writer.write("</Bookmark>\n");
        writer.flush();
    }

    public static List importFromXML(InputStream inputstream)
        throws IOException
    {
        SimpleBookmark simplebookmark = new SimpleBookmark();
        SimpleXMLParser.parse(simplebookmark, inputstream);
        return simplebookmark.topList;
    }

    public static List importFromXML(Reader reader)
        throws IOException
    {
        SimpleBookmark simplebookmark = new SimpleBookmark();
        SimpleXMLParser.parse(simplebookmark, reader);
        return simplebookmark.topList;
    }

    public void endDocument()
    {
    }

    public void endElement(String s)
    {
        if(s.equals("Bookmark"))
            if(attr.isEmpty())
                return;
            else
                throw new RuntimeException("Bookmark end tag out of place.");
        if(!s.equals("Title"))
            throw new RuntimeException("Invalid end tag - " + s);
        HashMap hashmap = (HashMap)attr.pop();
        String s1 = (String)hashmap.get("Title");
        hashmap.put("Title", s1.trim());
        String s2 = (String)hashmap.get("Named");
        if(s2 != null)
            hashmap.put("Named", SimpleNamedDestination.unEscapeBinaryString(s2));
        s2 = (String)hashmap.get("NamedN");
        if(s2 != null)
            hashmap.put("NamedN", SimpleNamedDestination.unEscapeBinaryString(s2));
        if(attr.isEmpty())
        {
            topList.add(hashmap);
        } else
        {
            HashMap hashmap1 = (HashMap)attr.peek();
            Object obj = (List)hashmap1.get("Kids");
            if(obj == null)
            {
                obj = new ArrayList();
                hashmap1.put("Kids", obj);
            }
            ((List) (obj)).add(hashmap);
        }
    }

    public void startDocument()
    {
    }

    public void startElement(String s, HashMap hashmap)
    {
        if(topList == null)
            if(s.equals("Bookmark"))
            {
                topList = new ArrayList();
                return;
            } else
            {
                throw new RuntimeException("Root element is not Bookmark: " + s);
            }
        if(!s.equals("Title"))
        {
            throw new RuntimeException("Tag " + s + " not allowed.");
        } else
        {
            HashMap hashmap1 = new HashMap(hashmap);
            hashmap1.put("Title", "");
            hashmap1.remove("Kids");
            attr.push(hashmap1);
            return;
        }
    }

    public void text(String s)
    {
        if(attr.isEmpty())
        {
            return;
        } else
        {
            HashMap hashmap = (HashMap)attr.peek();
            String s1 = (String)hashmap.get("Title");
            s1 = s1 + s;
            hashmap.put("Title", s1);
            return;
        }
    }

    private ArrayList topList;
    private Stack attr;
}
