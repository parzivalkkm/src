// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.codec.Base64;
import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Node;

// Referenced classes of package com.lowagie.text.pdf:
//            XfaForm, PdfStamperImp, PdfDictionary, PdfArray, 
//            PdfName, PdfString, PRTokeniser, GrayColor, 
//            CMYKColor, PRIndirectReference, DocumentFont, BaseFont, 
//            PRStream, TextField, PdfNumber, PdfAppearance, 
//            PdfIndirectReference, FontDetails, PdfPKCS7, PushbuttonField, 
//            PdfReader, PdfObject, FdfWriter, PdfEncodings, 
//            BaseField, ExtendedColor, PdfWriter, ByteBuffer, 
//            PdfFormField, FdfReader, XfdfReader, PdfBoolean, 
//            PdfDate, RandomAccessFileOrArray, IntHashtable

public class AcroFields
{
    private static class SorterComparator
        implements Comparator
    {

        public int compare(Object obj, Object obj1)
        {
            int i = ((int[])((Object[])obj)[1])[0];
            int j = ((int[])((Object[])obj1)[1])[0];
            return i - j;
        }

        private SorterComparator()
        {
        }

    }

    private static class RevisionStream extends InputStream
    {

        public int read()
            throws IOException
        {
            int i = read(b);
            if(i != 1)
                return -1;
            else
                return b[0] & 0xff;
        }

        public int read(byte abyte0[], int i, int j)
            throws IOException
        {
            if(abyte0 == null)
                throw new NullPointerException();
            if(i < 0 || i > abyte0.length || j < 0 || i + j > abyte0.length || i + j < 0)
                throw new IndexOutOfBoundsException();
            if(j == 0)
                return 0;
            if(rangePosition >= length)
            {
                close();
                return -1;
            } else
            {
                int k = Math.min(j, length - rangePosition);
                raf.readFully(abyte0, i, k);
                rangePosition += k;
                return k;
            }
        }

        public void close()
            throws IOException
        {
            if(!closed)
            {
                raf.close();
                closed = true;
            }
        }

        private byte b[];
        private RandomAccessFileOrArray raf;
        private int length;
        private int rangePosition;
        private boolean closed;

        private RevisionStream(RandomAccessFileOrArray randomaccessfileorarray, int i)
        {
            b = new byte[1];
            rangePosition = 0;
            raf = randomaccessfileorarray;
            length = i;
        }

    }

    private static class InstHit
    {

        public boolean isHit(int i)
        {
            if(hits == null)
                return true;
            else
                return hits.containsKey(i);
        }

        IntHashtable hits;

        public InstHit(int ai[])
        {
            if(ai == null)
                return;
            hits = new IntHashtable();
            for(int i = 0; i < ai.length; i++)
                hits.put(ai[i], 1);

        }
    }

    public static class Item
    {

        public void writeToAll(PdfName pdfname, PdfObject pdfobject, int i)
        {
            Object obj = null;
            if((i & 1) != 0)
            {
                for(int j = 0; j < merged.size(); j++)
                {
                    PdfDictionary pdfdictionary = getMerged(j);
                    pdfdictionary.put(pdfname, pdfobject);
                }

            }
            if((i & 2) != 0)
            {
                for(int k = 0; k < widgets.size(); k++)
                {
                    PdfDictionary pdfdictionary1 = getWidget(k);
                    pdfdictionary1.put(pdfname, pdfobject);
                }

            }
            if((i & 4) != 0)
            {
                for(int l = 0; l < values.size(); l++)
                {
                    PdfDictionary pdfdictionary2 = getValue(l);
                    pdfdictionary2.put(pdfname, pdfobject);
                }

            }
        }

        public void markUsed(AcroFields acrofields, int i)
        {
            if((i & 4) != 0)
            {
                for(int j = 0; j < size(); j++)
                    acrofields.markUsed(getValue(j));

            }
            if((i & 2) != 0)
            {
                for(int k = 0; k < size(); k++)
                    acrofields.markUsed(getWidget(k));

            }
        }

        public int size()
        {
            return values.size();
        }

        void remove(int i)
        {
            values.remove(i);
            widgets.remove(i);
            widget_refs.remove(i);
            merged.remove(i);
            page.remove(i);
            tabOrder.remove(i);
        }

        public PdfDictionary getValue(int i)
        {
            return (PdfDictionary)values.get(i);
        }

        void addValue(PdfDictionary pdfdictionary)
        {
            values.add(pdfdictionary);
        }

        public PdfDictionary getWidget(int i)
        {
            return (PdfDictionary)widgets.get(i);
        }

        void addWidget(PdfDictionary pdfdictionary)
        {
            widgets.add(pdfdictionary);
        }

        public PdfIndirectReference getWidgetRef(int i)
        {
            return (PdfIndirectReference)widget_refs.get(i);
        }

        void addWidgetRef(PdfIndirectReference pdfindirectreference)
        {
            widget_refs.add(pdfindirectreference);
        }

        public PdfDictionary getMerged(int i)
        {
            return (PdfDictionary)merged.get(i);
        }

        void addMerged(PdfDictionary pdfdictionary)
        {
            merged.add(pdfdictionary);
        }

        public Integer getPage(int i)
        {
            return (Integer)page.get(i);
        }

        void addPage(int i)
        {
            page.add(new Integer(i));
        }

        void forcePage(int i, int j)
        {
            page.set(i, new Integer(j));
        }

        public Integer getTabOrder(int i)
        {
            return (Integer)tabOrder.get(i);
        }

        void addTabOrder(int i)
        {
            tabOrder.add(new Integer(i));
        }

        public static final int WRITE_MERGED = 1;
        public static final int WRITE_WIDGET = 2;
        public static final int WRITE_VALUE = 4;
        /**
         * @deprecated Field values is deprecated
         */
        public ArrayList values;
        /**
         * @deprecated Field widgets is deprecated
         */
        public ArrayList widgets;
        /**
         * @deprecated Field widget_refs is deprecated
         */
        public ArrayList widget_refs;
        /**
         * @deprecated Field merged is deprecated
         */
        public ArrayList merged;
        /**
         * @deprecated Field page is deprecated
         */
        public ArrayList page;
        /**
         * @deprecated Field tabOrder is deprecated
         */
        public ArrayList tabOrder;

        public Item()
        {
            values = new ArrayList();
            widgets = new ArrayList();
            widget_refs = new ArrayList();
            merged = new ArrayList();
            page = new ArrayList();
            tabOrder = new ArrayList();
        }
    }


