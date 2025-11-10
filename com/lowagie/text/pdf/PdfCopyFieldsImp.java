// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.exceptions.BadPasswordException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfWriter, PdfDocument, PdfDictionary, PdfReader, 
//            IntHashtable, PRIndirectReference, PdfIndirectReference, PdfName, 
//            PdfArray, PdfObject, PdfString, PdfNumber, 
//            AcroFields, PdfIndirectObject, PdfPages, RandomAccessFileOrArray, 
//            PdfFormField

class PdfCopyFieldsImp extends PdfWriter
{

    PdfCopyFieldsImp(OutputStream outputstream)
        throws DocumentException
    {
        this(outputstream, '\0');
    }

    PdfCopyFieldsImp(OutputStream outputstream, char c)
        throws DocumentException
    {
        super(new PdfDocument(), outputstream);
        readers = new ArrayList();
        readers2intrefs = new HashMap();
        pages2intrefs = new HashMap();
        visited = new HashMap();
        fields = new ArrayList();
        fieldTree = new HashMap();
        pageRefs = new ArrayList();
        pageDics = new ArrayList();
        resources = new PdfDictionary();
        closing = false;
        calculationOrder = new ArrayList();
        pdf.addWriter(this);
        if(c != 0)
            super.setPdfVersion(c);
        nd = new Document();
        nd.addDocListener(pdf);
    }

    void addDocument(PdfReader pdfreader, List list)
        throws DocumentException, IOException
    {
        if(!readers2intrefs.containsKey(pdfreader) && pdfreader.isTampered())
            throw new DocumentException("The document was reused.");
        pdfreader = new PdfReader(pdfreader);
        pdfreader.selectPages(list);
        if(pdfreader.getNumberOfPages() == 0)
        {
            return;
        } else
        {
            pdfreader.setTampered(false);
            addDocument(pdfreader);
            return;
        }
    }

    void addDocument(PdfReader pdfreader)
        throws DocumentException, IOException
    {
        if(!pdfreader.isOpenedWithFullPermissions())
            throw new BadPasswordException("PdfReader not opened with owner password");
        openDoc();
        if(readers2intrefs.containsKey(pdfreader))
        {
            pdfreader = new PdfReader(pdfreader);
        } else
        {
            if(pdfreader.isTampered())
                throw new DocumentException("The document was reused.");
            pdfreader.consolidateNamedDestinations();
            pdfreader.setTampered(true);
        }
        pdfreader.shuffleSubsetNames();
        readers2intrefs.put(pdfreader, new IntHashtable());
        readers.add(pdfreader);
        int i = pdfreader.getNumberOfPages();
        IntHashtable inthashtable = new IntHashtable();
        for(int j = 1; j <= i; j++)
        {
            inthashtable.put(pdfreader.getPageOrigRef(j).getNumber(), 1);
            pdfreader.releasePage(j);
        }

        pages2intrefs.put(pdfreader, inthashtable);
        visited.put(pdfreader, new IntHashtable());
        fields.add(pdfreader.getAcroFields());
        updateCalculationOrder(pdfreader);
    }

    private static String getCOName(PdfReader pdfreader, PRIndirectReference prindirectreference)
    {
        String s = "";
        PdfDictionary pdfdictionary;
        for(; prindirectreference != null; prindirectreference = (PRIndirectReference)pdfdictionary.get(PdfName.PARENT))
        {
            PdfObject pdfobject = PdfReader.getPdfObject(prindirectreference);
            if(pdfobject == null || pdfobject.type() != 6)
                break;
            pdfdictionary = (PdfDictionary)pdfobject;
            PdfString pdfstring = pdfdictionary.getAsString(PdfName.T);
            if(pdfstring != null)
                s = pdfstring.toUnicodeString() + "." + s;
        }

        if(s.endsWith("."))
            s = s.substring(0, s.length() - 1);
        return s;
    }