    AcroFields(PdfReader pdfreader, PdfWriter pdfwriter)
    {
        extensionFonts = new HashMap();
        generateAppearances = true;
        localFonts = new HashMap();
        reader = pdfreader;
        writer = pdfwriter;
        try
        {
            xfa = new XfaForm(pdfreader);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        if(pdfwriter instanceof PdfStamperImp)
            append = ((PdfStamperImp)pdfwriter).isAppend();
        fill();
    }

    void fill()
    {
        fields = new HashMap();
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(reader.getCatalog().get(PdfName.ACROFORM));
        if(pdfdictionary == null)
            return;
        PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.FIELDS));
        if(pdfarray == null || pdfarray.size() == 0)
            return;
        pdfarray = null;
        for(int i = 1; i <= reader.getNumberOfPages(); i++)
        {
            PdfDictionary pdfdictionary1 = reader.getPageNRelease(i);
            PdfArray pdfarray1 = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.ANNOTS), pdfdictionary1);
            if(pdfarray1 == null)
                continue;
            for(int j = 0; j < pdfarray1.size(); j++)
            {
                PdfDictionary pdfdictionary2 = pdfarray1.getAsDict(j);
                if(pdfdictionary2 == null)
                {
                    PdfReader.releaseLastXrefPartial(pdfarray1.getAsIndirectObject(j));
                    continue;
                }
                if(!PdfName.WIDGET.equals(pdfdictionary2.getAsName(PdfName.SUBTYPE)))
                {
                    PdfReader.releaseLastXrefPartial(pdfarray1.getAsIndirectObject(j));
                    continue;
                }
                PdfDictionary pdfdictionary3 = pdfdictionary2;
                PdfDictionary pdfdictionary4 = new PdfDictionary();
                pdfdictionary4.putAll(pdfdictionary2);
                String s = "";
                PdfDictionary pdfdictionary5 = null;
                PdfObject pdfobject = null;
                for(; pdfdictionary2 != null; pdfdictionary2 = pdfdictionary2.getAsDict(PdfName.PARENT))
                {
                    pdfdictionary4.mergeDifferent(pdfdictionary2);
                    PdfString pdfstring = pdfdictionary2.getAsString(PdfName.T);
                    if(pdfstring != null)
                        s = pdfstring.toUnicodeString() + "." + s;
                    if(pdfobject == null && pdfdictionary2.get(PdfName.V) != null)
                        pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.V));
                    if(pdfdictionary5 != null || pdfstring == null)
                        continue;
                    pdfdictionary5 = pdfdictionary2;
                    if(pdfdictionary2.get(PdfName.V) == null && pdfobject != null)
                        pdfdictionary5.put(PdfName.V, pdfobject);
                }

                if(s.length() > 0)
                    s = s.substring(0, s.length() - 1);
                Item item = (Item)fields.get(s);
                if(item == null)
                {
                    item = new Item();
                    fields.put(s, item);
                }
                if(pdfdictionary5 == null)
                    item.addValue(pdfdictionary3);
                else
                    item.addValue(pdfdictionary5);
                item.addWidget(pdfdictionary3);
                item.addWidgetRef(pdfarray1.getAsIndirectObject(j));
                if(pdfdictionary != null)
                    pdfdictionary4.mergeDifferent(pdfdictionary);
                item.addMerged(pdfdictionary4);
                item.addPage(i);
                item.addTabOrder(j);
            }

        }

    }

    public String[] getAppearanceStates(String s)
    {
        Item item = (Item)fields.get(s);
        if(item == null)
            return null;
        HashMap hashmap = new HashMap();
        PdfDictionary pdfdictionary = item.getValue(0);
        PdfString pdfstring = pdfdictionary.getAsString(PdfName.OPT);
        if(pdfstring != null)
        {
            hashmap.put(pdfstring.toUnicodeString(), null);
        } else
        {
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.OPT);
            if(pdfarray != null)
            {
                for(int j = 0; j < pdfarray.size(); j++)
                {
                    PdfString pdfstring1 = pdfarray.getAsString(j);
                    if(pdfstring1 != null)
                        hashmap.put(pdfstring1.toUnicodeString(), null);
                }

            }
        }
        for(int i = 0; i < item.size(); i++)
        {
            PdfDictionary pdfdictionary1 = item.getWidget(i);
            pdfdictionary1 = pdfdictionary1.getAsDict(PdfName.AP);
            if(pdfdictionary1 == null)
                continue;
            pdfdictionary1 = pdfdictionary1.getAsDict(PdfName.N);
            if(pdfdictionary1 == null)
                continue;
            String s1;
            for(Iterator iterator = pdfdictionary1.getKeys().iterator(); iterator.hasNext(); hashmap.put(s1, null))
                s1 = PdfName.decodeName(((PdfName)iterator.next()).toString());

        }

        String as[] = new String[hashmap.size()];
        return (String[])hashmap.keySet().toArray(as);
    }

    private String[] getListOption(String s, int i)
    {
        Item item = getFieldItem(s);
        if(item == null)
            return null;
        PdfArray pdfarray = item.getMerged(0).getAsArray(PdfName.OPT);
        if(pdfarray == null)
            return null;
        String as[] = new String[pdfarray.size()];
        for(int j = 0; j < pdfarray.size(); j++)
        {
            PdfObject pdfobject = pdfarray.getDirectObject(j);
            try
            {
                if(pdfobject.isArray())
                    pdfobject = ((PdfArray)pdfobject).getDirectObject(i);
                if(pdfobject.isString())
                    as[j] = ((PdfString)pdfobject).toUnicodeString();
                else
                    as[j] = pdfobject.toString();
            }
            catch(Exception exception)
            {
                as[j] = "";
            }
        }

        return as;
    }

    public String[] getListOptionExport(String s)
    {
        return getListOption(s, 0);
    }

    public String[] getListOptionDisplay(String s)
    {
        return getListOption(s, 1);
    }

    public boolean setListOption(String s, String as[], String as1[])
    {
        if(as == null && as1 == null)
            return false;
        if(as != null && as1 != null && as.length != as1.length)
            throw new IllegalArgumentException("The export and the display array must have the same size.");
        int i = getFieldType(s);
        if(i != 6 && i != 5)
            return false;
        Item item = (Item)fields.get(s);
        String as2[] = null;
        if(as == null && as1 != null)
            as2 = as1;
        else
        if(as != null && as1 == null)
            as2 = as;
        PdfArray pdfarray = new PdfArray();
        if(as2 != null)
        {
            for(int j = 0; j < as2.length; j++)
                pdfarray.add(new PdfString(as2[j], "UnicodeBig"));

        } else
        {
            for(int k = 0; k < as.length; k++)
            {
                PdfArray pdfarray1 = new PdfArray();
                pdfarray1.add(new PdfString(as[k], "UnicodeBig"));
                pdfarray1.add(new PdfString(as1[k], "UnicodeBig"));
                pdfarray.add(pdfarray1);
            }

        }
        item.writeToAll(PdfName.OPT, pdfarray, 5);
        return true;
    }

    public int getFieldType(String s)
    {
        Item item = getFieldItem(s);
        if(item == null)
            return 0;
        PdfDictionary pdfdictionary = item.getMerged(0);
        PdfName pdfname = pdfdictionary.getAsName(PdfName.FT);
        if(pdfname == null)
            return 0;
        int i = 0;
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.FF);
        if(pdfnumber != null)
            i = pdfnumber.intValue();
        if(PdfName.BTN.equals(pdfname))
        {
            if((i & 0x10000) != 0)
                return 1;
            return (i & 0x8000) == 0 ? 2 : 3;
        }
        if(PdfName.TX.equals(pdfname))
            return 4;
        if(PdfName.CH.equals(pdfname))
            return (i & 0x20000) == 0 ? 5 : 6;
        return !PdfName.SIG.equals(pdfname) ? 0 : 7;
    }

    public void exportAsFdf(FdfWriter fdfwriter)
    {
        Iterator iterator = fields.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Item item = (Item)entry.getValue();
            String s = (String)entry.getKey();
            PdfObject pdfobject = item.getMerged(0).get(PdfName.V);
            if(pdfobject != null)
            {
                String s1 = getField(s);
                if(lastWasString)
                    fdfwriter.setFieldAsString(s, s1);
                else
                    fdfwriter.setFieldAsName(s, s1);
            }
        } while(true);
    }

    public boolean renameField(String s, String s1)
    {
        int i = s.lastIndexOf('.') + 1;
        int j = s1.lastIndexOf('.') + 1;
        if(i != j)
            return false;
        if(!s.substring(0, i).equals(s1.substring(0, j)))
            return false;
        if(fields.containsKey(s1))
            return false;
        Item item = (Item)fields.get(s);
        if(item == null)
        {
            return false;
        } else
        {
            s1 = s1.substring(j);
            PdfString pdfstring = new PdfString(s1, "UnicodeBig");
            item.writeToAll(PdfName.T, pdfstring, 5);
            item.markUsed(this, 4);
            fields.remove(s);
            fields.put(s1, item);
            return true;
        }
    }

    public static Object[] splitDAelements(String s)
    {
        try
        {
            PRTokeniser prtokeniser = new PRTokeniser(PdfEncodings.convertToBytes(s, null));
            ArrayList arraylist = new ArrayList();
            Object aobj[] = new Object[3];
            do
            {
                if(!prtokeniser.nextToken())
                    break;
                if(prtokeniser.getTokenType() != 4)
                    if(prtokeniser.getTokenType() == 10)
                    {
                        String s1 = prtokeniser.getStringValue();
                        if(s1.equals("Tf"))
                        {
                            if(arraylist.size() >= 2)
                            {
                                aobj[0] = arraylist.get(arraylist.size() - 2);
                                aobj[1] = new Float((String)arraylist.get(arraylist.size() - 1));
                            }
                        } else
                        if(s1.equals("g"))
                        {
                            if(arraylist.size() >= 1)
                            {
                                float f = (new Float((String)arraylist.get(arraylist.size() - 1))).floatValue();
                                if(f != 0.0F)
                                    aobj[2] = new GrayColor(f);
                            }
                        } else
                        if(s1.equals("rg"))
                        {
                            if(arraylist.size() >= 3)
                            {
                                float f1 = (new Float((String)arraylist.get(arraylist.size() - 3))).floatValue();
                                float f3 = (new Float((String)arraylist.get(arraylist.size() - 2))).floatValue();
                                float f5 = (new Float((String)arraylist.get(arraylist.size() - 1))).floatValue();
                                aobj[2] = new Color(f1, f3, f5);
                            }
                        } else
                        if(s1.equals("k") && arraylist.size() >= 4)
                        {
                            float f2 = (new Float((String)arraylist.get(arraylist.size() - 4))).floatValue();
                            float f4 = (new Float((String)arraylist.get(arraylist.size() - 3))).floatValue();
                            float f6 = (new Float((String)arraylist.get(arraylist.size() - 2))).floatValue();
                            float f7 = (new Float((String)arraylist.get(arraylist.size() - 1))).floatValue();
                            aobj[2] = new CMYKColor(f2, f4, f6, f7);
                        }
                        arraylist.clear();
                    } else
                    {
                        arraylist.add(prtokeniser.getStringValue());
                    }
            } while(true);
            return aobj;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void decodeGenericDictionary(PdfDictionary pdfdictionary, BaseField basefield)
        throws IOException, DocumentException
    {
        int i = 0;
        PdfString pdfstring = pdfdictionary.getAsString(PdfName.DA);
        if(pdfstring != null)
        {
            Object aobj[] = splitDAelements(pdfstring.toUnicodeString());
            if(aobj[1] != null)
                basefield.setFontSize(((Float)aobj[1]).floatValue());
            if(aobj[2] != null)
                basefield.setTextColor((Color)aobj[2]);
            if(aobj[0] != null)
            {
                PdfDictionary pdfdictionary2 = pdfdictionary.getAsDict(PdfName.DR);
                if(pdfdictionary2 != null)
                {
                    pdfdictionary2 = pdfdictionary2.getAsDict(PdfName.FONT);
                    if(pdfdictionary2 != null)
                    {
                        PdfObject pdfobject = pdfdictionary2.get(new PdfName((String)aobj[0]));
                        if(pdfobject != null && pdfobject.type() == 10)
                        {
                            PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
                            DocumentFont documentfont = new DocumentFont((PRIndirectReference)pdfobject);
                            basefield.setFont(documentfont);
                            Integer integer = new Integer(prindirectreference.getNumber());
                            BaseFont basefont1 = (BaseFont)extensionFonts.get(integer);
                            if(basefont1 == null && !extensionFonts.containsKey(integer))
                            {
                                PdfDictionary pdfdictionary4 = (PdfDictionary)PdfReader.getPdfObject(pdfobject);
                                PdfDictionary pdfdictionary5 = pdfdictionary4.getAsDict(PdfName.FONTDESCRIPTOR);
                                if(pdfdictionary5 != null)
                                {
                                    PRStream prstream = (PRStream)PdfReader.getPdfObject(pdfdictionary5.get(PdfName.FONTFILE2));
                                    if(prstream == null)
                                        prstream = (PRStream)PdfReader.getPdfObject(pdfdictionary5.get(PdfName.FONTFILE3));
                                    if(prstream == null)
                                    {
                                        extensionFonts.put(integer, null);
                                    } else
                                    {
                                        try
                                        {
                                            basefont1 = BaseFont.createFont("font.ttf", "Identity-H", true, false, PdfReader.getStreamBytes(prstream), null);
                                        }
                                        catch(Exception exception1) { }
                                        extensionFonts.put(integer, basefont1);
                                    }
                                }
                            }
                            if(basefield instanceof TextField)
                                ((TextField)basefield).setExtensionFont(basefont1);
                        } else
                        {
                            BaseFont basefont = (BaseFont)localFonts.get(aobj[0]);
                            if(basefont == null)
                            {
                                String as[] = (String[])stdFieldFontNames.get(aobj[0]);
                                if(as != null)
                                    try
                                    {
                                        String s = "winansi";
                                        if(as.length > 1)
                                            s = as[1];
                                        basefont = BaseFont.createFont(as[0], s, false);
                                        basefield.setFont(basefont);
                                    }
                                    catch(Exception exception) { }
                            } else
                            {
                                basefield.setFont(basefont);
                            }
                        }
                    }
                }
            }
        }
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.MK);
        if(pdfdictionary1 != null)
        {
            PdfArray pdfarray = pdfdictionary1.getAsArray(PdfName.BC);
            Color color = getMKColor(pdfarray);
            basefield.setBorderColor(color);
            if(color != null)
                basefield.setBorderWidth(1.0F);
            pdfarray = pdfdictionary1.getAsArray(PdfName.BG);
            basefield.setBackgroundColor(getMKColor(pdfarray));
            PdfNumber pdfnumber2 = pdfdictionary1.getAsNumber(PdfName.R);
            if(pdfnumber2 != null)
                basefield.setRotation(pdfnumber2.intValue());
        }
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.F);
        i = 0;
        basefield.setVisibility(2);
        if(pdfnumber != null)
        {
            i = pdfnumber.intValue();
            if((i & 4) != 0 && (i & 2) != 0)
                basefield.setVisibility(1);
            else
            if((i & 4) != 0 && (i & 0x20) != 0)
                basefield.setVisibility(3);
            else
            if((i & 4) != 0)
                basefield.setVisibility(0);
        }
        pdfnumber = pdfdictionary.getAsNumber(PdfName.FF);
        i = 0;
        if(pdfnumber != null)
            i = pdfnumber.intValue();
        basefield.setOptions(i);
        if((i & 0x1000000) != 0)
        {
            PdfNumber pdfnumber1 = pdfdictionary.getAsNumber(PdfName.MAXLEN);
            int j = 0;
            if(pdfnumber1 != null)
                j = pdfnumber1.intValue();
            basefield.setMaxCharacterLength(j);
        }
        pdfnumber = pdfdictionary.getAsNumber(PdfName.Q);
        if(pdfnumber != null)
            if(pdfnumber.intValue() == 1)
                basefield.setAlignment(1);
            else
            if(pdfnumber.intValue() == 2)
                basefield.setAlignment(2);
        PdfDictionary pdfdictionary3 = pdfdictionary.getAsDict(PdfName.BS);
        if(pdfdictionary3 != null)
        {
            PdfNumber pdfnumber3 = pdfdictionary3.getAsNumber(PdfName.W);
            if(pdfnumber3 != null)
                basefield.setBorderWidth(pdfnumber3.floatValue());
            PdfName pdfname = pdfdictionary3.getAsName(PdfName.S);
            if(PdfName.D.equals(pdfname))
                basefield.setBorderStyle(1);
            else
            if(PdfName.B.equals(pdfname))
                basefield.setBorderStyle(2);
            else
            if(PdfName.I.equals(pdfname))
                basefield.setBorderStyle(3);
            else
            if(PdfName.U.equals(pdfname))
                basefield.setBorderStyle(4);
        } else
        {
            PdfArray pdfarray1 = pdfdictionary.getAsArray(PdfName.BORDER);
            if(pdfarray1 != null)
            {
                if(pdfarray1.size() >= 3)
                    basefield.setBorderWidth(pdfarray1.getAsNumber(2).floatValue());
                if(pdfarray1.size() >= 4)
                    basefield.setBorderStyle(1);
            }
        }
    }

    PdfAppearance getAppearance(PdfDictionary pdfdictionary, String s, String s1)
        throws IOException, DocumentException
    {
        topFirst = 0;
        TextField textfield = null;
        if(fieldCache == null || !fieldCache.containsKey(s1))
        {
            textfield = new TextField(writer, null, null);
            textfield.setExtraMargin(extraMarginLeft, extraMarginTop);
            textfield.setBorderWidth(0.0F);
            textfield.setSubstitutionFonts(substitutionFonts);
            decodeGenericDictionary(pdfdictionary, textfield);
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.RECT);
            Rectangle rectangle = PdfReader.getNormalizedRectangle(pdfarray);
            if(textfield.getRotation() == 90 || textfield.getRotation() == 270)
                rectangle = rectangle.rotate();
            textfield.setBox(rectangle);
            if(fieldCache != null)
                fieldCache.put(s1, textfield);
        } else
        {
            textfield = (TextField)fieldCache.get(s1);
            textfield.setWriter(writer);
        }
        PdfName pdfname = pdfdictionary.getAsName(PdfName.FT);
        if(PdfName.TX.equals(pdfname))
        {
            textfield.setText(s);
            return textfield.getAppearance();
        }
        if(!PdfName.CH.equals(pdfname))
            throw new DocumentException("An appearance was requested without a variable text field.");
        PdfArray pdfarray1 = pdfdictionary.getAsArray(PdfName.OPT);
        int i = 0;
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.FF);
        if(pdfnumber != null)
            i = pdfnumber.intValue();
        if((i & 0x20000) != 0 && pdfarray1 == null)
        {
            textfield.setText(s);
            return textfield.getAppearance();
        }
        if(pdfarray1 != null)
        {
            String as[] = new String[pdfarray1.size()];
            String as1[] = new String[pdfarray1.size()];
            for(int j = 0; j < pdfarray1.size(); j++)
            {
                PdfObject pdfobject = pdfarray1.getPdfObject(j);
                if(pdfobject.isString())
                {
                    as[j] = as1[j] = ((PdfString)pdfobject).toUnicodeString();
                } else
                {
                    PdfArray pdfarray2 = (PdfArray)pdfobject;
                    as1[j] = pdfarray2.getAsString(0).toUnicodeString();
                    as[j] = pdfarray2.getAsString(1).toUnicodeString();
                }
            }

            if((i & 0x20000) != 0)
            {
                int k = 0;
                do
                {
                    if(k >= as.length)
                        break;
                    if(s.equals(as1[k]))
                    {
                        s = as[k];
                        break;
                    }
                    k++;
                } while(true);
                textfield.setText(s);
                return textfield.getAppearance();
            }
            int l = 0;
            int i1 = 0;
            do
            {
                if(i1 >= as1.length)
                    break;
                if(s.equals(as1[i1]))
                {
                    l = i1;
                    break;
                }
                i1++;
            } while(true);
            textfield.setChoices(as);
            textfield.setChoiceExports(as1);
            textfield.setChoiceSelection(l);
        }
        PdfAppearance pdfappearance = textfield.getListAppearance();
        topFirst = textfield.getTopFirst();
        return pdfappearance;
    }

    Color getMKColor(PdfArray pdfarray)
    {
        if(pdfarray == null)
            return null;
        switch(pdfarray.size())
        {
        case 1: // '\001'
            return new GrayColor(pdfarray.getAsNumber(0).floatValue());

        case 3: // '\003'
            return new Color(ExtendedColor.normalize(pdfarray.getAsNumber(0).floatValue()), ExtendedColor.normalize(pdfarray.getAsNumber(1).floatValue()), ExtendedColor.normalize(pdfarray.getAsNumber(2).floatValue()));

        case 4: // '\004'
            return new CMYKColor(pdfarray.getAsNumber(0).floatValue(), pdfarray.getAsNumber(1).floatValue(), pdfarray.getAsNumber(2).floatValue(), pdfarray.getAsNumber(3).floatValue());

        case 2: // '\002'
        default:
            return null;
        }
    }

    public String getField(String s)
    {
        if(xfa.isXfaPresent())
        {
            s = xfa.findFieldName(s, this);
            if(s == null)
            {
                return null;
            } else
            {
                s = XfaForm.Xml2Som.getShortName(s);
                return XfaForm.getNodeText(xfa.findDatasetsNode(s));
            }
        }
        Item item = (Item)fields.get(s);
        if(item == null)
            return null;
        lastWasString = false;
        PdfDictionary pdfdictionary = item.getMerged(0);
        PdfName pdfname = pdfdictionary.getAsName(PdfName.V);
        PdfString pdfstring = pdfdictionary.getAsString(PdfName.V);
        if(pdfname == null && pdfstring == null)
            return "";
        PdfName pdfname1 = pdfdictionary.getAsName(PdfName.FT);
        if(PdfName.BTN.equals(pdfname1))
        {
            PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.FF);
            int i = 0;
            if(pdfnumber != null)
                i = pdfnumber.intValue();
            if((i & 0x10000) != 0)
                return "";
            String s1 = "";
            if(pdfname != null)
                s1 = PdfName.decodeName(pdfname.toString());
            else
            if(pdfstring != null)
                s1 = pdfstring.toUnicodeString();
            PdfArray pdfarray = item.getValue(0).getAsArray(PdfName.OPT);
            if(pdfarray != null)
            {
                boolean flag = false;
                try
                {
                    int j = Integer.parseInt(s1);
                    PdfString pdfstring1 = pdfarray.getAsString(j);
                    s1 = pdfstring1.toUnicodeString();
                    lastWasString = true;
                }
                catch(Exception exception) { }
            }
            return s1;
        }
        if(pdfstring != null)
        {
            lastWasString = true;
            return pdfstring.toUnicodeString();
        }
        if(pdfname != null)
            return PdfName.decodeName(pdfname.toString());
        else
            return "";
    }

    public String[] getListSelection(String s)
    {
        String s1 = getField(s);
        String as[];
        if(s1 == null)
            as = new String[0];
        else
            as = (new String[] {
                s1
            });
        Item item = (Item)fields.get(s);
        if(item == null)
            return as;
        PdfArray pdfarray = item.getMerged(0).getAsArray(PdfName.I);
        if(pdfarray == null)
            return as;
        as = new String[pdfarray.size()];
        String as1[] = getListOptionExport(s);
        int i = 0;
        for(java.util.ListIterator listiterator = pdfarray.listIterator(); listiterator.hasNext();)
        {
            PdfNumber pdfnumber = (PdfNumber)listiterator.next();
            as[i++] = as1[pdfnumber.intValue()];
        }

        return as;
    }

    public boolean setFieldProperty(String s, String s1, Object obj, int ai[])
    {
        if(writer == null)
            throw new RuntimeException("This AcroFields instance is read-only.");
        Item item;
        InstHit insthit;
        PdfDictionary pdfdictionary;
        PdfString pdfstring;
        int i;
        PdfName pdfname;
        PdfDictionary pdfdictionary1;
        Object aobj[];
        int j;
        Object aobj1[];
        Object obj1;
        Object obj2;
        Object obj3;
        PdfName pdfname1;
        PdfDictionary pdfdictionary2;
        PdfIndirectReference pdfindirectreference;
        PdfDictionary pdfdictionary3;
        PdfDictionary pdfdictionary4;
        PdfIndirectReference pdfindirectreference1;
        Object obj4;
        PdfString pdfstring1;
        try
        {
            item = (Item)fields.get(s);
            if(item == null)
                return false;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        insthit = new InstHit(ai);
        if(s1.equalsIgnoreCase("textfont"))
        {
            for(i = 0; i < item.size(); i++)
                if(insthit.isHit(i))
                {
                    pdfdictionary = item.getMerged(i);
                    pdfstring = pdfdictionary.getAsString(PdfName.DA);
                    pdfdictionary1 = pdfdictionary.getAsDict(PdfName.DR);
                    if(pdfstring != null && pdfdictionary1 != null)
                    {
                        aobj1 = splitDAelements(pdfstring.toUnicodeString());
                        obj2 = new PdfAppearance();
                        if(aobj1[0] != null)
                        {
                            obj3 = (BaseFont)obj;
                            pdfname1 = (PdfName)PdfAppearance.stdFieldFontNames.get(((BaseFont) (obj3)).getPostscriptFontName());
                            if(pdfname1 == null)
                                pdfname1 = new PdfName(((BaseFont) (obj3)).getPostscriptFontName());
                            pdfdictionary2 = pdfdictionary1.getAsDict(PdfName.FONT);
                            if(pdfdictionary2 == null)
                            {
                                pdfdictionary2 = new PdfDictionary();
                                pdfdictionary1.put(PdfName.FONT, pdfdictionary2);
                            }
                            pdfindirectreference = (PdfIndirectReference)pdfdictionary2.get(pdfname1);
                            pdfdictionary3 = reader.getCatalog().getAsDict(PdfName.ACROFORM);
                            markUsed(pdfdictionary3);
                            pdfdictionary1 = pdfdictionary3.getAsDict(PdfName.DR);
                            if(pdfdictionary1 == null)
                            {
                                pdfdictionary1 = new PdfDictionary();
                                pdfdictionary3.put(PdfName.DR, pdfdictionary1);
                            }
                            markUsed(pdfdictionary1);
                            pdfdictionary4 = pdfdictionary1.getAsDict(PdfName.FONT);
                            if(pdfdictionary4 == null)
                            {
                                pdfdictionary4 = new PdfDictionary();
                                pdfdictionary1.put(PdfName.FONT, pdfdictionary4);
                            }
                            markUsed(pdfdictionary4);
                            pdfindirectreference1 = (PdfIndirectReference)pdfdictionary4.get(pdfname1);
                            if(pdfindirectreference1 != null)
                            {
                                if(pdfindirectreference == null)
                                    pdfdictionary2.put(pdfname1, pdfindirectreference1);
                            } else
                            if(pdfindirectreference == null)
                            {
                                if(((BaseFont) (obj3)).getFontType() == 4)
                                {
                                    obj4 = new FontDetails(null, ((DocumentFont)obj3).getIndirectReference(), ((BaseFont) (obj3)));
                                } else
                                {
                                    ((BaseFont) (obj3)).setSubset(false);
                                    obj4 = writer.addSimple(((BaseFont) (obj3)));
                                    localFonts.put(pdfname1.toString().substring(1), obj3);
                                }
                                pdfdictionary4.put(pdfname1, ((FontDetails) (obj4)).getIndirectReference());
                                pdfdictionary2.put(pdfname1, ((FontDetails) (obj4)).getIndirectReference());
                            }
                            obj4 = ((PdfAppearance) (obj2)).getInternalBuffer();
                            ((ByteBuffer) (obj4)).append(pdfname1.getBytes()).append(' ').append(((Float)aobj1[1]).floatValue()).append(" Tf ");
                            if(aobj1[2] != null)
                                ((PdfAppearance) (obj2)).setColorFill((Color)aobj1[2]);
                            pdfstring1 = new PdfString(((PdfAppearance) (obj2)).toString());
                            item.getMerged(i).put(PdfName.DA, pdfstring1);
                            item.getWidget(i).put(PdfName.DA, pdfstring1);
                            markUsed(item.getWidget(i));
                        }
                    }
                }

            break MISSING_BLOCK_LABEL_1198;
        }
        if(s1.equalsIgnoreCase("textcolor"))
        {
            for(i = 0; i < item.size(); i++)
                if(insthit.isHit(i))
                {
                    pdfdictionary = item.getMerged(i);
                    pdfstring = pdfdictionary.getAsString(PdfName.DA);
                    if(pdfstring != null)
                    {
                        aobj = splitDAelements(pdfstring.toUnicodeString());
                        obj1 = new PdfAppearance();
                        if(aobj[0] != null)
                        {
                            obj2 = ((PdfAppearance) (obj1)).getInternalBuffer();
                            ((ByteBuffer) (obj2)).append((new PdfName((String)aobj[0])).getBytes()).append(' ').append(((Float)aobj[1]).floatValue()).append(" Tf ");
                            ((PdfAppearance) (obj1)).setColorFill((Color)obj);
                            obj3 = new PdfString(((PdfAppearance) (obj1)).toString());
                            item.getMerged(i).put(PdfName.DA, ((PdfObject) (obj3)));
                            item.getWidget(i).put(PdfName.DA, ((PdfObject) (obj3)));
                            markUsed(item.getWidget(i));
                        }
                    }
                }

            break MISSING_BLOCK_LABEL_1198;
        }
        if(s1.equalsIgnoreCase("textsize"))
        {
            for(i = 0; i < item.size(); i++)
                if(insthit.isHit(i))
                {
                    pdfdictionary = item.getMerged(i);
                    pdfstring = pdfdictionary.getAsString(PdfName.DA);
                    if(pdfstring != null)
                    {
                        aobj = splitDAelements(pdfstring.toUnicodeString());
                        obj1 = new PdfAppearance();
                        if(aobj[0] != null)
                        {
                            obj2 = ((PdfAppearance) (obj1)).getInternalBuffer();
                            ((ByteBuffer) (obj2)).append((new PdfName((String)aobj[0])).getBytes()).append(' ').append(((Float)obj).floatValue()).append(" Tf ");
                            if(aobj[2] != null)
                                ((PdfAppearance) (obj1)).setColorFill((Color)aobj[2]);
                            obj3 = new PdfString(((PdfAppearance) (obj1)).toString());
                            item.getMerged(i).put(PdfName.DA, ((PdfObject) (obj3)));
                            item.getWidget(i).put(PdfName.DA, ((PdfObject) (obj3)));
                            markUsed(item.getWidget(i));
                        }
                    }
                }

            break MISSING_BLOCK_LABEL_1198;
        }
        if(!s1.equalsIgnoreCase("bgcolor") && !s1.equalsIgnoreCase("bordercolor"))
            break MISSING_BLOCK_LABEL_1196;
        pdfname = s1.equalsIgnoreCase("bgcolor") ? PdfName.BG : PdfName.BC;
        j = 0;
_L4:
        if(j >= item.size())
            break MISSING_BLOCK_LABEL_1198;
        if(!insthit.isHit(j))
            break MISSING_BLOCK_LABEL_1190;
        pdfdictionary = item.getMerged(j);
        obj1 = pdfdictionary.getAsDict(PdfName.MK);
        if(obj1 != null) goto _L2; else goto _L1
_L1:
        if(obj == null)
            return true;
        obj1 = new PdfDictionary();
        item.getMerged(j).put(PdfName.MK, ((PdfObject) (obj1)));
        item.getWidget(j).put(PdfName.MK, ((PdfObject) (obj1)));
        markUsed(item.getWidget(j));
          goto _L3
_L2:
        markUsed(((PdfObject) (obj1)));
_L3:
        if(obj == null)
            ((PdfDictionary) (obj1)).remove(pdfname);
        else
            ((PdfDictionary) (obj1)).put(pdfname, PdfFormField.getMKColor((Color)obj));
        j++;
          goto _L4
        return false;
        return true;
    }

    public boolean setFieldProperty(String s, String s1, int i, int ai[])
    {
        if(writer == null)
            throw new RuntimeException("This AcroFields instance is read-only.");
        Item item = (Item)fields.get(s);
        if(item == null)
            return false;
        InstHit insthit = new InstHit(ai);
        if(s1.equalsIgnoreCase("flags"))
        {
            PdfNumber pdfnumber = new PdfNumber(i);
            for(int j1 = 0; j1 < item.size(); j1++)
                if(insthit.isHit(j1))
                {
                    item.getMerged(j1).put(PdfName.F, pdfnumber);
                    item.getWidget(j1).put(PdfName.F, pdfnumber);
                    markUsed(item.getWidget(j1));
                }

        } else
        if(s1.equalsIgnoreCase("setflags"))
        {
            for(int j = 0; j < item.size(); j++)
                if(insthit.isHit(j))
                {
                    PdfNumber pdfnumber2 = item.getWidget(j).getAsNumber(PdfName.F);
                    int l1 = 0;
                    if(pdfnumber2 != null)
                        l1 = pdfnumber2.intValue();
                    pdfnumber2 = new PdfNumber(l1 | i);
                    item.getMerged(j).put(PdfName.F, pdfnumber2);
                    item.getWidget(j).put(PdfName.F, pdfnumber2);
                    markUsed(item.getWidget(j));
                }

        } else
        if(s1.equalsIgnoreCase("clrflags"))
        {
            for(int k = 0; k < item.size(); k++)
                if(insthit.isHit(k))
                {
                    PdfDictionary pdfdictionary = item.getWidget(k);
                    PdfNumber pdfnumber3 = pdfdictionary.getAsNumber(PdfName.F);
                    int i2 = 0;
                    if(pdfnumber3 != null)
                        i2 = pdfnumber3.intValue();
                    pdfnumber3 = new PdfNumber(i2 & ~i);
                    item.getMerged(k).put(PdfName.F, pdfnumber3);
                    pdfdictionary.put(PdfName.F, pdfnumber3);
                    markUsed(pdfdictionary);
                }

        } else
        if(s1.equalsIgnoreCase("fflags"))
        {
            PdfNumber pdfnumber1 = new PdfNumber(i);
            for(int k1 = 0; k1 < item.size(); k1++)
                if(insthit.isHit(k1))
                {
                    item.getMerged(k1).put(PdfName.FF, pdfnumber1);
                    item.getValue(k1).put(PdfName.FF, pdfnumber1);
                    markUsed(item.getValue(k1));
                }

        } else
        if(s1.equalsIgnoreCase("setfflags"))
        {
            for(int l = 0; l < item.size(); l++)
                if(insthit.isHit(l))
                {
                    PdfDictionary pdfdictionary1 = item.getValue(l);
                    PdfNumber pdfnumber4 = pdfdictionary1.getAsNumber(PdfName.FF);
                    int j2 = 0;
                    if(pdfnumber4 != null)
                        j2 = pdfnumber4.intValue();
                    pdfnumber4 = new PdfNumber(j2 | i);
                    item.getMerged(l).put(PdfName.FF, pdfnumber4);
                    pdfdictionary1.put(PdfName.FF, pdfnumber4);
                    markUsed(pdfdictionary1);
                }

        } else
        if(s1.equalsIgnoreCase("clrfflags"))
        {
            for(int i1 = 0; i1 < item.size(); i1++)
                if(insthit.isHit(i1))
                {
                    PdfDictionary pdfdictionary2 = item.getValue(i1);
                    PdfNumber pdfnumber5 = pdfdictionary2.getAsNumber(PdfName.FF);
                    int k2 = 0;
                    if(pdfnumber5 != null)
                        k2 = pdfnumber5.intValue();
                    pdfnumber5 = new PdfNumber(k2 & ~i);
                    item.getMerged(i1).put(PdfName.FF, pdfnumber5);
                    pdfdictionary2.put(PdfName.FF, pdfnumber5);
                    markUsed(pdfdictionary2);
                }

        } else
        {
            return false;
        }
        return true;
    }

    public void mergeXfaData(Node node)
        throws IOException, DocumentException
    {
        XfaForm.Xml2SomDatasets xml2somdatasets = new XfaForm.Xml2SomDatasets(node);
        String s;
        String s1;
        for(Iterator iterator = xml2somdatasets.getOrder().iterator(); iterator.hasNext(); setField(s, s1))
        {
            s = (String)iterator.next();
            s1 = XfaForm.getNodeText((Node)xml2somdatasets.getName2Node().get(s));
        }

    }

    public void setFields(FdfReader fdfreader)
        throws IOException, DocumentException
    {
        HashMap hashmap = fdfreader.getFields();
        Iterator iterator = hashmap.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s = (String)iterator.next();
            String s1 = fdfreader.getFieldValue(s);
            if(s1 != null)
                setField(s, s1);
        } while(true);
    }

    public void setFields(XfdfReader xfdfreader)
        throws IOException, DocumentException
    {
        HashMap hashmap = xfdfreader.getFields();
        Iterator iterator = hashmap.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String s = (String)iterator.next();
            String s1 = xfdfreader.getFieldValue(s);
            if(s1 != null)
                setField(s, s1);
            java.util.List list = xfdfreader.getListValues(s);
            if(list != null)
                setListSelection(s1, (String[])list.toArray(new String[list.size()]));
        } while(true);
    }

    public boolean regenerateField(String s)
        throws IOException, DocumentException
    {
        String s1 = getField(s);
        return setField(s, s1, s1);
    }

    public boolean setField(String s, String s1)
        throws IOException, DocumentException
    {
        return setField(s, s1, null);
    }

    public boolean setField(String s, String s1, String s2)
        throws IOException, DocumentException
    {
        if(writer == null)
            throw new DocumentException("This AcroFields instance is read-only.");
        if(xfa.isXfaPresent())
        {
            s = xfa.findFieldName(s, this);
            if(s == null)
                return false;
            String s3 = XfaForm.Xml2Som.getShortName(s);
            Node node = xfa.findDatasetsNode(s3);
            if(node == null)
                node = xfa.getDatasetsSom().insertNode(xfa.getDatasetsNode(), s3);
            xfa.setNodeText(node, s1);
        }
        Item item = (Item)fields.get(s);
        if(item == null)
            return false;
        PdfDictionary pdfdictionary = item.getMerged(0);
        PdfName pdfname = pdfdictionary.getAsName(PdfName.FT);
        if(PdfName.TX.equals(pdfname))
        {
            PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.MAXLEN);
            int i = 0;
            if(pdfnumber != null)
                i = pdfnumber.intValue();
            if(i > 0)
                s1 = s1.substring(0, Math.min(i, s1.length()));
        }
        if(s2 == null)
            s2 = s1;
        if(PdfName.TX.equals(pdfname) || PdfName.CH.equals(pdfname))
        {
            PdfString pdfstring = new PdfString(s1, "UnicodeBig");
            for(int j = 0; j < item.size(); j++)
            {
                PdfDictionary pdfdictionary3 = item.getValue(j);
                pdfdictionary3.put(PdfName.V, pdfstring);
                pdfdictionary3.remove(PdfName.I);
                markUsed(pdfdictionary3);
                PdfDictionary pdfdictionary1 = item.getMerged(j);
                pdfdictionary1.remove(PdfName.I);
                pdfdictionary1.put(PdfName.V, pdfstring);
                PdfDictionary pdfdictionary4 = item.getWidget(j);
                if(generateAppearances)
                {
                    PdfAppearance pdfappearance = getAppearance(pdfdictionary1, s2, s);
                    if(PdfName.CH.equals(pdfname))
                    {
                        PdfNumber pdfnumber2 = new PdfNumber(topFirst);
                        pdfdictionary4.put(PdfName.TI, pdfnumber2);
                        pdfdictionary1.put(PdfName.TI, pdfnumber2);
                    }
                    PdfDictionary pdfdictionary5 = pdfdictionary4.getAsDict(PdfName.AP);
                    if(pdfdictionary5 == null)
                    {
                        pdfdictionary5 = new PdfDictionary();
                        pdfdictionary4.put(PdfName.AP, pdfdictionary5);
                        pdfdictionary1.put(PdfName.AP, pdfdictionary5);
                    }
                    pdfdictionary5.put(PdfName.N, pdfappearance.getIndirectReference());
                    writer.releaseTemplate(pdfappearance);
                } else
                {
                    pdfdictionary4.remove(PdfName.AP);
                    pdfdictionary1.remove(PdfName.AP);
                }
                markUsed(pdfdictionary4);
            }

            return true;
        }
        if(PdfName.BTN.equals(pdfname))
        {
            PdfNumber pdfnumber1 = item.getMerged(0).getAsNumber(PdfName.FF);
            int k = 0;
            if(pdfnumber1 != null)
                k = pdfnumber1.intValue();
            if((k & 0x10000) != 0)
            {
                Image image;
                try
                {
                    image = Image.getInstance(Base64.decode(s1));
                }
                catch(Exception exception)
                {
                    return false;
                }
                PushbuttonField pushbuttonfield = getNewPushbuttonFromField(s);
                pushbuttonfield.setImage(image);
                replacePushbuttonField(s, pushbuttonfield.getField());
                return true;
            }
            PdfName pdfname1 = new PdfName(s1);
            ArrayList arraylist = new ArrayList();
            PdfArray pdfarray = item.getValue(0).getAsArray(PdfName.OPT);
            if(pdfarray != null)
            {
                for(int l = 0; l < pdfarray.size(); l++)
                {
                    PdfString pdfstring1 = pdfarray.getAsString(l);
                    if(pdfstring1 != null)
                        arraylist.add(pdfstring1.toUnicodeString());
                    else
                        arraylist.add(null);
                }

            }
            int i1 = arraylist.indexOf(s1);
            PdfName pdfname2 = null;
            PdfName pdfname3;
            if(i1 >= 0)
                pdfname3 = pdfname2 = new PdfName(String.valueOf(i1));
            else
                pdfname3 = pdfname1;
            for(int j1 = 0; j1 < item.size(); j1++)
            {
                PdfDictionary pdfdictionary2 = item.getMerged(j1);
                PdfDictionary pdfdictionary6 = item.getWidget(j1);
                PdfDictionary pdfdictionary7 = item.getValue(j1);
                markUsed(item.getValue(j1));
                if(pdfname2 != null)
                {
                    PdfString pdfstring2 = new PdfString(s1, "UnicodeBig");
                    pdfdictionary7.put(PdfName.V, pdfstring2);
                    pdfdictionary2.put(PdfName.V, pdfstring2);
                } else
                {
                    pdfdictionary7.put(PdfName.V, pdfname1);
                    pdfdictionary2.put(PdfName.V, pdfname1);
                }
                markUsed(pdfdictionary6);
                if(isInAP(pdfdictionary6, pdfname3))
                {
                    pdfdictionary2.put(PdfName.AS, pdfname3);
                    pdfdictionary6.put(PdfName.AS, pdfname3);
                } else
                {
                    pdfdictionary2.put(PdfName.AS, PdfName.Off);
                    pdfdictionary6.put(PdfName.AS, PdfName.Off);
                }
            }

            return true;
        } else
        {
            return false;
        }
    }

    public boolean setListSelection(String s, String as[])
        throws IOException, DocumentException
    {
        Item item = getFieldItem(s);
        if(item == null)
            return false;
        PdfName pdfname = item.getMerged(0).getAsName(PdfName.FT);
        if(!PdfName.CH.equals(pdfname))
            return false;
        String as1[] = getListOptionExport(s);
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < as.length; i++)
        {
            for(int j = 0; j < as1.length; j++)
                if(as1[j].equals(as[i]))
                    pdfarray.add(new PdfNumber(j));

        }

        item.writeToAll(PdfName.I, pdfarray, 5);
        item.writeToAll(PdfName.V, null, 5);
        item.writeToAll(PdfName.AP, null, 3);
        item.markUsed(this, 6);
        return true;
    }

    boolean isInAP(PdfDictionary pdfdictionary, PdfName pdfname)
    {
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.AP);
        if(pdfdictionary1 == null)
        {
            return false;
        } else
        {
            PdfDictionary pdfdictionary2 = pdfdictionary1.getAsDict(PdfName.N);
            return pdfdictionary2 != null && pdfdictionary2.get(pdfname) != null;
        }
    }

    public HashMap getFields()
    {
        return fields;
    }

    public Item getFieldItem(String s)
    {
        if(xfa.isXfaPresent())
        {
            s = xfa.findFieldName(s, this);
            if(s == null)
                return null;
        }
        return (Item)fields.get(s);
    }

    public String getTranslatedFieldName(String s)
    {
        if(xfa.isXfaPresent())
        {
            String s1 = xfa.findFieldName(s, this);
            if(s1 != null)
                s = s1;
        }
        return s;
    }

    public float[] getFieldPositions(String s)
    {
        Item item;
        float af[];
        int i;
        int j;
        item = getFieldItem(s);
        if(item == null)
            return null;
        af = new float[item.size() * 5];
        i = 0;
        j = 0;
_L3:
        if(j >= item.size()) goto _L2; else goto _L1
_L1:
        PdfDictionary pdfdictionary = item.getWidget(j);
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.RECT);
        if(pdfarray == null)
            continue; /* Loop/switch isn't completed */
        try
        {
            Rectangle rectangle = PdfReader.getNormalizedRectangle(pdfarray);
            int k = item.getPage(j).intValue();
            int l = reader.getPageRotation(k);
            af[i++] = k;
            if(l != 0)
            {
                Rectangle rectangle1 = reader.getPageSize(k);
                switch(l)
                {
                case 270: 
                    rectangle = new Rectangle(rectangle1.getTop() - rectangle.getBottom(), rectangle.getLeft(), rectangle1.getTop() - rectangle.getTop(), rectangle.getRight());
                    break;

                case 180: 
                    rectangle = new Rectangle(rectangle1.getRight() - rectangle.getLeft(), rectangle1.getTop() - rectangle.getBottom(), rectangle1.getRight() - rectangle.getRight(), rectangle1.getTop() - rectangle.getTop());
                    break;

                case 90: // 'Z'
                    rectangle = new Rectangle(rectangle.getBottom(), rectangle1.getRight() - rectangle.getLeft(), rectangle.getTop(), rectangle1.getRight() - rectangle.getRight());
                    break;
                }
                rectangle.normalize();
            }
            af[i++] = rectangle.getLeft();
            af[i++] = rectangle.getBottom();
            af[i++] = rectangle.getRight();
            af[i++] = rectangle.getTop();
        }
        catch(Exception exception) { }
        j++;
          goto _L3