    protected void updateCalculationOrder(PdfReader pdfreader)
    {
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.ACROFORM);
        if(pdfdictionary1 == null)
            return;
        PdfArray pdfarray = pdfdictionary1.getAsArray(PdfName.CO);
        if(pdfarray == null || pdfarray.size() == 0)
            return;
        AcroFields acrofields = pdfreader.getAcroFields();
        for(int i = 0; i < pdfarray.size(); i++)
        {
            PdfObject pdfobject = pdfarray.getPdfObject(i);
            if(pdfobject == null || !pdfobject.isIndirect())
                continue;
            String s = getCOName(pdfreader, (PRIndirectReference)pdfobject);
            if(acrofields.getFieldItem(s) == null)
                continue;
            s = "." + s;
            if(!calculationOrder.contains(s))
                calculationOrder.add(s);
        }

    }

    void propagate(PdfObject pdfobject, PdfIndirectReference pdfindirectreference, boolean flag)
        throws IOException
    {
        if(pdfobject == null)
            return;
        if(pdfobject instanceof PdfIndirectReference)
            return;
label0:
        switch(pdfobject.type())
        {
        case 8: // '\b'
        case 9: // '\t'
        default:
            break;

        case 6: // '\006'
        case 7: // '\007'
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            Iterator iterator = pdfdictionary.getKeys().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PdfName pdfname = (PdfName)iterator.next();
                if(!flag || !pdfname.equals(PdfName.PARENT) && !pdfname.equals(PdfName.KIDS))
                {
                    PdfObject pdfobject2 = pdfdictionary.get(pdfname);
                    if(pdfobject2 != null && pdfobject2.isIndirect())
                    {
                        PRIndirectReference prindirectreference1 = (PRIndirectReference)pdfobject2;
                        if(!setVisited(prindirectreference1) && !isPage(prindirectreference1))
                        {
                            PdfIndirectReference pdfindirectreference2 = getNewReference(prindirectreference1);
                            propagate(PdfReader.getPdfObjectRelease(prindirectreference1), pdfindirectreference2, flag);
                        }
                    } else
                    {
                        propagate(pdfobject2, null, flag);
                    }
                }
            } while(true);
            break;

        case 5: // '\005'
            java.util.ListIterator listiterator = ((PdfArray)pdfobject).listIterator();
            do
            {
                if(!listiterator.hasNext())
                    break label0;
                PdfObject pdfobject1 = (PdfObject)listiterator.next();
                if(pdfobject1 != null && pdfobject1.isIndirect())
                {
                    PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject1;
                    if(!isVisited(prindirectreference) && !isPage(prindirectreference))
                    {
                        PdfIndirectReference pdfindirectreference1 = getNewReference(prindirectreference);
                        propagate(PdfReader.getPdfObjectRelease(prindirectreference), pdfindirectreference1, flag);
                    }
                } else
                {
                    propagate(pdfobject1, null, flag);
                }
            } while(true);

        case 10: // '\n'
            throw new RuntimeException("Reference pointing to reference.");
        }
    }

    private void adjustTabOrder(PdfArray pdfarray, PdfIndirectReference pdfindirectreference, PdfNumber pdfnumber)
    {
        int i = pdfnumber.intValue();
        ArrayList arraylist = (ArrayList)tabOrder.get(pdfarray);
        if(arraylist == null)
        {
            arraylist = new ArrayList();
            int j = pdfarray.size() - 1;
            for(int l = 0; l < j; l++)
                arraylist.add(zero);

            arraylist.add(new Integer(i));
            tabOrder.put(pdfarray, arraylist);
            pdfarray.add(pdfindirectreference);
        } else
        {
            int k = arraylist.size() - 1;
            int i1 = k;
            do
            {
                if(i1 < 0)
                    break;
                if(((Integer)arraylist.get(i1)).intValue() <= i)
                {
                    arraylist.add(i1 + 1, new Integer(i));
                    pdfarray.add(i1 + 1, pdfindirectreference);
                    k = -2;
                    break;
                }
                i1--;
            } while(true);
            if(k != -2)
            {
                arraylist.add(0, new Integer(i));
                pdfarray.add(0, pdfindirectreference);
            }
        }
    }

    protected PdfArray branchForm(HashMap hashmap, PdfIndirectReference pdfindirectreference, String s)
        throws IOException
    {
        PdfArray pdfarray = new PdfArray();
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String s1 = (String)entry.getKey();
            Object obj = entry.getValue();
            PdfIndirectReference pdfindirectreference1 = getPdfIndirectReference();
            PdfDictionary pdfdictionary = new PdfDictionary();
            if(pdfindirectreference != null)
                pdfdictionary.put(PdfName.PARENT, pdfindirectreference);
            pdfdictionary.put(PdfName.T, new PdfString(s1, "UnicodeBig"));
            String s2 = s + "." + s1;
            int i = calculationOrder.indexOf(s2);
            if(i >= 0)
                calculationOrderRefs.set(i, pdfindirectreference1);
            if(obj instanceof HashMap)
            {
                pdfdictionary.put(PdfName.KIDS, branchForm((HashMap)obj, pdfindirectreference1, s2));
                pdfarray.add(pdfindirectreference1);
                addToBody(pdfdictionary, pdfindirectreference1);
            } else
            {
                ArrayList arraylist = (ArrayList)obj;
                pdfdictionary.mergeDifferent((PdfDictionary)arraylist.get(0));
                if(arraylist.size() == 3)
                {
                    pdfdictionary.mergeDifferent((PdfDictionary)arraylist.get(2));
                    int j = ((Integer)arraylist.get(1)).intValue();
                    PdfDictionary pdfdictionary1 = (PdfDictionary)pageDics.get(j - 1);
                    PdfArray pdfarray2 = pdfdictionary1.getAsArray(PdfName.ANNOTS);
                    if(pdfarray2 == null)
                    {
                        pdfarray2 = new PdfArray();
                        pdfdictionary1.put(PdfName.ANNOTS, pdfarray2);
                    }
                    PdfNumber pdfnumber = (PdfNumber)pdfdictionary.get(iTextTag);
                    pdfdictionary.remove(iTextTag);
                    adjustTabOrder(pdfarray2, pdfindirectreference1, pdfnumber);
                } else
                {
                    PdfArray pdfarray1 = new PdfArray();
                    for(int k = 1; k < arraylist.size(); k += 2)
                    {
                        int l = ((Integer)arraylist.get(k)).intValue();
                        PdfDictionary pdfdictionary2 = (PdfDictionary)pageDics.get(l - 1);
                        PdfArray pdfarray3 = pdfdictionary2.getAsArray(PdfName.ANNOTS);
                        if(pdfarray3 == null)
                        {
                            pdfarray3 = new PdfArray();
                            pdfdictionary2.put(PdfName.ANNOTS, pdfarray3);
                        }
                        PdfDictionary pdfdictionary3 = new PdfDictionary();
                        pdfdictionary3.merge((PdfDictionary)arraylist.get(k + 1));
                        pdfdictionary3.put(PdfName.PARENT, pdfindirectreference1);
                        PdfNumber pdfnumber1 = (PdfNumber)pdfdictionary3.get(iTextTag);
                        pdfdictionary3.remove(iTextTag);
                        PdfIndirectReference pdfindirectreference2 = addToBody(pdfdictionary3).getIndirectReference();
                        adjustTabOrder(pdfarray3, pdfindirectreference2, pdfnumber1);
                        pdfarray1.add(pdfindirectreference2);
                        propagate(pdfdictionary3, null, false);
                    }

                    pdfdictionary.put(PdfName.KIDS, pdfarray1);
                }
                pdfarray.add(pdfindirectreference1);
                addToBody(pdfdictionary, pdfindirectreference1);
                propagate(pdfdictionary, null, false);
            }
        }

        return pdfarray;
    }

    protected void createAcroForms()
        throws IOException
    {
        if(fieldTree.isEmpty())
            return;
        form = new PdfDictionary();
        form.put(PdfName.DR, resources);
        propagate(resources, null, false);
        form.put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
        tabOrder = new HashMap();
        calculationOrderRefs = new ArrayList(calculationOrder);
        form.put(PdfName.FIELDS, branchForm(fieldTree, null, ""));
        if(hasSignature)
            form.put(PdfName.SIGFLAGS, new PdfNumber(3));
        PdfArray pdfarray = new PdfArray();
        for(int i = 0; i < calculationOrderRefs.size(); i++)
        {
            Object obj = calculationOrderRefs.get(i);
            if(obj instanceof PdfIndirectReference)
                pdfarray.add((PdfIndirectReference)obj);
        }

        if(pdfarray.size() > 0)
            form.put(PdfName.CO, pdfarray);
    }

    public void close()
    {
        if(closing)
        {
            super.close();
            return;
        }
        closing = true;
        try
        {
            closeIt();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    protected void closeIt()
        throws IOException
    {
        Iterator iterator;
        for(int i = 0; i < readers.size(); i++)
            ((PdfReader)readers.get(i)).removeFields();

        for(int j = 0; j < readers.size(); j++)
        {
            PdfReader pdfreader = (PdfReader)readers.get(j);
            for(int l = 1; l <= pdfreader.getNumberOfPages(); l++)
            {
                pageRefs.add(getNewReference(pdfreader.getPageOrigRef(l)));
                pageDics.add(pdfreader.getPageN(l));
            }

        }

        mergeFields();
        createAcroForms();
        for(int k = 0; k < readers.size(); k++)
        {
            PdfReader pdfreader1 = (PdfReader)readers.get(k);
            for(int i1 = 1; i1 <= pdfreader1.getNumberOfPages(); i1++)
            {
                PdfDictionary pdfdictionary = pdfreader1.getPageN(i1);
                PdfIndirectReference pdfindirectreference = getNewReference(pdfreader1.getPageOrigRef(i1));
                PdfIndirectReference pdfindirectreference1 = root.addPageRef(pdfindirectreference);
                pdfdictionary.put(PdfName.PARENT, pdfindirectreference1);
                propagate(pdfdictionary, pdfindirectreference, false);
            }

        }

        iterator = readers2intrefs.entrySet().iterator();
_L2:
        java.util.Map.Entry entry;
        PdfReader pdfreader2;
        if(!iterator.hasNext())
            break; /* Loop/switch isn't completed */
        entry = (java.util.Map.Entry)iterator.next();
        pdfreader2 = (PdfReader)entry.getKey();
        file = pdfreader2.getSafeFile();
        file.reOpen();
        IntHashtable inthashtable = (IntHashtable)entry.getValue();
        int ai[] = inthashtable.toOrderedKeys();
        for(int j1 = 0; j1 < ai.length; j1++)
        {
            PRIndirectReference prindirectreference = new PRIndirectReference(pdfreader2, ai[j1]);
            addToBody(PdfReader.getPdfObjectRelease(prindirectreference), inthashtable.get(ai[j1]));
        }

        try
        {
            file.close();
            pdfreader2.close();
        }
        catch(Exception exception) { }
        if(true) goto _L2; else goto _L1
        Exception exception1;
        exception1;
        try
        {
            file.close();
            pdfreader2.close();
        }
        catch(Exception exception2) { }
        throw exception1;
_L1:
        pdf.close();
        return;
    }

    void addPageOffsetToField(HashMap hashmap, int i)
    {
        if(i == 0)
            return;
        for(Iterator iterator = hashmap.values().iterator(); iterator.hasNext();)
        {
            AcroFields.Item item = (AcroFields.Item)iterator.next();
            int j = 0;
            while(j < item.size()) 
            {
                int k = item.getPage(j).intValue();
                item.forcePage(j, k + i);
                j++;
            }
        }

    }

    void createWidgets(ArrayList arraylist, AcroFields.Item item)
    {
        for(int i = 0; i < item.size(); i++)
        {
            arraylist.add(item.getPage(i));
            PdfDictionary pdfdictionary = item.getMerged(i);
            PdfObject pdfobject = pdfdictionary.get(PdfName.DR);
            if(pdfobject != null)
                PdfFormField.mergeResources(resources, (PdfDictionary)PdfReader.getPdfObject(pdfobject));
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            Iterator iterator = pdfdictionary.getKeys().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PdfName pdfname = (PdfName)iterator.next();
                if(widgetKeys.containsKey(pdfname))
                    pdfdictionary1.put(pdfname, pdfdictionary.get(pdfname));
            } while(true);
            pdfdictionary1.put(iTextTag, new PdfNumber(item.getTabOrder(i).intValue() + 1));
            arraylist.add(pdfdictionary1);
        }

    }

    void mergeField(String s, AcroFields.Item item)
    {
        HashMap hashmap = fieldTree;
        StringTokenizer stringtokenizer = new StringTokenizer(s, ".");
        if(!stringtokenizer.hasMoreTokens())
            return;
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
                return;
        } while(true);
        if(obj instanceof HashMap)
            return;
        PdfDictionary pdfdictionary = item.getMerged(0);
        if(obj == null)
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            if(PdfName.SIG.equals(pdfdictionary.get(PdfName.FT)))
                hasSignature = true;
            Object obj1 = pdfdictionary.getKeys().iterator();
            do
            {
                if(!((Iterator) (obj1)).hasNext())
                    break;
                PdfName pdfname = (PdfName)((Iterator) (obj1)).next();
                if(fieldKeys.containsKey(pdfname))
                    pdfdictionary1.put(pdfname, pdfdictionary.get(pdfname));
            } while(true);
            obj1 = new ArrayList();
            ((ArrayList) (obj1)).add(pdfdictionary1);
            createWidgets(((ArrayList) (obj1)), item);
            hashmap.put(s1, obj1);
        } else
        {
            ArrayList arraylist = (ArrayList)obj;
            PdfDictionary pdfdictionary2 = (PdfDictionary)arraylist.get(0);
            PdfName pdfname1 = (PdfName)pdfdictionary2.get(PdfName.FT);
            PdfName pdfname2 = (PdfName)pdfdictionary.get(PdfName.FT);
            if(pdfname1 == null || !pdfname1.equals(pdfname2))
                return;
            int i = 0;
            PdfObject pdfobject = pdfdictionary2.get(PdfName.FF);
            if(pdfobject != null && pdfobject.isNumber())
                i = ((PdfNumber)pdfobject).intValue();
            int j = 0;
            PdfObject pdfobject1 = pdfdictionary.get(PdfName.FF);
            if(pdfobject1 != null && pdfobject1.isNumber())
                j = ((PdfNumber)pdfobject1).intValue();
            if(pdfname1.equals(PdfName.BTN))
            {
                if(((i ^ j) & 0x10000) != 0)
                    return;
                if((i & 0x10000) == 0 && ((i ^ j) & 0x8000) != 0)
                    return;
            } else
            if(pdfname1.equals(PdfName.CH) && ((i ^ j) & 0x20000) != 0)
                return;
            createWidgets(arraylist, item);
        }
    }

    void mergeWithMaster(HashMap hashmap)
    {
        java.util.Map.Entry entry;
        String s;
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext(); mergeField(s, (AcroFields.Item)entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            s = (String)entry.getKey();
        }

    }

    void mergeFields()
    {
        int i = 0;
        for(int j = 0; j < fields.size(); j++)
        {
            HashMap hashmap = ((AcroFields)fields.get(j)).getFields();
            addPageOffsetToField(hashmap, i);
            mergeWithMaster(hashmap);
            i += ((PdfReader)readers.get(j)).getNumberOfPages();
        }

    }

    public PdfIndirectReference getPageReference(int i)
    {
        return (PdfIndirectReference)pageRefs.get(i - 1);
    }

    protected PdfDictionary getCatalog(PdfIndirectReference pdfindirectreference)
    {
        try
        {
            PdfDocument.PdfCatalog pdfcatalog = pdf.getCatalog(pdfindirectreference);
            if(form != null)
            {
                PdfIndirectReference pdfindirectreference1 = addToBody(form).getIndirectReference();
                pdfcatalog.put(PdfName.ACROFORM, pdfindirectreference1);
            }
            return pdfcatalog;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected PdfIndirectReference getNewReference(PRIndirectReference prindirectreference)
    {
        return new PdfIndirectReference(0, getNewObjectNumber(prindirectreference.getReader(), prindirectreference.getNumber(), 0));
    }

    protected int getNewObjectNumber(PdfReader pdfreader, int i, int j)
    {
        IntHashtable inthashtable = (IntHashtable)readers2intrefs.get(pdfreader);
        int k = inthashtable.get(i);
        if(k == 0)
        {
            k = getIndirectReferenceNumber();
            inthashtable.put(i, k);
        }
        return k;
    }

    protected boolean setVisited(PRIndirectReference prindirectreference)
    {
        IntHashtable inthashtable = (IntHashtable)visited.get(prindirectreference.getReader());
        if(inthashtable != null)
            return inthashtable.put(prindirectreference.getNumber(), 1) != 0;
        else
            return false;
    }

    protected boolean isVisited(PRIndirectReference prindirectreference)
    {
        IntHashtable inthashtable = (IntHashtable)visited.get(prindirectreference.getReader());
        if(inthashtable != null)
            return inthashtable.containsKey(prindirectreference.getNumber());
        else
            return false;
    }

    protected boolean isVisited(PdfReader pdfreader, int i, int j)
    {
        IntHashtable inthashtable = (IntHashtable)readers2intrefs.get(pdfreader);
        return inthashtable.containsKey(i);
    }

    protected boolean isPage(PRIndirectReference prindirectreference)
    {
        IntHashtable inthashtable = (IntHashtable)pages2intrefs.get(prindirectreference.getReader());
        if(inthashtable != null)
            return inthashtable.containsKey(prindirectreference.getNumber());
        else
            return false;
    }

    RandomAccessFileOrArray getReaderFile(PdfReader pdfreader)
    {
        return file;
    }

    public void openDoc()
    {
        if(!nd.isOpen())
            nd.open();
    }

    private static final PdfName iTextTag = new PdfName("_iTextTag_");
    private static final Integer zero = new Integer(0);
    ArrayList readers;
    HashMap readers2intrefs;
    HashMap pages2intrefs;
    HashMap visited;
    ArrayList fields;
    RandomAccessFileOrArray file;
    HashMap fieldTree;
    ArrayList pageRefs;
    ArrayList pageDics;
    PdfDictionary resources;
    PdfDictionary form;
    boolean closing;
    Document nd;
    private HashMap tabOrder;
    private ArrayList calculationOrder;
    private ArrayList calculationOrderRefs;
    private boolean hasSignature;
    protected static final HashMap widgetKeys;
    protected static final HashMap fieldKeys;

    static 
    {
        widgetKeys = new HashMap();
        fieldKeys = new HashMap();
        Integer integer = new Integer(1);
        widgetKeys.put(PdfName.SUBTYPE, integer);
        widgetKeys.put(PdfName.CONTENTS, integer);
        widgetKeys.put(PdfName.RECT, integer);
        widgetKeys.put(PdfName.NM, integer);
        widgetKeys.put(PdfName.M, integer);
        widgetKeys.put(PdfName.F, integer);
        widgetKeys.put(PdfName.BS, integer);
        widgetKeys.put(PdfName.BORDER, integer);
        widgetKeys.put(PdfName.AP, integer);
        widgetKeys.put(PdfName.AS, integer);
        widgetKeys.put(PdfName.C, integer);
        widgetKeys.put(PdfName.A, integer);
        widgetKeys.put(PdfName.STRUCTPARENT, integer);
        widgetKeys.put(PdfName.OC, integer);
        widgetKeys.put(PdfName.H, integer);
        widgetKeys.put(PdfName.MK, integer);
        widgetKeys.put(PdfName.DA, integer);
        widgetKeys.put(PdfName.Q, integer);
        fieldKeys.put(PdfName.AA, integer);
        fieldKeys.put(PdfName.FT, integer);
        fieldKeys.put(PdfName.TU, integer);
        fieldKeys.put(PdfName.TM, integer);
        fieldKeys.put(PdfName.FF, integer);
        fieldKeys.put(PdfName.V, integer);
        fieldKeys.put(PdfName.DV, integer);
        fieldKeys.put(PdfName.DS, integer);
        fieldKeys.put(PdfName.RV, integer);
        fieldKeys.put(PdfName.OPT, integer);
        fieldKeys.put(PdfName.MAXLEN, integer);
        fieldKeys.put(PdfName.TI, integer);
        fieldKeys.put(PdfName.I, integer);
        fieldKeys.put(PdfName.LOCK, integer);
        fieldKeys.put(PdfName.SV, integer);
    }
}