_L2:
        if(i < af.length)
        {
            float af1[] = new float[i];
            System.arraycopy(af, 0, af1, 0, i);
            return af1;
        } else
        {
            return af;
        }
    }

    private int removeRefFromArray(PdfArray pdfarray, PdfObject pdfobject)
    {
        if(pdfobject == null || !pdfobject.isIndirect())
            return pdfarray.size();
        PdfIndirectReference pdfindirectreference = (PdfIndirectReference)pdfobject;
        for(int i = 0; i < pdfarray.size(); i++)
        {
            PdfObject pdfobject1 = pdfarray.getPdfObject(i);
            if(pdfobject1.isIndirect() && ((PdfIndirectReference)pdfobject1).getNumber() == pdfindirectreference.getNumber())
                pdfarray.remove(i--);
        }

        return pdfarray.size();
    }

    public boolean removeFieldsFromPage(int i)
    {
        if(i < 1)
            return false;
        String as[] = new String[fields.size()];
        fields.keySet().toArray(as);
        boolean flag = false;
        for(int j = 0; j < as.length; j++)
        {
            boolean flag1 = removeField(as[j], i);
            flag = flag || flag1;
        }

        return flag;
    }

    public boolean removeField(String s, int i)
    {
        Item item = getFieldItem(s);
        if(item == null)
            return false;
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObject(reader.getCatalog().get(PdfName.ACROFORM), reader.getCatalog());
        if(pdfdictionary == null)
            return false;
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.FIELDS);
        if(pdfarray == null)
            return false;
        for(int j = 0; j < item.size(); j++)
        {
            int k = item.getPage(j).intValue();
            if(i != -1 && i != k)
                continue;
            PdfIndirectReference pdfindirectreference = item.getWidgetRef(j);
            PdfDictionary pdfdictionary1 = item.getWidget(j);
            PdfDictionary pdfdictionary2 = reader.getPageN(k);
            PdfArray pdfarray1 = pdfdictionary2.getAsArray(PdfName.ANNOTS);
            if(pdfarray1 != null)
                if(removeRefFromArray(pdfarray1, pdfindirectreference) == 0)
                {
                    pdfdictionary2.remove(PdfName.ANNOTS);
                    markUsed(pdfdictionary2);
                } else
                {
                    markUsed(pdfarray1);
                }
            PdfReader.killIndirect(pdfindirectreference);
            PdfIndirectReference pdfindirectreference1 = pdfindirectreference;
            do
            {
                if((pdfindirectreference = pdfdictionary1.getAsIndirectObject(PdfName.PARENT)) == null)
                    break;
                pdfdictionary1 = pdfdictionary1.getAsDict(PdfName.PARENT);
                PdfArray pdfarray2 = pdfdictionary1.getAsArray(PdfName.KIDS);
                if(removeRefFromArray(pdfarray2, pdfindirectreference1) != 0)
                    break;
                pdfindirectreference1 = pdfindirectreference;
                PdfReader.killIndirect(pdfindirectreference);
            } while(true);
            if(pdfindirectreference == null)
            {
                removeRefFromArray(pdfarray, pdfindirectreference1);
                markUsed(pdfarray);
            }
            if(i != -1)
            {
                item.remove(j);
                j--;
            }
        }

        if(i == -1 || item.size() == 0)
            fields.remove(s);
        return true;
    }

    public boolean removeField(String s)
    {
        return removeField(s, -1);
    }

    public boolean isGenerateAppearances()
    {
        return generateAppearances;
    }

    public void setGenerateAppearances(boolean flag)
    {
        generateAppearances = flag;
        PdfDictionary pdfdictionary = reader.getCatalog().getAsDict(PdfName.ACROFORM);
        if(flag)
            pdfdictionary.remove(PdfName.NEEDAPPEARANCES);
        else
            pdfdictionary.put(PdfName.NEEDAPPEARANCES, PdfBoolean.PDFTRUE);
    }

    public ArrayList getSignatureNames()
    {
        if(sigNames != null)
            return new ArrayList(sigNames.keySet());
        sigNames = new HashMap();
        ArrayList arraylist = new ArrayList();
        Iterator iterator = fields.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Item item = (Item)entry.getValue();
            PdfDictionary pdfdictionary = item.getMerged(0);
            if(PdfName.SIG.equals(pdfdictionary.get(PdfName.FT)))
            {
                PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.V);
                if(pdfdictionary1 != null)
                {
                    PdfString pdfstring = pdfdictionary1.getAsString(PdfName.CONTENTS);
                    if(pdfstring != null)
                    {
                        PdfArray pdfarray = pdfdictionary1.getAsArray(PdfName.BYTERANGE);
                        if(pdfarray != null)
                        {
                            int j = pdfarray.size();
                            if(j >= 2)
                            {
                                int k = pdfarray.getAsNumber(j - 1).intValue() + pdfarray.getAsNumber(j - 2).intValue();
                                arraylist.add(((Object) (new Object[] {
                                    entry.getKey(), new int[] {
                                        k, 0
                                    }
                                })));
                            }
                        }
                    }
                }
            }
        } while(true);
        Collections.sort(arraylist, new SorterComparator());
        if(!arraylist.isEmpty())
        {
            if(((int[])((Object[])arraylist.get(arraylist.size() - 1))[1])[0] == reader.getFileLength())
                totalRevisions = arraylist.size();
            else
                totalRevisions = arraylist.size() + 1;
            for(int i = 0; i < arraylist.size(); i++)
            {
                Object aobj[] = (Object[])arraylist.get(i);
                String s = (String)aobj[0];
                int ai[] = (int[])aobj[1];
                ai[1] = i + 1;
                sigNames.put(s, ai);
            }

        }
        return new ArrayList(sigNames.keySet());
    }

    public ArrayList getBlankSignatureNames()
    {
        getSignatureNames();
        ArrayList arraylist = new ArrayList();
        Iterator iterator = fields.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            Item item = (Item)entry.getValue();
            PdfDictionary pdfdictionary = item.getMerged(0);
            if(PdfName.SIG.equals(pdfdictionary.getAsName(PdfName.FT)) && !sigNames.containsKey(entry.getKey()))
                arraylist.add(entry.getKey());
        } while(true);
        return arraylist;
    }

    public PdfDictionary getSignatureDictionary(String s)
    {
        getSignatureNames();
        s = getTranslatedFieldName(s);
        if(!sigNames.containsKey(s))
        {
            return null;
        } else
        {
            Item item = (Item)fields.get(s);
            PdfDictionary pdfdictionary = item.getMerged(0);
            return pdfdictionary.getAsDict(PdfName.V);
        }
    }

    public boolean signatureCoversWholeDocument(String s)
    {
        getSignatureNames();
        s = getTranslatedFieldName(s);
        if(!sigNames.containsKey(s))
            return false;
        else
            return ((int[])sigNames.get(s))[0] == reader.getFileLength();
    }

    public PdfPKCS7 verifySignature(String s)
    {
        return verifySignature(s, null);
    }

    public PdfPKCS7 verifySignature(String s, String s1)
    {
        PdfDictionary pdfdictionary = getSignatureDictionary(s);
        if(pdfdictionary == null)
            return null;
        try
        {
            PdfName pdfname = pdfdictionary.getAsName(PdfName.SUBFILTER);
            PdfString pdfstring = pdfdictionary.getAsString(PdfName.CONTENTS);
            PdfPKCS7 pdfpkcs7 = null;
            if(pdfname.equals(PdfName.ADBE_X509_RSA_SHA1))
            {
                PdfString pdfstring1 = pdfdictionary.getAsString(PdfName.CERT);
                pdfpkcs7 = new PdfPKCS7(pdfstring.getOriginalBytes(), pdfstring1.getBytes(), s1);
            } else
            {
                pdfpkcs7 = new PdfPKCS7(pdfstring.getOriginalBytes(), s1);
            }
            updateByteRange(pdfpkcs7, pdfdictionary);
            PdfString pdfstring2 = pdfdictionary.getAsString(PdfName.M);
            if(pdfstring2 != null)
                pdfpkcs7.setSignDate(PdfDate.decode(pdfstring2.toString()));
            PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.NAME));
            if(pdfobject != null)
                if(pdfobject.isString())
                    pdfpkcs7.setSignName(((PdfString)pdfobject).toUnicodeString());
                else
                if(pdfobject.isName())
                    pdfpkcs7.setSignName(PdfName.decodeName(pdfobject.toString()));
            pdfstring2 = pdfdictionary.getAsString(PdfName.REASON);
            if(pdfstring2 != null)
                pdfpkcs7.setReason(pdfstring2.toUnicodeString());
            pdfstring2 = pdfdictionary.getAsString(PdfName.LOCATION);
            if(pdfstring2 != null)
                pdfpkcs7.setLocation(pdfstring2.toUnicodeString());
            return pdfpkcs7;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    private void updateByteRange(PdfPKCS7 pdfpkcs7, PdfDictionary pdfdictionary)
    {
        PdfArray pdfarray;
        RandomAccessFileOrArray randomaccessfileorarray;
        pdfarray = pdfdictionary.getAsArray(PdfName.BYTERANGE);
        randomaccessfileorarray = reader.getSafeFile();
        try
        {
            randomaccessfileorarray.reOpen();
            byte abyte0[] = new byte[8192];
label0:
            for(int i = 0; i < pdfarray.size(); i++)
            {
                int j = pdfarray.getAsNumber(i).intValue();
                int k = pdfarray.getAsNumber(++i).intValue();
                randomaccessfileorarray.seek(j);
                do
                {
                    if(k <= 0)
                        continue label0;
                    int l = randomaccessfileorarray.read(abyte0, 0, Math.min(k, abyte0.length));
                    if(l <= 0)
                        continue label0;
                    k -= l;
                    pdfpkcs7.update(abyte0, 0, l);
                } while(true);
            }

        }
        catch(Exception exception1)
        {
            throw new ExceptionConverter(exception1);
        }
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_169;
        Exception exception2;
        exception2;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception3) { }
        throw exception2;
    }

    private void markUsed(PdfObject pdfobject)
    {
        if(!append)
        {
            return;
        } else
        {
            ((PdfStamperImp)writer).markUsed(pdfobject);
            return;
        }
    }

    public int getTotalRevisions()
    {
        getSignatureNames();
        return totalRevisions;
    }

    public int getRevision(String s)
    {
        getSignatureNames();
        s = getTranslatedFieldName(s);
        if(!sigNames.containsKey(s))
            return 0;
        else
            return ((int[])sigNames.get(s))[1];
    }

    public InputStream extractRevision(String s)
        throws IOException
    {
        getSignatureNames();
        s = getTranslatedFieldName(s);
        if(!sigNames.containsKey(s))
        {
            return null;
        } else
        {
            int i = ((int[])sigNames.get(s))[0];
            RandomAccessFileOrArray randomaccessfileorarray = reader.getSafeFile();
            randomaccessfileorarray.reOpen();
            randomaccessfileorarray.seek(0);
            return new RevisionStream(randomaccessfileorarray, i);
        }
    }

    public Map getFieldCache()
    {
        return fieldCache;
    }

    public void setFieldCache(Map map)
    {
        fieldCache = map;
    }

    public void setExtraMargin(float f, float f1)
    {
        extraMarginLeft = f;
        extraMarginTop = f1;
    }

    public void addSubstitutionFont(BaseFont basefont)
    {
        if(substitutionFonts == null)
            substitutionFonts = new ArrayList();
        substitutionFonts.add(basefont);
    }

    public ArrayList getSubstitutionFonts()
    {
        return substitutionFonts;
    }

    public void setSubstitutionFonts(ArrayList arraylist)
    {
        substitutionFonts = arraylist;
    }

    public XfaForm getXfa()
    {
        return xfa;
    }

    public PushbuttonField getNewPushbuttonFromField(String s)
    {
        return getNewPushbuttonFromField(s, 0);
    }

    public PushbuttonField getNewPushbuttonFromField(String s, int i)
    {
        Item item;
        try
        {
            if(getFieldType(s) != 1)
                return null;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        item = getFieldItem(s);
        if(i >= item.size())
            return null;
        int j = i * 5;
        float af[] = getFieldPositions(s);
        Rectangle rectangle = new Rectangle(af[j + 1], af[j + 2], af[j + 3], af[j + 4]);
        PushbuttonField pushbuttonfield = new PushbuttonField(writer, rectangle, null);
        PdfDictionary pdfdictionary = item.getMerged(i);
        decodeGenericDictionary(pdfdictionary, pushbuttonfield);
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.MK);
        if(pdfdictionary1 != null)
        {
            PdfString pdfstring = pdfdictionary1.getAsString(PdfName.CA);
            if(pdfstring != null)
                pushbuttonfield.setText(pdfstring.toUnicodeString());
            PdfNumber pdfnumber = pdfdictionary1.getAsNumber(PdfName.TP);
            if(pdfnumber != null)
                pushbuttonfield.setLayout(pdfnumber.intValue() + 1);
            PdfDictionary pdfdictionary2 = pdfdictionary1.getAsDict(PdfName.IF);
            if(pdfdictionary2 != null)
            {
                PdfName pdfname = pdfdictionary2.getAsName(PdfName.SW);
                if(pdfname != null)
                {
                    byte byte0 = 1;
                    if(pdfname.equals(PdfName.B))
                        byte0 = 3;
                    else
                    if(pdfname.equals(PdfName.S))
                        byte0 = 4;
                    else
                    if(pdfname.equals(PdfName.N))
                        byte0 = 2;
                    pushbuttonfield.setScaleIcon(byte0);
                }
                pdfname = pdfdictionary2.getAsName(PdfName.S);
                if(pdfname != null && pdfname.equals(PdfName.A))
                    pushbuttonfield.setProportionalIcon(false);
                PdfArray pdfarray = pdfdictionary2.getAsArray(PdfName.A);
                if(pdfarray != null && pdfarray.size() == 2)
                {
                    float f = pdfarray.getAsNumber(0).floatValue();
                    float f1 = pdfarray.getAsNumber(1).floatValue();
                    pushbuttonfield.setIconHorizontalAdjustment(f);
                    pushbuttonfield.setIconVerticalAdjustment(f1);
                }
                PdfBoolean pdfboolean = pdfdictionary2.getAsBoolean(PdfName.FB);
                if(pdfboolean != null && pdfboolean.booleanValue())
                    pushbuttonfield.setIconFitToBounds(true);
            }
            PdfObject pdfobject = pdfdictionary1.get(PdfName.I);
            if(pdfobject != null && pdfobject.isIndirect())
                pushbuttonfield.setIconReference((PRIndirectReference)pdfobject);
        }
        return pushbuttonfield;
    }

    public boolean replacePushbuttonField(String s, PdfFormField pdfformfield)
    {
        return replacePushbuttonField(s, pdfformfield, 0);
    }

    public boolean replacePushbuttonField(String s, PdfFormField pdfformfield, int i)
    {
        if(getFieldType(s) != 1)
            return false;
        Item item = getFieldItem(s);
        if(i >= item.size())
            return false;
        PdfDictionary pdfdictionary = item.getMerged(i);
        PdfDictionary pdfdictionary1 = item.getValue(i);
        PdfDictionary pdfdictionary2 = item.getWidget(i);
        for(int j = 0; j < buttonRemove.length; j++)
        {
            pdfdictionary.remove(buttonRemove[j]);
            pdfdictionary1.remove(buttonRemove[j]);
            pdfdictionary2.remove(buttonRemove[j]);
        }

        Iterator iterator = pdfformfield.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            if(!pdfname.equals(PdfName.T) && !pdfname.equals(PdfName.RECT))
            {
                if(pdfname.equals(PdfName.FF))
                    pdfdictionary1.put(pdfname, pdfformfield.get(pdfname));
                else
                    pdfdictionary2.put(pdfname, pdfformfield.get(pdfname));
                pdfdictionary.put(pdfname, pdfformfield.get(pdfname));
            }
        } while(true);
        return true;
    }

    PdfReader reader;
    PdfWriter writer;
    HashMap fields;
    private int topFirst;
    private HashMap sigNames;
    private boolean append;
    public static final int DA_FONT = 0;
    public static final int DA_SIZE = 1;
    public static final int DA_COLOR = 2;
    private HashMap extensionFonts;
    private XfaForm xfa;
    public static final int FIELD_TYPE_NONE = 0;
    public static final int FIELD_TYPE_PUSHBUTTON = 1;
    public static final int FIELD_TYPE_CHECKBOX = 2;
    public static final int FIELD_TYPE_RADIOBUTTON = 3;
    public static final int FIELD_TYPE_TEXT = 4;
    public static final int FIELD_TYPE_LIST = 5;
    public static final int FIELD_TYPE_COMBO = 6;
    public static final int FIELD_TYPE_SIGNATURE = 7;
    private boolean lastWasString;
    private boolean generateAppearances;
    private HashMap localFonts;
    private float extraMarginLeft;
    private float extraMarginTop;
    private ArrayList substitutionFonts;
    private static final HashMap stdFieldFontNames;
    private int totalRevisions;
    private Map fieldCache;
    private static final PdfName buttonRemove[];

    static 
    {
        stdFieldFontNames = new HashMap();
        stdFieldFontNames.put("CoBO", new String[] {
            "Courier-BoldOblique"
        });
        stdFieldFontNames.put("CoBo", new String[] {
            "Courier-Bold"
        });
        stdFieldFontNames.put("CoOb", new String[] {
            "Courier-Oblique"
        });
        stdFieldFontNames.put("Cour", new String[] {
            "Courier"
        });
        stdFieldFontNames.put("HeBO", new String[] {
            "Helvetica-BoldOblique"
        });
        stdFieldFontNames.put("HeBo", new String[] {
            "Helvetica-Bold"
        });
        stdFieldFontNames.put("HeOb", new String[] {
            "Helvetica-Oblique"
        });
        stdFieldFontNames.put("Helv", new String[] {
            "Helvetica"
        });
        stdFieldFontNames.put("Symb", new String[] {
            "Symbol"
        });
        stdFieldFontNames.put("TiBI", new String[] {
            "Times-BoldItalic"
        });
        stdFieldFontNames.put("TiBo", new String[] {
            "Times-Bold"
        });
        stdFieldFontNames.put("TiIt", new String[] {
            "Times-Italic"
        });
        stdFieldFontNames.put("TiRo", new String[] {
            "Times-Roman"
        });
        stdFieldFontNames.put("ZaDb", new String[] {
            "ZapfDingbats"
        });
        stdFieldFontNames.put("HySm", new String[] {
            "HYSMyeongJo-Medium", "UniKS-UCS2-H"
        });
        stdFieldFontNames.put("HyGo", new String[] {
            "HYGoThic-Medium", "UniKS-UCS2-H"
        });
        stdFieldFontNames.put("KaGo", new String[] {
            "HeiseiKakuGo-W5", "UniKS-UCS2-H"
        });
        stdFieldFontNames.put("KaMi", new String[] {
            "HeiseiMin-W3", "UniJIS-UCS2-H"
        });
        stdFieldFontNames.put("MHei", new String[] {
            "MHei-Medium", "UniCNS-UCS2-H"
        });
        stdFieldFontNames.put("MSun", new String[] {
            "MSung-Light", "UniCNS-UCS2-H"
        });
        stdFieldFontNames.put("STSo", new String[] {
            "STSong-Light", "UniGB-UCS2-H"
        });
        buttonRemove = (new PdfName[] {
            PdfName.MK, PdfName.F, PdfName.FF, PdfName.Q, PdfName.BS, PdfName.BORDER
        });
    }

}
