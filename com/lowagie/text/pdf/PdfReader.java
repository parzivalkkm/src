// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.exceptions.*;
import com.lowagie.text.pdf.interfaces.PdfViewerPreferences;
import com.lowagie.text.pdf.internal.PdfViewerPreferencesImp;
import java.io.*;
import java.net.URL;
import java.security.Key;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.util.*;
import java.util.zip.InflaterInputStream;
import org.bouncycastle.cms.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PRTokeniser, RandomAccessFileOrArray, PdfEncryption, PdfObject, 
//            PdfDictionary, PRIndirectReference, PdfReaderInstance, PRAcroForm, 
//            PdfArray, PdfName, PdfString, PdfNumber, 
//            PdfIndirectReference, PdfNull, PdfBoolean, PRStream, 
//            IntHashtable, PdfLiteral, LZWDecoder, AcroFields, 
//            PdfEncodings, BaseFont, PdfNameTree, PdfAnnotation, 
//            SequenceList, PdfWriter

public class PdfReader
    implements PdfViewerPreferences
{
    static class PageRefs
    {

        int size()
        {
            if(refsn != null)
                return refsn.size();
            else
                return sizep;
        }

        void readPages()
            throws IOException
        {
            if(refsn != null)
            {
                return;
            } else
            {
                refsp = null;
                refsn = new ArrayList();
                pageInh = new ArrayList();
                iteratePages((PRIndirectReference)reader.catalog.get(PdfName.PAGES));
                pageInh = null;
                reader.rootPages.put(PdfName.COUNT, new PdfNumber(refsn.size()));
                return;
            }
        }

        void reReadPages()
            throws IOException
        {
            refsn = null;
            readPages();
        }

        public PdfDictionary getPageN(int i)
        {
            PRIndirectReference prindirectreference = getPageOrigRef(i);
            return (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
        }

        public PdfDictionary getPageNRelease(int i)
        {
            PdfDictionary pdfdictionary = getPageN(i);
            releasePage(i);
            return pdfdictionary;
        }

        public PRIndirectReference getPageOrigRefRelease(int i)
        {
            PRIndirectReference prindirectreference = getPageOrigRef(i);
            releasePage(i);
            return prindirectreference;
        }

        public PRIndirectReference getPageOrigRef(int i)
        {
            int j;
            try
            {
                if(--i < 0 || i >= size())
                    return null;
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            if(refsn != null)
                return (PRIndirectReference)refsn.get(i);
            j = refsp.get(i);
            if(j == 0)
            {
                PRIndirectReference prindirectreference = getSinglePage(i);
                if(reader.lastXrefPartial == -1)
                    lastPageRead = -1;
                else
                    lastPageRead = i;
                reader.lastXrefPartial = -1;
                refsp.put(i, prindirectreference.getNumber());
                if(keepPages)
                    lastPageRead = -1;
                return prindirectreference;
            }
            if(lastPageRead != i)
                lastPageRead = -1;
            if(keepPages)
                lastPageRead = -1;
            return new PRIndirectReference(reader, j);
        }

        void keepPages()
        {
            if(refsp == null || keepPages)
            {
                return;
            } else
            {
                keepPages = true;
                refsp.clear();
                return;
            }
        }

        public void releasePage(int i)
        {
            if(refsp == null)
                return;
            if(--i < 0 || i >= size())
                return;
            if(i != lastPageRead)
            {
                return;
            } else
            {
                lastPageRead = -1;
                reader.lastXrefPartial = refsp.get(i);
                reader.releaseLastXrefPartial();
                refsp.remove(i);
                return;
            }
        }

        public void resetReleasePage()
        {
            if(refsp == null)
            {
                return;
            } else
            {
                lastPageRead = -1;
                return;
            }
        }

        void insertPage(int i, PRIndirectReference prindirectreference)
        {
            i--;
            if(refsn != null)
            {
                if(i >= refsn.size())
                    refsn.add(prindirectreference);
                else
                    refsn.add(i, prindirectreference);
            } else
            {
                sizep++;
                lastPageRead = -1;
                if(i >= size())
                {
                    refsp.put(size(), prindirectreference.getNumber());
                } else
                {
                    IntHashtable inthashtable = new IntHashtable((refsp.size() + 1) * 2);
                    IntHashtable.Entry entry;
                    int j;
                    for(Iterator iterator = refsp.getEntryIterator(); iterator.hasNext(); inthashtable.put(j < i ? j : j + 1, entry.getValue()))
                    {
                        entry = (IntHashtable.Entry)iterator.next();
                        j = entry.getKey();
                    }

                    inthashtable.put(i, prindirectreference.getNumber());
                    refsp = inthashtable;
                }
            }
        }

        private void pushPageAttributes(PdfDictionary pdfdictionary)
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            if(!pageInh.isEmpty())
                pdfdictionary1.putAll((PdfDictionary)pageInh.get(pageInh.size() - 1));
            for(int i = 0; i < PdfReader.pageInhCandidates.length; i++)
            {
                PdfObject pdfobject = pdfdictionary.get(PdfReader.pageInhCandidates[i]);
                if(pdfobject != null)
                    pdfdictionary1.put(PdfReader.pageInhCandidates[i], pdfobject);
            }

            pageInh.add(pdfdictionary1);
        }

        private void popPageAttributes()
        {
            pageInh.remove(pageInh.size() - 1);
        }

        private void iteratePages(PRIndirectReference prindirectreference)
            throws IOException
        {
            PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.KIDS);
            if(pdfarray == null)
            {
                pdfdictionary.put(PdfName.TYPE, PdfName.PAGE);
                PdfDictionary pdfdictionary1 = (PdfDictionary)pageInh.get(pageInh.size() - 1);
                Iterator iterator = pdfdictionary1.getKeys().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    PdfName pdfname = (PdfName)iterator.next();
                    if(pdfdictionary.get(pdfname) == null)
                        pdfdictionary.put(pdfname, pdfdictionary1.get(pdfname));
                } while(true);
                if(pdfdictionary.get(PdfName.MEDIABOX) == null)
                {
                    PdfArray pdfarray1 = new PdfArray(new float[] {
                        0.0F, 0.0F, PageSize.LETTER.getRight(), PageSize.LETTER.getTop()
                    });
                    pdfdictionary.put(PdfName.MEDIABOX, pdfarray1);
                }
                refsn.add(prindirectreference);
            } else
            {
                pdfdictionary.put(PdfName.TYPE, PdfName.PAGES);
                pushPageAttributes(pdfdictionary);
                int i = 0;
                do
                {
                    if(i >= pdfarray.size())
                        break;
                    PdfObject pdfobject = pdfarray.getPdfObject(i);
                    if(!pdfobject.isIndirect())
                    {
                        for(; i < pdfarray.size(); pdfarray.remove(i));
                        break;
                    }
                    iteratePages((PRIndirectReference)pdfobject);
                    i++;
                } while(true);
                popPageAttributes();
            }
        }

        protected PRIndirectReference getSinglePage(int i)
        {
            PdfDictionary pdfdictionary;
            PdfDictionary pdfdictionary1;
            int j;
            pdfdictionary = new PdfDictionary();
            pdfdictionary1 = reader.rootPages;
            j = 0;
_L2:
            for(int k = 0; k < PdfReader.pageInhCandidates.length; k++)
            {
                PdfObject pdfobject = pdfdictionary1.get(PdfReader.pageInhCandidates[k]);
                if(pdfobject != null)
                    pdfdictionary.put(PdfReader.pageInhCandidates[k], pdfobject);
            }

            PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.KIDS));
            java.util.ListIterator listiterator = pdfarray.listIterator();
            do
            {
                int i1;
                if(listiterator.hasNext())
                {
label0:
                    {
                        PRIndirectReference prindirectreference = (PRIndirectReference)listiterator.next();
                        PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
                        int l = reader.lastXrefPartial;
                        PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.COUNT));
                        reader.lastXrefPartial = l;
                        i1 = 1;
                        if(pdfobject1 != null && pdfobject1.type() == 2)
                            i1 = ((PdfNumber)pdfobject1).intValue();
                        if(i >= j + i1)
                            break label0;
                        if(pdfobject1 == null)
                        {
                            pdfdictionary2.mergeDifferent(pdfdictionary);
                            return prindirectreference;
                        }
                        reader.releaseLastXrefPartial();
                        pdfdictionary1 = pdfdictionary2;
                    }
                }
                if(true)
                    continue;
                reader.releaseLastXrefPartial();
                j += i1;
            } while(true);
            if(true) goto _L2; else goto _L1
_L1:
        }

        private void selectPages(List list)
        {
            IntHashtable inthashtable = new IntHashtable();
            ArrayList arraylist = new ArrayList();
            int i = size();
            Object obj = list.iterator();
            do
            {
                if(!((Iterator) (obj)).hasNext())
                    break;
                Integer integer = (Integer)((Iterator) (obj)).next();
                int k = integer.intValue();
                if(k >= 1 && k <= i && inthashtable.put(k, 1) == 0)
                    arraylist.add(integer);
            } while(true);
            if(reader.partial)
            {
                for(int j = 1; j <= i; j++)
                {
                    getPageOrigRef(j);
                    resetReleasePage();
                }

            }
            j = (PRIndirectReference)reader.catalog.get(PdfName.PAGES);
            PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObject(j);
            ArrayList arraylist1 = new ArrayList(arraylist.size());
            PdfArray pdfarray = new PdfArray();
            for(int l = 0; l < arraylist.size(); l++)
            {
                int i1 = ((Integer)arraylist.get(l)).intValue();
                PRIndirectReference prindirectreference = getPageOrigRef(i1);
                resetReleasePage();
                pdfarray.add(prindirectreference);
                arraylist1.add(prindirectreference);
                getPageN(i1).put(PdfName.PARENT, j);
            }

            AcroFields acrofields = reader.getAcroFields();
            boolean flag = acrofields.getFields().size() > 0;
            for(int j1 = 1; j1 <= i; j1++)
            {
                if(inthashtable.containsKey(j1))
                    continue;
                if(flag)
                    acrofields.removeFieldsFromPage(j1);
                PRIndirectReference prindirectreference1 = getPageOrigRef(j1);
                int k1 = prindirectreference1.getNumber();
                reader.xrefObj.set(k1, null);
                if(reader.partial)
                {
                    reader.xref[k1 * 2] = -1;
                    reader.xref[k1 * 2 + 1] = 0;
                }
            }

            pdfdictionary.put(PdfName.COUNT, new PdfNumber(arraylist.size()));
            pdfdictionary.put(PdfName.KIDS, pdfarray);
            refsp = null;
            refsn = arraylist1;
        }

        private PdfReader reader;
        private IntHashtable refsp;
        private ArrayList refsn;
        private ArrayList pageInh;
        private int lastPageRead;
        private int sizep;
        private boolean keepPages;


        private PageRefs(PdfReader pdfreader)
            throws IOException
        {
            lastPageRead = -1;
            reader = pdfreader;
            if(pdfreader.partial)
            {
                refsp = new IntHashtable();
                PdfNumber pdfnumber = (PdfNumber)PdfReader.getPdfObjectRelease(pdfreader.rootPages.get(PdfName.COUNT));
                sizep = pdfnumber.intValue();
            } else
            {
                readPages();
            }
        }

        PageRefs(PageRefs pagerefs, PdfReader pdfreader)
        {
            lastPageRead = -1;
            reader = pdfreader;
            sizep = pagerefs.sizep;
            if(pagerefs.refsn != null)
            {
                refsn = new ArrayList(pagerefs.refsn);
                for(int i = 0; i < refsn.size(); i++)
                    refsn.set(i, PdfReader.duplicatePdfObject((PdfObject)refsn.get(i), pdfreader));

            } else
            {
                refsp = (IntHashtable)pagerefs.refsp.clone();
            }
        }

    }


    protected boolean isPartial()
    {
        return partial;
    }

    protected PdfReader()
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
    }

    public PdfReader(String s)
        throws IOException
    {
        this(s, null);
    }

    public PdfReader(String s, byte abyte0[])
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        password = abyte0;
        tokens = new PRTokeniser(s);
        readPdf();
    }

    public PdfReader(byte abyte0[])
        throws IOException
    {
        this(abyte0, null);
    }

    public PdfReader(byte abyte0[], byte abyte1[])
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        password = abyte1;
        tokens = new PRTokeniser(abyte0);
        readPdf();
    }

    public PdfReader(String s, Certificate certificate1, Key key, String s1)
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        certificate = certificate1;
        certificateKey = key;
        certificateKeyProvider = s1;
        tokens = new PRTokeniser(s);
        readPdf();
    }

    public PdfReader(URL url)
        throws IOException
    {
        this(url, null);
    }

    public PdfReader(URL url, byte abyte0[])
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        password = abyte0;
        tokens = new PRTokeniser(new RandomAccessFileOrArray(url));
        readPdf();
    }

    public PdfReader(InputStream inputstream, byte abyte0[])
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        password = abyte0;
        tokens = new PRTokeniser(new RandomAccessFileOrArray(inputstream));
        readPdf();
    }

    public PdfReader(InputStream inputstream)
        throws IOException
    {
        this(inputstream, null);
    }

    public PdfReader(RandomAccessFileOrArray randomaccessfileorarray, byte abyte0[])
        throws IOException
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        password = abyte0;
        partial = true;
        tokens = new PRTokeniser(randomaccessfileorarray);
        readPdfPartial();
    }

    public PdfReader(PdfReader pdfreader)
    {
        acroForm = null;
        acroFormParsed = false;
        encrypted = false;
        rebuilt = false;
        tampered = false;
        password = null;
        certificateKey = null;
        certificate = null;
        certificateKeyProvider = null;
        strings = new ArrayList();
        sharedStreams = true;
        consolidateNamedDestinations = false;
        lastXrefPartial = -1;
        viewerPreferences = new PdfViewerPreferencesImp();
        appendable = pdfreader.appendable;
        consolidateNamedDestinations = pdfreader.consolidateNamedDestinations;
        encrypted = pdfreader.encrypted;
        rebuilt = pdfreader.rebuilt;
        sharedStreams = pdfreader.sharedStreams;
        tampered = pdfreader.tampered;
        password = pdfreader.password;
        pdfVersion = pdfreader.pdfVersion;
        eofPos = pdfreader.eofPos;
        freeXref = pdfreader.freeXref;
        lastXref = pdfreader.lastXref;
        tokens = new PRTokeniser(pdfreader.tokens.getSafeFile());
        if(pdfreader.decrypt != null)
            decrypt = new PdfEncryption(pdfreader.decrypt);
        pValue = pdfreader.pValue;
        rValue = pdfreader.rValue;
        xrefObj = new ArrayList(pdfreader.xrefObj);
        for(int i = 0; i < pdfreader.xrefObj.size(); i++)
            xrefObj.set(i, duplicatePdfObject((PdfObject)pdfreader.xrefObj.get(i), this));

        pageRefs = new PageRefs(pdfreader.pageRefs, this);
        trailer = (PdfDictionary)duplicatePdfObject(pdfreader.trailer, this);
        catalog = trailer.getAsDict(PdfName.ROOT);
        rootPages = catalog.getAsDict(PdfName.PAGES);
        fileLength = pdfreader.fileLength;
        partial = pdfreader.partial;
        hybridXref = pdfreader.hybridXref;
        objStmToOffset = pdfreader.objStmToOffset;
        xref = pdfreader.xref;
        cryptoRef = (PRIndirectReference)duplicatePdfObject(pdfreader.cryptoRef, this);
        ownerPasswordUsed = pdfreader.ownerPasswordUsed;
    }

    public RandomAccessFileOrArray getSafeFile()
    {
        return tokens.getSafeFile();
    }

    protected PdfReaderInstance getPdfReaderInstance(PdfWriter pdfwriter)
    {
        return new PdfReaderInstance(this, pdfwriter);
    }

    public int getNumberOfPages()
    {
        return pageRefs.size();
    }

    public PdfDictionary getCatalog()
    {
        return catalog;
    }

    public PRAcroForm getAcroForm()
    {
        if(!acroFormParsed)
        {
            acroFormParsed = true;
            PdfObject pdfobject = catalog.get(PdfName.ACROFORM);
            if(pdfobject != null)
                try
                {
                    acroForm = new PRAcroForm(this);
                    acroForm.readAcroForm((PdfDictionary)getPdfObject(pdfobject));
                }
                catch(Exception exception)
                {
                    acroForm = null;
                }
        }
        return acroForm;
    }

    public int getPageRotation(int i)
    {
        return getPageRotation(pageRefs.getPageNRelease(i));
    }

    int getPageRotation(PdfDictionary pdfdictionary)
    {
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.ROTATE);
        if(pdfnumber == null)
        {
            return 0;
        } else
        {
            int i = pdfnumber.intValue();
            i %= 360;
            return i >= 0 ? i : i + 360;
        }
    }

    public Rectangle getPageSizeWithRotation(int i)
    {
        return getPageSizeWithRotation(pageRefs.getPageNRelease(i));
    }

    public Rectangle getPageSizeWithRotation(PdfDictionary pdfdictionary)
    {
        Rectangle rectangle = getPageSize(pdfdictionary);
        for(int i = getPageRotation(pdfdictionary); i > 0; i -= 90)
            rectangle = rectangle.rotate();

        return rectangle;
    }

    public Rectangle getPageSize(int i)
    {
        return getPageSize(pageRefs.getPageNRelease(i));
    }

    public Rectangle getPageSize(PdfDictionary pdfdictionary)
    {
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.MEDIABOX);
        return getNormalizedRectangle(pdfarray);
    }

    public Rectangle getCropBox(int i)
    {
        PdfDictionary pdfdictionary = pageRefs.getPageNRelease(i);
        PdfArray pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.CROPBOX));
        if(pdfarray == null)
            return getPageSize(pdfdictionary);
        else
            return getNormalizedRectangle(pdfarray);
    }

    public Rectangle getBoxSize(int i, String s)
    {
        PdfDictionary pdfdictionary = pageRefs.getPageNRelease(i);
        PdfArray pdfarray = null;
        if(s.equals("trim"))
            pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.TRIMBOX));
        else
        if(s.equals("art"))
            pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.ARTBOX));
        else
        if(s.equals("bleed"))
            pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.BLEEDBOX));
        else
        if(s.equals("crop"))
            pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.CROPBOX));
        else
        if(s.equals("media"))
            pdfarray = (PdfArray)getPdfObjectRelease(pdfdictionary.get(PdfName.MEDIABOX));
        if(pdfarray == null)
            return null;
        else
            return getNormalizedRectangle(pdfarray);
    }

    public HashMap getInfo()
    {
        HashMap hashmap = new HashMap();
        PdfDictionary pdfdictionary = trailer.getAsDict(PdfName.INFO);
        if(pdfdictionary == null)
            return hashmap;
        Iterator iterator = pdfdictionary.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            PdfObject pdfobject = getPdfObject(pdfdictionary.get(pdfname));
            if(pdfobject != null)
            {
                String s = pdfobject.toString();
                switch(pdfobject.type())
                {
                case 3: // '\003'
                    s = ((PdfString)pdfobject).toUnicodeString();
                    break;

                case 4: // '\004'
                    s = PdfName.decodeName(s);
                    break;
                }
                hashmap.put(PdfName.decodeName(pdfname.toString()), s);
            }
        } while(true);
        return hashmap;
    }

    public static Rectangle getNormalizedRectangle(PdfArray pdfarray)
    {
        float f = ((PdfNumber)getPdfObjectRelease(pdfarray.getPdfObject(0))).floatValue();
        float f1 = ((PdfNumber)getPdfObjectRelease(pdfarray.getPdfObject(1))).floatValue();
        float f2 = ((PdfNumber)getPdfObjectRelease(pdfarray.getPdfObject(2))).floatValue();
        float f3 = ((PdfNumber)getPdfObjectRelease(pdfarray.getPdfObject(3))).floatValue();
        return new Rectangle(Math.min(f, f2), Math.min(f1, f3), Math.max(f, f2), Math.max(f1, f3));
    }

    protected void readPdf()
        throws IOException
    {
        fileLength = tokens.getFile().length();
        pdfVersion = tokens.checkPdfHeader();
        try
        {
            readXref();
        }
        catch(Exception exception)
        {
            try
            {
                rebuilt = true;
                rebuildXref();
                lastXref = -1;
            }
            catch(Exception exception3)
            {
                throw new InvalidPdfException("Rebuild failed: " + exception3.getMessage() + "; Original message: " + exception.getMessage());
            }
        }
        try
        {
            readDocObj();
        }
        catch(Exception exception1)
        {
            if(rebuilt || encryptionError)
                throw new InvalidPdfException(exception1.getMessage());
            rebuilt = true;
            encrypted = false;
            rebuildXref();
            lastXref = -1;
            readDocObj();
        }
        strings.clear();
        readPages();
        eliminateSharedStreams();
        removeUnusedObjects();
        try
        {
            tokens.close();
        }
        catch(Exception exception2) { }
        break MISSING_BLOCK_LABEL_199;
        Exception exception4;
        exception4;
        try
        {
            tokens.close();
        }
        catch(Exception exception5) { }
        throw exception4;
    }

    protected void readPdfPartial()
        throws IOException
    {
        try
        {
            fileLength = tokens.getFile().length();
            pdfVersion = tokens.checkPdfHeader();
            try
            {
                readXref();
            }
            catch(Exception exception)
            {
                try
                {
                    rebuilt = true;
                    rebuildXref();
                    lastXref = -1;
                }
                catch(Exception exception1)
                {
                    throw new InvalidPdfException("Rebuild failed: " + exception1.getMessage() + "; Original message: " + exception.getMessage());
                }
            }
            readDocObjPartial();
            readPages();
        }
        catch(IOException ioexception)
        {
            try
            {
                tokens.close();
            }
            catch(Exception exception2) { }
            throw ioexception;
        }
    }

    private boolean equalsArray(byte abyte0[], byte abyte1[], int i)
    {
        for(int j = 0; j < i; j++)
            if(abyte0[j] != abyte1[j])
                return false;

        return true;
    }

    private void readDecryptedDocObj()
        throws IOException
    {
        if(encrypted)
            return;
        PdfObject pdfobject = trailer.get(PdfName.ENCRYPT);
        if(pdfobject == null || pdfobject.toString().equals("null"))
            return;
        encryptionError = true;
        byte abyte0[] = null;
        encrypted = true;
        PdfDictionary pdfdictionary = (PdfDictionary)getPdfObject(pdfobject);
        PdfArray pdfarray = trailer.getAsArray(PdfName.ID);
        byte abyte1[] = null;
        if(pdfarray != null)
        {
            PdfObject pdfobject1 = pdfarray.getPdfObject(0);
            strings.remove(pdfobject1);
            String s = pdfobject1.toString();
            abyte1 = DocWriter.getISOBytes(s);
            if(pdfarray.size() > 1)
                strings.remove(pdfarray.getPdfObject(1));
        }
        if(abyte1 == null)
            abyte1 = new byte[0];
        byte abyte2[] = null;
        byte abyte3[] = null;
        int i = 0;
        int j = 0;
        PdfObject pdfobject6 = getPdfObjectRelease(pdfdictionary.get(PdfName.FILTER));
        if(pdfobject6.equals(PdfName.STANDARD))
        {
            String s1 = pdfdictionary.get(PdfName.U).toString();
            strings.remove(pdfdictionary.get(PdfName.U));
            abyte2 = DocWriter.getISOBytes(s1);
            s1 = pdfdictionary.get(PdfName.O).toString();
            strings.remove(pdfdictionary.get(PdfName.O));
            abyte3 = DocWriter.getISOBytes(s1);
            PdfObject pdfobject2 = pdfdictionary.get(PdfName.P);
            if(!pdfobject2.isNumber())
                throw new InvalidPdfException("Illegal P value.");
            pValue = ((PdfNumber)pdfobject2).intValue();
            pdfobject2 = pdfdictionary.get(PdfName.R);
            if(!pdfobject2.isNumber())
                throw new InvalidPdfException("Illegal R value.");
            rValue = ((PdfNumber)pdfobject2).intValue();
            switch(rValue)
            {
            case 2: // '\002'
                i = 0;
                break;

            case 3: // '\003'
                PdfObject pdfobject3 = pdfdictionary.get(PdfName.LENGTH);
                if(!pdfobject3.isNumber())
                    throw new InvalidPdfException("Illegal Length value.");
                j = ((PdfNumber)pdfobject3).intValue();
                if(j > 128 || j < 40 || j % 8 != 0)
                    throw new InvalidPdfException("Illegal Length value.");
                i = 1;
                break;

            case 4: // '\004'
                PdfDictionary pdfdictionary1 = (PdfDictionary)pdfdictionary.get(PdfName.CF);
                if(pdfdictionary1 == null)
                    throw new InvalidPdfException("/CF not found (encryption)");
                pdfdictionary1 = (PdfDictionary)pdfdictionary1.get(PdfName.STDCF);
                if(pdfdictionary1 == null)
                    throw new InvalidPdfException("/StdCF not found (encryption)");
                if(PdfName.V2.equals(pdfdictionary1.get(PdfName.CFM)))
                    i = 1;
                else
                if(PdfName.AESV2.equals(pdfdictionary1.get(PdfName.CFM)))
                    i = 2;
                else
                    throw new UnsupportedPdfException("No compatible encryption found");
                PdfObject pdfobject7 = pdfdictionary.get(PdfName.ENCRYPTMETADATA);
                if(pdfobject7 != null && pdfobject7.toString().equals("false"))
                    i |= 8;
                break;

            default:
                throw new UnsupportedPdfException("Unknown encryption type R = " + rValue);
            }
        } else
        if(pdfobject6.equals(PdfName.PUBSEC))
        {
            boolean flag = false;
            byte abyte4[] = null;
            PdfArray pdfarray1 = null;
            PdfObject pdfobject4 = pdfdictionary.get(PdfName.V);
            if(!pdfobject4.isNumber())
                throw new InvalidPdfException("Illegal V value.");
            int l = ((PdfNumber)pdfobject4).intValue();
            switch(l)
            {
            case 1: // '\001'
                i = 0;
                j = 40;
                pdfarray1 = (PdfArray)pdfdictionary.get(PdfName.RECIPIENTS);
                break;

            case 2: // '\002'
                PdfObject pdfobject5 = pdfdictionary.get(PdfName.LENGTH);
                if(!pdfobject5.isNumber())
                    throw new InvalidPdfException("Illegal Length value.");
                j = ((PdfNumber)pdfobject5).intValue();
                if(j > 128 || j < 40 || j % 8 != 0)
                    throw new InvalidPdfException("Illegal Length value.");
                i = 1;
                pdfarray1 = (PdfArray)pdfdictionary.get(PdfName.RECIPIENTS);
                break;

            case 4: // '\004'
                PdfDictionary pdfdictionary2 = (PdfDictionary)pdfdictionary.get(PdfName.CF);
                if(pdfdictionary2 == null)
                    throw new InvalidPdfException("/CF not found (encryption)");
                pdfdictionary2 = (PdfDictionary)pdfdictionary2.get(PdfName.DEFAULTCRYPTFILTER);
                if(pdfdictionary2 == null)
                    throw new InvalidPdfException("/DefaultCryptFilter not found (encryption)");
                if(PdfName.V2.equals(pdfdictionary2.get(PdfName.CFM)))
                {
                    i = 1;
                    j = 128;
                } else
                if(PdfName.AESV2.equals(pdfdictionary2.get(PdfName.CFM)))
                {
                    i = 2;
                    j = 128;
                } else
                {
                    throw new UnsupportedPdfException("No compatible encryption found");
                }
                PdfObject pdfobject8 = pdfdictionary2.get(PdfName.ENCRYPTMETADATA);
                if(pdfobject8 != null && pdfobject8.toString().equals("false"))
                    i |= 8;
                pdfarray1 = (PdfArray)pdfdictionary2.get(PdfName.RECIPIENTS);
                break;

            case 3: // '\003'
            default:
                throw new UnsupportedPdfException("Unknown encryption type V = " + rValue);
            }
label0:
            for(int i1 = 0; i1 < pdfarray1.size(); i1++)
            {
                PdfObject pdfobject9 = pdfarray1.getPdfObject(i1);
                strings.remove(pdfobject9);
                Object obj1 = null;
                try
                {
                    CMSEnvelopedData cmsenvelopeddata = new CMSEnvelopedData(pdfobject9.getBytes());
                    Iterator iterator = cmsenvelopeddata.getRecipientInfos().getRecipients().iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            continue label0;
                        RecipientInformation recipientinformation = (RecipientInformation)iterator.next();
                        if(recipientinformation.getRID().match(certificate) && !flag)
                        {
                            abyte4 = recipientinformation.getContent(certificateKey, certificateKeyProvider);
                            flag = true;
                        }
                    } while(true);
                }
                catch(Exception exception1)
                {
                    throw new ExceptionConverter(exception1);
                }
            }

            if(!flag || abyte4 == null)
                throw new UnsupportedPdfException("Bad certificate and key.");
            Object obj = null;
            try
            {
                MessageDigest messagedigest = MessageDigest.getInstance("SHA-1");
                messagedigest.update(abyte4, 0, 20);
                for(int j1 = 0; j1 < pdfarray1.size(); j1++)
                {
                    byte abyte5[] = pdfarray1.getPdfObject(j1).getBytes();
                    messagedigest.update(abyte5);
                }

                if((i & 8) != 0)
                    messagedigest.update(new byte[] {
                        -1, -1, -1, -1
                    });
                abyte0 = messagedigest.digest();
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        }
        decrypt = new PdfEncryption();
        decrypt.setCryptoMode(i, j);
        if(pdfobject6.equals(PdfName.STANDARD))
        {
            decrypt.setupByOwnerPassword(abyte1, password, abyte2, abyte3, pValue);
            if(!equalsArray(abyte2, decrypt.userKey, rValue != 3 && rValue != 4 ? 32 : 16))
            {
                decrypt.setupByUserPassword(abyte1, password, abyte3, pValue);
                if(!equalsArray(abyte2, decrypt.userKey, rValue != 3 && rValue != 4 ? 32 : 16))
                    throw new BadPasswordException("Bad user password");
            } else
            {
                ownerPasswordUsed = true;
            }
        } else
        if(pdfobject6.equals(PdfName.PUBSEC))
        {
            decrypt.setupByEncryptionKey(abyte0, j);
            ownerPasswordUsed = true;
        }
        for(int k = 0; k < strings.size(); k++)
        {
            PdfString pdfstring = (PdfString)strings.get(k);
            pdfstring.decrypt(this);
        }

        if(pdfobject.isIndirect())
        {
            cryptoRef = (PRIndirectReference)pdfobject;
            xrefObj.set(cryptoRef.getNumber(), null);
        }
        encryptionError = false;
    }

    public static PdfObject getPdfObjectRelease(PdfObject pdfobject)
    {
        PdfObject pdfobject1 = getPdfObject(pdfobject);
        releaseLastXrefPartial(pdfobject);
        return pdfobject1;
    }

    public static PdfObject getPdfObject(PdfObject pdfobject)
    {
        if(pdfobject == null)
            return null;
        if(!pdfobject.isIndirect())
            return pdfobject;
        PRIndirectReference prindirectreference;
        int i;
        try
        {
            PdfIndirectReference pdfindirectreference = (PdfIndirectReference)pdfobject;
            if(pdfindirectreference.getDirectObject() != null)
            {
                PdfObject pdfobject1 = pdfindirectreference.getDirectObject();
                pdfobject1.setIndRef(pdfindirectreference);
                return pdfobject1;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        prindirectreference = (PRIndirectReference)pdfobject;
        i = prindirectreference.getNumber();
        pdfobject = prindirectreference.getReader().getPdfObject(i);
        if(pdfobject == null)
            return null;
        if(prindirectreference.getReader().appendable)
        {
            switch(pdfobject.type())
            {
            case 8: // '\b'
                pdfobject = new PdfNull();
                break;

            case 1: // '\001'
                pdfobject = new PdfBoolean(((PdfBoolean)pdfobject).booleanValue());
                break;

            case 4: // '\004'
                pdfobject = new PdfName(pdfobject.getBytes());
                break;
            }
            pdfobject.setIndRef(prindirectreference);
        }
        return pdfobject;
    }

    public static PdfObject getPdfObjectRelease(PdfObject pdfobject, PdfObject pdfobject1)
    {
        PdfObject pdfobject2 = getPdfObject(pdfobject, pdfobject1);
        releaseLastXrefPartial(pdfobject);
        return pdfobject2;
    }

    public static PdfObject getPdfObject(PdfObject pdfobject, PdfObject pdfobject1)
    {
        if(pdfobject == null)
            return null;
        if(!pdfobject.isIndirect())
        {
            PRIndirectReference prindirectreference = null;
            if(pdfobject1 != null && (prindirectreference = (PRIndirectReference)pdfobject1.getIndRef()) != null && prindirectreference.getReader().isAppendable())
            {
                switch(pdfobject.type())
                {
                case 8: // '\b'
                    pdfobject = new PdfNull();
                    break;

                case 1: // '\001'
                    pdfobject = new PdfBoolean(((PdfBoolean)pdfobject).booleanValue());
                    break;

                case 4: // '\004'
                    pdfobject = new PdfName(pdfobject.getBytes());
                    break;
                }
                pdfobject.setIndRef(prindirectreference);
            }
            return pdfobject;
        } else
        {
            return getPdfObject(pdfobject);
        }
    }

    public PdfObject getPdfObjectRelease(int i)
    {
        PdfObject pdfobject = getPdfObject(i);
        releaseLastXrefPartial();
        return pdfobject;
    }

    public PdfObject getPdfObject(int i)
    {
        PdfObject pdfobject;
        try
        {
            lastXrefPartial = -1;
            if(i < 0 || i >= xrefObj.size())
                return null;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        pdfobject = (PdfObject)xrefObj.get(i);
        if(!partial || pdfobject != null)
            return pdfobject;
        if(i * 2 >= xref.length)
            return null;
        PdfObject pdfobject1 = readSingleObject(i);
        lastXrefPartial = -1;
        if(pdfobject1 != null)
            lastXrefPartial = i;
        return pdfobject1;
    }

    public void resetLastXrefPartial()
    {
        lastXrefPartial = -1;
    }

    public void releaseLastXrefPartial()
    {
        if(partial && lastXrefPartial != -1)
        {
            xrefObj.set(lastXrefPartial, null);
            lastXrefPartial = -1;
        }
    }

    public static void releaseLastXrefPartial(PdfObject pdfobject)
    {
        if(pdfobject == null)
            return;
        if(!pdfobject.isIndirect())
            return;
        if(!(pdfobject instanceof PRIndirectReference))
            return;
        PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
        PdfReader pdfreader = prindirectreference.getReader();
        if(pdfreader.partial && pdfreader.lastXrefPartial != -1 && pdfreader.lastXrefPartial == prindirectreference.getNumber())
            pdfreader.xrefObj.set(pdfreader.lastXrefPartial, null);
        pdfreader.lastXrefPartial = -1;
    }

    private void setXrefPartialObject(int i, PdfObject pdfobject)
    {
        if(!partial || i < 0)
        {
            return;
        } else
        {
            xrefObj.set(i, pdfobject);
            return;
        }
    }

    public PRIndirectReference addPdfObject(PdfObject pdfobject)
    {
        xrefObj.add(pdfobject);
        return new PRIndirectReference(this, xrefObj.size() - 1);
    }

    protected void readPages()
        throws IOException
    {
        catalog = trailer.getAsDict(PdfName.ROOT);
        rootPages = catalog.getAsDict(PdfName.PAGES);
        pageRefs = new PageRefs(this);
    }

    protected void readDocObjPartial()
        throws IOException
    {
        xrefObj = new ArrayList(xref.length / 2);
        xrefObj.addAll(Collections.nCopies(xref.length / 2, null));
        readDecryptedDocObj();
        if(objStmToOffset != null)
        {
            int ai[] = objStmToOffset.getKeys();
            for(int i = 0; i < ai.length; i++)
            {
                int j = ai[i];
                objStmToOffset.put(j, xref[j * 2]);
                xref[j * 2] = -1;
            }

        }
    }

    protected PdfObject readSingleObject(int i)
        throws IOException
    {
        strings.clear();
        int j = i * 2;
        int k = xref[j];
        if(k < 0)
            return null;
        if(xref[j + 1] > 0)
            k = objStmToOffset.get(xref[j + 1]);
        if(k == 0)
            return null;
        tokens.seek(k);
        tokens.nextValidToken();
        if(tokens.getTokenType() != 1)
            tokens.throwError("Invalid object number.");
        objNum = tokens.intValue();
        tokens.nextValidToken();
        if(tokens.getTokenType() != 1)
            tokens.throwError("Invalid generation number.");
        objGen = tokens.intValue();
        tokens.nextValidToken();
        if(!tokens.getStringValue().equals("obj"))
            tokens.throwError("Token 'obj' expected.");
        PdfObject pdfobject;
        try
        {
            pdfobject = readPRObject();
            for(int l = 0; l < strings.size(); l++)
            {
                PdfString pdfstring = (PdfString)strings.get(l);
                pdfstring.decrypt(this);
            }

            if(pdfobject.isStream())
                checkPRStreamLength((PRStream)pdfobject);
        }
        catch(Exception exception)
        {
            pdfobject = null;
        }
        if(xref[j + 1] > 0)
            pdfobject = readOneObjStm((PRStream)pdfobject, xref[j]);
        xrefObj.set(i, pdfobject);
        return pdfobject;
    }

    protected PdfObject readOneObjStm(PRStream prstream, int i)
        throws IOException
    {
        int j;
        PRTokeniser prtokeniser;
        j = prstream.getAsNumber(PdfName.FIRST).intValue();
        byte abyte0[] = getStreamBytes(prstream, tokens.getFile());
        prtokeniser = tokens;
        tokens = new PRTokeniser(abyte0);
        PdfObject pdfobject;
        int k = 0;
        boolean flag = true;
        i++;
        int l = 0;
        do
        {
            if(l >= i)
                break;
            flag = tokens.nextToken();
            if(!flag)
                break;
            if(tokens.getTokenType() != 1)
            {
                flag = false;
                break;
            }
            flag = tokens.nextToken();
            if(!flag)
                break;
            if(tokens.getTokenType() != 1)
            {
                flag = false;
                break;
            }
            k = tokens.intValue() + j;
            l++;
        } while(true);
        if(!flag)
            throw new InvalidPdfException("Error reading ObjStm");
        tokens.seek(k);
        pdfobject = readPRObject();
        tokens = prtokeniser;
        return pdfobject;
        Exception exception;
        exception;
        tokens = prtokeniser;
        throw exception;
    }

    public double dumpPerc()
    {
        int i = 0;
        for(int j = 0; j < xrefObj.size(); j++)
            if(xrefObj.get(j) != null)
                i++;

        return ((double)i * 100D) / (double)xrefObj.size();
    }

    protected void readDocObj()
        throws IOException
    {
        ArrayList arraylist = new ArrayList();
        xrefObj = new ArrayList(xref.length / 2);
        xrefObj.addAll(Collections.nCopies(xref.length / 2, null));
        for(int i = 2; i < xref.length; i += 2)
        {
            int k = xref[i];
            if(k <= 0 || xref[i + 1] > 0)
                continue;
            tokens.seek(k);
            tokens.nextValidToken();
            if(tokens.getTokenType() != 1)
                tokens.throwError("Invalid object number.");
            objNum = tokens.intValue();
            tokens.nextValidToken();
            if(tokens.getTokenType() != 1)
                tokens.throwError("Invalid generation number.");
            objGen = tokens.intValue();
            tokens.nextValidToken();
            if(!tokens.getStringValue().equals("obj"))
                tokens.throwError("Token 'obj' expected.");
            PdfObject pdfobject;
            try
            {
                pdfobject = readPRObject();
                if(pdfobject.isStream())
                    arraylist.add(pdfobject);
            }
            catch(Exception exception)
            {
                pdfobject = null;
            }
            xrefObj.set(i / 2, pdfobject);
        }

        for(int j = 0; j < arraylist.size(); j++)
            checkPRStreamLength((PRStream)arraylist.get(j));

        readDecryptedDocObj();
        if(objStmMark != null)
        {
            int l;
            for(Iterator iterator = objStmMark.entrySet().iterator(); iterator.hasNext(); xrefObj.set(l, null))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                l = ((Integer)entry.getKey()).intValue();
                IntHashtable inthashtable = (IntHashtable)entry.getValue();
                readObjStm((PRStream)xrefObj.get(l), inthashtable);
            }

            objStmMark = null;
        }
        xref = null;
    }

    private void checkPRStreamLength(PRStream prstream)
        throws IOException
    {
        int k;
label0:
        {
            int i = tokens.length();
            int j = prstream.getOffset();
            boolean flag = false;
            k = 0;
            PdfObject pdfobject = getPdfObjectRelease(prstream.get(PdfName.LENGTH));
            if(pdfobject != null && pdfobject.type() == 2)
            {
                k = ((PdfNumber)pdfobject).intValue();
                if(k + j > i - 20)
                {
                    flag = true;
                } else
                {
                    tokens.seek(j + k);
                    String s = tokens.readString(20);
                    if(!s.startsWith("\nendstream") && !s.startsWith("\r\nendstream") && !s.startsWith("\rendstream") && !s.startsWith("endstream"))
                        flag = true;
                }
            } else
            {
                flag = true;
            }
            if(!flag)
                break label0;
            byte abyte0[] = new byte[16];
            tokens.seek(j);
            int l;
            do
            {
                l = tokens.getFilePointer();
                if(!tokens.readLineSegment(abyte0))
                    break label0;
                if(equalsn(abyte0, endstream))
                {
                    k = l - j;
                    break label0;
                }
            } while(!equalsn(abyte0, endobj));
            tokens.seek(l - 16);
            String s1 = tokens.readString(16);
            int i1 = s1.indexOf("endstream");
            if(i1 >= 0)
                l = (l - 16) + i1;
            k = l - j;
        }
        prstream.setLength(k);
    }

    protected void readObjStm(PRStream prstream, IntHashtable inthashtable)
        throws IOException
    {
        int i;
        int j;
        PRTokeniser prtokeniser;
        i = prstream.getAsNumber(PdfName.FIRST).intValue();
        j = prstream.getAsNumber(PdfName.N).intValue();
        byte abyte0[] = getStreamBytes(prstream, tokens.getFile());
        prtokeniser = tokens;
        tokens = new PRTokeniser(abyte0);
        int ai[] = new int[j];
        int ai1[] = new int[j];
        boolean flag = true;
        int k = 0;
        do
        {
            if(k >= j)
                break;
            flag = tokens.nextToken();
            if(!flag)
                break;
            if(tokens.getTokenType() != 1)
            {
                flag = false;
                break;
            }
            ai1[k] = tokens.intValue();
            flag = tokens.nextToken();
            if(!flag)
                break;
            if(tokens.getTokenType() != 1)
            {
                flag = false;
                break;
            }
            ai[k] = tokens.intValue() + i;
            k++;
        } while(true);
        if(!flag)
            throw new InvalidPdfException("Error reading ObjStm");
        for(int l = 0; l < j; l++)
            if(inthashtable.containsKey(l))
            {
                tokens.seek(ai[l]);
                PdfObject pdfobject = readPRObject();
                xrefObj.set(ai1[l], pdfobject);
            }

        tokens = prtokeniser;
        break MISSING_BLOCK_LABEL_274;
        Exception exception;
        exception;
        tokens = prtokeniser;
        throw exception;
    }

    public static PdfObject killIndirect(PdfObject pdfobject)
    {
        if(pdfobject == null || pdfobject.isNull())
            return null;
        PdfObject pdfobject1 = getPdfObjectRelease(pdfobject);
        if(pdfobject.isIndirect())
        {
            PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
            PdfReader pdfreader = prindirectreference.getReader();
            int i = prindirectreference.getNumber();
            pdfreader.xrefObj.set(i, null);
            if(pdfreader.partial)
                pdfreader.xref[i * 2] = -1;
        }
        return pdfobject1;
    }

    private void ensureXrefSize(int i)
    {
        if(i == 0)
            return;
        if(xref == null)
            xref = new int[i];
        else
        if(xref.length < i)
        {
            int ai[] = new int[i];
            System.arraycopy(xref, 0, ai, 0, xref.length);
            xref = ai;
        }
    }

    protected void readXref()
        throws IOException
    {
        hybridXref = false;
        newXrefType = false;
        tokens.seek(tokens.getStartxref());
        tokens.nextToken();
        if(!tokens.getStringValue().equals("startxref"))
            throw new InvalidPdfException("startxref not found.");
        tokens.nextToken();
        if(tokens.getTokenType() != 1)
            throw new InvalidPdfException("startxref is not followed by a number.");
        int i = tokens.intValue();
        lastXref = i;
        eofPos = tokens.getFilePointer();
        try
        {
            if(readXRefStream(i))
            {
                newXrefType = true;
                return;
            }
        }
        catch(Exception exception) { }
        xref = null;
        tokens.seek(i);
        trailer = readXrefSection();
        PdfDictionary pdfdictionary = trailer;
        do
        {
            PdfNumber pdfnumber = (PdfNumber)pdfdictionary.get(PdfName.PREV);
            if(pdfnumber != null)
            {
                tokens.seek(pdfnumber.intValue());
                pdfdictionary = readXrefSection();
            } else
            {
                return;
            }
        } while(true);
    }

    protected PdfDictionary readXrefSection()
        throws IOException
    {
        tokens.nextValidToken();
        if(!tokens.getStringValue().equals("xref"))
            tokens.throwError("xref subsection not found");
        boolean flag = false;
        boolean flag1 = false;
        boolean flag2 = false;
        boolean flag3 = false;
        do
        {
            tokens.nextValidToken();
            if(tokens.getStringValue().equals("trailer"))
                break;
            if(tokens.getTokenType() != 1)
                tokens.throwError("Object number of the first object in this xref subsection not found");
            int i = tokens.intValue();
            tokens.nextValidToken();
            if(tokens.getTokenType() != 1)
                tokens.throwError("Number of entries in this xref subsection not found");
            int j = tokens.intValue() + i;
            if(i == 1)
            {
                int k1 = tokens.getFilePointer();
                tokens.nextValidToken();
                int k = tokens.intValue();
                tokens.nextValidToken();
                int i1 = tokens.intValue();
                if(k == 0 && i1 == 65535)
                {
                    i--;
                    j--;
                }
                tokens.seek(k1);
            }
            ensureXrefSize(j * 2);
            int l1 = i;
            while(l1 < j) 
            {
                tokens.nextValidToken();
                int l = tokens.intValue();
                tokens.nextValidToken();
                int j1 = tokens.intValue();
                tokens.nextValidToken();
                int i2 = l1 * 2;
                if(tokens.getStringValue().equals("n"))
                {
                    if(xref[i2] == 0 && xref[i2 + 1] == 0)
                        xref[i2] = l;
                } else
                if(tokens.getStringValue().equals("f"))
                {
                    if(xref[i2] == 0 && xref[i2 + 1] == 0)
                        xref[i2] = -1;
                } else
                {
                    tokens.throwError("Invalid cross-reference entry in this xref subsection");
                }
                l1++;
            }
        } while(true);
        PdfDictionary pdfdictionary = (PdfDictionary)readPRObject();
        PdfNumber pdfnumber = (PdfNumber)pdfdictionary.get(PdfName.SIZE);
        ensureXrefSize(pdfnumber.intValue() * 2);
        PdfObject pdfobject = pdfdictionary.get(PdfName.XREFSTM);
        if(pdfobject != null && pdfobject.isNumber())
        {
            int j2 = ((PdfNumber)pdfobject).intValue();
            try
            {
                readXRefStream(j2);
                newXrefType = true;
                hybridXref = true;
            }
            catch(IOException ioexception)
            {
                xref = null;
                throw ioexception;
            }
        }
        return pdfdictionary;
    }

    protected boolean readXRefStream(int i)
        throws IOException
    {
        tokens.seek(i);
        int j = 0;
        if(!tokens.nextToken())
            return false;
        if(tokens.getTokenType() != 1)
            return false;
        j = tokens.intValue();
        if(!tokens.nextToken() || tokens.getTokenType() != 1)
            return false;
        if(!tokens.nextToken() || !tokens.getStringValue().equals("obj"))
            return false;
        PdfObject pdfobject = readPRObject();
        PRStream prstream = null;
        if(pdfobject.isStream())
        {
            prstream = (PRStream)pdfobject;
            if(!PdfName.XREF.equals(prstream.get(PdfName.TYPE)))
                return false;
        } else
        {
            return false;
        }
        if(trailer == null)
        {
            trailer = new PdfDictionary();
            trailer.putAll(prstream);
        }
        prstream.setLength(((PdfNumber)prstream.get(PdfName.LENGTH)).intValue());
        int k = ((PdfNumber)prstream.get(PdfName.SIZE)).intValue();
        PdfObject pdfobject1 = prstream.get(PdfName.INDEX);
        PdfArray pdfarray;
        if(pdfobject1 == null)
        {
            pdfarray = new PdfArray();
            pdfarray.add(new int[] {
                0, k
            });
        } else
        {
            pdfarray = (PdfArray)pdfobject1;
        }
        PdfArray pdfarray1 = (PdfArray)prstream.get(PdfName.W);
        int l = -1;
        pdfobject1 = prstream.get(PdfName.PREV);
        if(pdfobject1 != null)
            l = ((PdfNumber)pdfobject1).intValue();
        ensureXrefSize(k * 2);
        if(objStmMark == null && !partial)
            objStmMark = new HashMap();
        if(objStmToOffset == null && partial)
            objStmToOffset = new IntHashtable();
        byte abyte0[] = getStreamBytes(prstream, tokens.getFile());
        int i1 = 0;
        int ai[] = new int[3];
        for(int j1 = 0; j1 < 3; j1++)
            ai[j1] = pdfarray1.getAsNumber(j1).intValue();

        for(int k1 = 0; k1 < pdfarray.size(); k1 += 2)
        {
            int l1 = pdfarray.getAsNumber(k1).intValue();
            int i2 = pdfarray.getAsNumber(k1 + 1).intValue();
            ensureXrefSize((l1 + i2) * 2);
            while(i2-- > 0) 
            {
                int j2 = 1;
                if(ai[0] > 0)
                {
                    j2 = 0;
                    for(int k2 = 0; k2 < ai[0]; k2++)
                        j2 = (j2 << 8) + (abyte0[i1++] & 0xff);

                }
                int l2 = 0;
                for(int i3 = 0; i3 < ai[1]; i3++)
                    l2 = (l2 << 8) + (abyte0[i1++] & 0xff);

                int j3 = 0;
                for(int k3 = 0; k3 < ai[2]; k3++)
                    j3 = (j3 << 8) + (abyte0[i1++] & 0xff);

                int l3 = l1 * 2;
                if(xref[l3] == 0 && xref[l3 + 1] == 0)
                    switch(j2)
                    {
                    default:
                        break;

                    case 0: // '\0'
                        xref[l3] = -1;
                        break;

                    case 1: // '\001'
                        xref[l3] = l2;
                        break;

                    case 2: // '\002'
                        xref[l3] = j3;
                        xref[l3 + 1] = l2;
                        if(partial)
                        {
                            objStmToOffset.put(l2, 0);
                            break;
                        }
                        Integer integer = new Integer(l2);
                        IntHashtable inthashtable = (IntHashtable)objStmMark.get(integer);
                        if(inthashtable == null)
                        {
                            inthashtable = new IntHashtable();
                            inthashtable.put(j3, 1);
                            objStmMark.put(integer, inthashtable);
                        } else
                        {
                            inthashtable.put(j3, 1);
                        }
                        break;
                    }
                l1++;
            }
        }

        j *= 2;
        if(j < xref.length)
            xref[j] = -1;
        if(l == -1)
            return true;
        else
            return readXRefStream(l);
    }

    protected void rebuildXref()
        throws IOException
    {
        hybridXref = false;
        newXrefType = false;
        tokens.seek(0);
        int ai[][] = new int[1024][];
        int i = 0;
        trailer = null;
        byte abyte0[] = new byte[64];
        do
        {
            int j = tokens.getFilePointer();
            if(!tokens.readLineSegment(abyte0))
                break;
            if(abyte0[0] == 116)
            {
                if(PdfEncodings.convertToString(abyte0, null).startsWith("trailer"))
                {
                    tokens.seek(j);
                    tokens.nextToken();
                    j = tokens.getFilePointer();
                    try
                    {
                        PdfDictionary pdfdictionary = (PdfDictionary)readPRObject();
                        if(pdfdictionary.get(PdfName.ROOT) != null)
                            trailer = pdfdictionary;
                        else
                            tokens.seek(j);
                    }
                    catch(Exception exception)
                    {
                        tokens.seek(j);
                    }
                }
            } else
            if(abyte0[0] >= 48 && abyte0[0] <= 57)
            {
                int ai1[] = PRTokeniser.checkObjectStart(abyte0);
                if(ai1 != null)
                {
                    int l = ai1[0];
                    int i1 = ai1[1];
                    if(l >= ai.length)
                    {
                        int j1 = l * 2;
                        int ai3[][] = new int[j1][];
                        System.arraycopy(ai, 0, ai3, 0, i);
                        ai = ai3;
                    }
                    if(l >= i)
                        i = l + 1;
                    if(ai[l] == null || i1 >= ai[l][1])
                    {
                        ai1[0] = j;
                        ai[l] = ai1;
                    }
                }
            }
        } while(true);
        if(trailer == null)
            throw new InvalidPdfException("trailer not found.");
        xref = new int[i * 2];
        for(int k = 0; k < i; k++)
        {
            int ai2[] = ai[k];
            if(ai2 != null)
                xref[k * 2] = ai2[0];
        }

    }

    protected PdfDictionary readDictionary()
        throws IOException
    {
        PdfDictionary pdfdictionary = new PdfDictionary();
        do
        {
            tokens.nextValidToken();
            if(tokens.getTokenType() != 8)
            {
                if(tokens.getTokenType() != 3)
                    tokens.throwError("Dictionary key is not a name.");
                PdfName pdfname = new PdfName(tokens.getStringValue(), false);
                PdfObject pdfobject = readPRObject();
                int i = pdfobject.type();
                if(-i == 8)
                    tokens.throwError("Unexpected '>>'");
                if(-i == 6)
                    tokens.throwError("Unexpected ']'");
                pdfdictionary.put(pdfname, pdfobject);
            } else
            {
                return pdfdictionary;
            }
        } while(true);
    }

    protected PdfArray readArray()
        throws IOException
    {
        PdfArray pdfarray = new PdfArray();
        do
        {
            PdfObject pdfobject = readPRObject();
            int i = pdfobject.type();
            if(-i != 6)
            {
                if(-i == 8)
                    tokens.throwError("Unexpected '>>'");
                pdfarray.add(pdfobject);
            } else
            {
                return pdfarray;
            }
        } while(true);
    }

    protected PdfObject readPRObject()
        throws IOException
    {
        tokens.nextValidToken();
        int i = tokens.getTokenType();
        String s;
        switch(i)
        {
        case 7: // '\007'
            PdfDictionary pdfdictionary = readDictionary();
            int j = tokens.getFilePointer();
            if(tokens.nextToken() && tokens.getStringValue().equals("stream"))
            {
                int l;
                do
                    l = tokens.read();
                while(l == 32 || l == 9 || l == 0 || l == 12);
                if(l != 10)
                    l = tokens.read();
                if(l != 10)
                    tokens.backOnePosition(l);
                PRStream prstream = new PRStream(this, tokens.getFilePointer());
                prstream.putAll(pdfdictionary);
                prstream.setObjNum(objNum, objGen);
                return prstream;
            } else
            {
                tokens.seek(j);
                return pdfdictionary;
            }

        case 5: // '\005'
            return readArray();

        case 1: // '\001'
            return new PdfNumber(tokens.getStringValue());

        case 2: // '\002'
            PdfString pdfstring = (new PdfString(tokens.getStringValue(), null)).setHexWriting(tokens.isHexString());
            pdfstring.setObjNum(objNum, objGen);
            if(strings != null)
                strings.add(pdfstring);
            return pdfstring;

        case 3: // '\003'
            return new PdfName(tokens.getStringValue(), false);

        case 9: // '\t'
            int k = tokens.getReference();
            PRIndirectReference prindirectreference = new PRIndirectReference(this, k, tokens.getGeneration());
            return prindirectreference;

        case 4: // '\004'
        case 6: // '\006'
        case 8: // '\b'
        default:
            s = tokens.getStringValue();
            break;
        }
        if("null".equals(s))
            return PdfNull.PDFNULL;
        if("true".equals(s))
            return PdfBoolean.PDFTRUE;
        if("false".equals(s))
            return PdfBoolean.PDFFALSE;
        else
            return new PdfLiteral(-i, tokens.getStringValue());
    }

    public static byte[] FlateDecode(byte abyte0[])
    {
        byte abyte1[] = FlateDecode(abyte0, true);
        if(abyte1 == null)
            return FlateDecode(abyte0, false);
        else
            return abyte1;
    }

    public static byte[] decodePredictor(byte abyte0[], PdfObject pdfobject)
    {
        DataInputStream datainputstream;
        ByteArrayOutputStream bytearrayoutputstream;
        int i1;
        int j1;
        byte abyte1[];
        byte abyte2[];
        if(pdfobject == null || !pdfobject.isDictionary())
            return abyte0;
        PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
        PdfObject pdfobject1 = getPdfObject(pdfdictionary.get(PdfName.PREDICTOR));
        if(pdfobject1 == null || !pdfobject1.isNumber())
            return abyte0;
        int i = ((PdfNumber)pdfobject1).intValue();
        if(i < 10)
            return abyte0;
        int j = 1;
        pdfobject1 = getPdfObject(pdfdictionary.get(PdfName.COLUMNS));
        if(pdfobject1 != null && pdfobject1.isNumber())
            j = ((PdfNumber)pdfobject1).intValue();
        int k = 1;
        pdfobject1 = getPdfObject(pdfdictionary.get(PdfName.COLORS));
        if(pdfobject1 != null && pdfobject1.isNumber())
            k = ((PdfNumber)pdfobject1).intValue();
        int l = 8;
        pdfobject1 = getPdfObject(pdfdictionary.get(PdfName.BITSPERCOMPONENT));
        if(pdfobject1 != null && pdfobject1.isNumber())
            l = ((PdfNumber)pdfobject1).intValue();
        datainputstream = new DataInputStream(new ByteArrayInputStream(abyte0));
        bytearrayoutputstream = new ByteArrayOutputStream(abyte0.length);
        i1 = (k * l) / 8;
        j1 = (k * j * l + 7) / 8;
        abyte1 = new byte[j1];
        abyte2 = new byte[j1];
_L2:
        int k1;
        k1 = 0;
        try
        {
            k1 = datainputstream.read();
            if(k1 < 0)
                return bytearrayoutputstream.toByteArray();
        }
        catch(Exception exception)
        {
            return bytearrayoutputstream.toByteArray();
        }
        datainputstream.readFully(abyte1, 0, j1);
        switch(k1)
        {
        case 1: // '\001'
            for(int l1 = i1; l1 < j1; l1++)
                abyte1[l1] += abyte1[l1 - i1];

            break;

        case 2: // '\002'
            for(int i2 = 0; i2 < j1; i2++)
                abyte1[i2] += abyte2[i2];

            break;

        case 3: // '\003'
            for(int j2 = 0; j2 < i1; j2++)
                abyte1[j2] += abyte2[j2] / 2;

            for(int k2 = i1; k2 < j1; k2++)
                abyte1[k2] += ((abyte1[k2 - i1] & 0xff) + (abyte2[k2] & 0xff)) / 2;

            break;

        case 4: // '\004'
            for(int l2 = 0; l2 < i1; l2++)
                abyte1[l2] += abyte2[l2];

            for(int i3 = i1; i3 < j1; i3++)
            {
                int j3 = abyte1[i3 - i1] & 0xff;
                int k3 = abyte2[i3] & 0xff;
                int l3 = abyte2[i3 - i1] & 0xff;
                int i4 = (j3 + k3) - l3;
                int j4 = Math.abs(i4 - j3);
                int k4 = Math.abs(i4 - k3);
                int l4 = Math.abs(i4 - l3);
                int i5;
                if(j4 <= k4 && j4 <= l4)
                    i5 = j3;
                else
                if(k4 <= l4)
                    i5 = k3;
                else
                    i5 = l3;
                abyte1[i3] += (byte)i5;
            }

            break;

        default:
            throw new RuntimeException("PNG filter unknown.");

        case 0: // '\0'
            break;
        }
        try
        {
            bytearrayoutputstream.write(abyte1);
        }
        catch(IOException ioexception) { }
        byte abyte3[] = abyte2;
        abyte2 = abyte1;
        abyte1 = abyte3;
        if(true) goto _L2; else goto _L1
_L1:
    }

    public static byte[] FlateDecode(byte abyte0[], boolean flag)
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        InflaterInputStream inflaterinputstream = new InflaterInputStream(bytearrayinputstream);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        byte abyte1[] = new byte[flag ? 4092 : 1];
        try
        {
            int i;
            while((i = inflaterinputstream.read(abyte1)) >= 0) 
                bytearrayoutputstream.write(abyte1, 0, i);
            inflaterinputstream.close();
            bytearrayoutputstream.close();
            return bytearrayoutputstream.toByteArray();
        }
        catch(Exception exception) { }
        if(flag)
            return null;
        else
            return bytearrayoutputstream.toByteArray();
    }

    public static byte[] ASCIIHexDecode(byte abyte0[])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        boolean flag = true;
        int i = 0;
        for(int j = 0; j < abyte0.length; j++)
        {
            int k = abyte0[j] & 0xff;
            if(k == 62)
                break;
            if(PRTokeniser.isWhitespace(k))
                continue;
            int l = PRTokeniser.getHex(k);
            if(l == -1)
                throw new RuntimeException("Illegal character in ASCIIHexDecode.");
            if(flag)
                i = l;
            else
                bytearrayoutputstream.write((byte)((i << 4) + l));
            flag = !flag;
        }

        if(!flag)
            bytearrayoutputstream.write((byte)(i << 4));
        return bytearrayoutputstream.toByteArray();
    }

    public static byte[] ASCII85Decode(byte abyte0[])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        int i = 0;
        int ai[] = new int[5];
        for(int j = 0; j < abyte0.length; j++)
        {
            int j1 = abyte0[j] & 0xff;
            if(j1 == 126)
                break;
            if(PRTokeniser.isWhitespace(j1))
                continue;
            if(j1 == 122 && i == 0)
            {
                bytearrayoutputstream.write(0);
                bytearrayoutputstream.write(0);
                bytearrayoutputstream.write(0);
                bytearrayoutputstream.write(0);
                continue;
            }
            if(j1 < 33 || j1 > 117)
                throw new RuntimeException("Illegal character in ASCII85Decode.");
            ai[i] = j1 - 33;
            if(++i != 5)
                continue;
            i = 0;
            int k1 = 0;
            for(int l1 = 0; l1 < 5; l1++)
                k1 = k1 * 85 + ai[l1];

            bytearrayoutputstream.write((byte)(k1 >> 24));
            bytearrayoutputstream.write((byte)(k1 >> 16));
            bytearrayoutputstream.write((byte)(k1 >> 8));
            bytearrayoutputstream.write((byte)k1);
        }

        boolean flag = false;
        if(i == 2)
        {
            int k = ai[0] * 85 * 85 * 85 * 85 + ai[1] * 85 * 85 * 85 + 0x95eed + 7225 + 85;
            bytearrayoutputstream.write((byte)(k >> 24));
        } else
        if(i == 3)
        {
            int l = ai[0] * 85 * 85 * 85 * 85 + ai[1] * 85 * 85 * 85 + ai[2] * 85 * 85 + 7225 + 85;
            bytearrayoutputstream.write((byte)(l >> 24));
            bytearrayoutputstream.write((byte)(l >> 16));
        } else
        if(i == 4)
        {
            int i1 = ai[0] * 85 * 85 * 85 * 85 + ai[1] * 85 * 85 * 85 + ai[2] * 85 * 85 + ai[3] * 85 + 85;
            bytearrayoutputstream.write((byte)(i1 >> 24));
            bytearrayoutputstream.write((byte)(i1 >> 16));
            bytearrayoutputstream.write((byte)(i1 >> 8));
        }
        return bytearrayoutputstream.toByteArray();
    }

    public static byte[] LZWDecode(byte abyte0[])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        LZWDecoder lzwdecoder = new LZWDecoder();
        lzwdecoder.decode(abyte0, bytearrayoutputstream);
        return bytearrayoutputstream.toByteArray();
    }

    public boolean isRebuilt()
    {
        return rebuilt;
    }

    public PdfDictionary getPageN(int i)
    {
        PdfDictionary pdfdictionary = pageRefs.getPageN(i);
        if(pdfdictionary == null)
            return null;
        if(appendable)
            pdfdictionary.setIndRef(pageRefs.getPageOrigRef(i));
        return pdfdictionary;
    }

    public PdfDictionary getPageNRelease(int i)
    {
        PdfDictionary pdfdictionary = getPageN(i);
        pageRefs.releasePage(i);
        return pdfdictionary;
    }

    public void releasePage(int i)
    {
        pageRefs.releasePage(i);
    }

    public void resetReleasePage()
    {
        pageRefs.resetReleasePage();
    }

    public PRIndirectReference getPageOrigRef(int i)
    {
        return pageRefs.getPageOrigRef(i);
    }

    public byte[] getPageContent(int i, RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        PdfDictionary pdfdictionary = getPageNRelease(i);
        if(pdfdictionary == null)
            return null;
        PdfObject pdfobject = getPdfObjectRelease(pdfdictionary.get(PdfName.CONTENTS));
        if(pdfobject == null)
            return new byte[0];
        Object obj = null;
        if(pdfobject.isStream())
            return getStreamBytes((PRStream)pdfobject, randomaccessfileorarray);
        if(pdfobject.isArray())
        {
            PdfArray pdfarray = (PdfArray)pdfobject;
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            for(int j = 0; j < pdfarray.size(); j++)
            {
                PdfObject pdfobject1 = getPdfObjectRelease(pdfarray.getPdfObject(j));
                if(pdfobject1 == null || !pdfobject1.isStream())
                    continue;
                byte abyte0[] = getStreamBytes((PRStream)pdfobject1, randomaccessfileorarray);
                bytearrayoutputstream.write(abyte0);
                if(j != pdfarray.size() - 1)
                    bytearrayoutputstream.write(10);
            }

            return bytearrayoutputstream.toByteArray();
        } else
        {
            return new byte[0];
        }
    }

    public byte[] getPageContent(int i)
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = getSafeFile();
        byte abyte0[];
        randomaccessfileorarray.reOpen();
        abyte0 = getPageContent(i, randomaccessfileorarray);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        return abyte0;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    protected void killXref(PdfObject pdfobject)
    {
        if(pdfobject == null)
            return;
        if((pdfobject instanceof PdfIndirectReference) && !pdfobject.isIndirect())
            return;
        switch(pdfobject.type())
        {
        case 8: // '\b'
        case 9: // '\t'
        default:
            break;

        case 10: // '\n'
            int i = ((PRIndirectReference)pdfobject).getNumber();
            pdfobject = (PdfObject)xrefObj.get(i);
            xrefObj.set(i, null);
            freeXref = i;
            killXref(pdfobject);
            break;

        case 5: // '\005'
            PdfArray pdfarray = (PdfArray)pdfobject;
            for(int j = 0; j < pdfarray.size(); j++)
                killXref(pdfarray.getPdfObject(j));

            break;

        case 6: // '\006'
        case 7: // '\007'
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext(); killXref(pdfdictionary.get((PdfName)iterator.next())));
            break;
        }
    }

    public void setPageContent(int i, byte abyte0[])
    {
        setPageContent(i, abyte0, -1);
    }

    public void setPageContent(int i, byte abyte0[], int j)
    {
        PdfDictionary pdfdictionary = getPageN(i);
        if(pdfdictionary == null)
            return;
        PdfObject pdfobject = pdfdictionary.get(PdfName.CONTENTS);
        freeXref = -1;
        killXref(pdfobject);
        if(freeXref == -1)
        {
            xrefObj.add(null);
            freeXref = xrefObj.size() - 1;
        }
        pdfdictionary.put(PdfName.CONTENTS, new PRIndirectReference(this, freeXref));
        xrefObj.set(freeXref, new PRStream(this, abyte0, j));
    }

    public static byte[] getStreamBytes(PRStream prstream, RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        PdfObject pdfobject = getPdfObjectRelease(prstream.get(PdfName.FILTER));
        byte abyte0[] = getStreamBytesRaw(prstream, randomaccessfileorarray);
        ArrayList arraylist = new ArrayList();
        if(pdfobject != null)
            if(pdfobject.isName())
                arraylist.add(pdfobject);
            else
            if(pdfobject.isArray())
                arraylist = ((PdfArray)pdfobject).getArrayList();
        ArrayList arraylist1 = new ArrayList();
        PdfObject pdfobject1 = getPdfObjectRelease(prstream.get(PdfName.DECODEPARMS));
        if(pdfobject1 == null || !pdfobject1.isDictionary() && !pdfobject1.isArray())
            pdfobject1 = getPdfObjectRelease(prstream.get(PdfName.DP));
        if(pdfobject1 != null)
            if(pdfobject1.isDictionary())
                arraylist1.add(pdfobject1);
            else
            if(pdfobject1.isArray())
                arraylist1 = ((PdfArray)pdfobject1).getArrayList();
        for(int i = 0; i < arraylist.size(); i++)
        {
            String s = ((PdfName)getPdfObjectRelease((PdfObject)arraylist.get(i))).toString();
            if(s.equals("/FlateDecode") || s.equals("/Fl"))
            {
                abyte0 = FlateDecode(abyte0);
                Object obj = null;
                if(i < arraylist1.size())
                {
                    PdfObject pdfobject2 = (PdfObject)arraylist1.get(i);
                    abyte0 = decodePredictor(abyte0, pdfobject2);
                }
                continue;
            }
            if(s.equals("/ASCIIHexDecode") || s.equals("/AHx"))
            {
                abyte0 = ASCIIHexDecode(abyte0);
                continue;
            }
            if(s.equals("/ASCII85Decode") || s.equals("/A85"))
            {
                abyte0 = ASCII85Decode(abyte0);
                continue;
            }
            if(s.equals("/LZWDecode"))
            {
                abyte0 = LZWDecode(abyte0);
                Object obj1 = null;
                if(i < arraylist1.size())
                {
                    PdfObject pdfobject3 = (PdfObject)arraylist1.get(i);
                    abyte0 = decodePredictor(abyte0, pdfobject3);
                }
                continue;
            }
            if(!s.equals("/Crypt"))
                throw new UnsupportedPdfException("The filter " + s + " is not supported.");
        }

        return abyte0;
    }

    public static byte[] getStreamBytes(PRStream prstream)
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = prstream.getReader().getSafeFile();
        byte abyte0[];
        randomaccessfileorarray.reOpen();
        abyte0 = getStreamBytes(prstream, randomaccessfileorarray);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        return abyte0;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    public static byte[] getStreamBytesRaw(PRStream prstream, RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        PdfReader pdfreader = prstream.getReader();
        byte abyte0[];
        if(prstream.getOffset() < 0)
        {
            abyte0 = prstream.getBytes();
        } else
        {
            abyte0 = new byte[prstream.getLength()];
            randomaccessfileorarray.seek(prstream.getOffset());
            randomaccessfileorarray.readFully(abyte0);
            PdfEncryption pdfencryption = pdfreader.getDecrypt();
            if(pdfencryption != null)
            {
                PdfObject pdfobject = getPdfObjectRelease(prstream.get(PdfName.FILTER));
                ArrayList arraylist = new ArrayList();
                if(pdfobject != null)
                    if(pdfobject.isName())
                        arraylist.add(pdfobject);
                    else
                    if(pdfobject.isArray())
                        arraylist = ((PdfArray)pdfobject).getArrayList();
                boolean flag = false;
                int i = 0;
                do
                {
                    if(i >= arraylist.size())
                        break;
                    PdfObject pdfobject1 = getPdfObjectRelease((PdfObject)arraylist.get(i));
                    if(pdfobject1 != null && pdfobject1.toString().equals("/Crypt"))
                    {
                        flag = true;
                        break;
                    }
                    i++;
                } while(true);
                if(!flag)
                {
                    pdfencryption.setHashKey(prstream.getObjNum(), prstream.getObjGen());
                    abyte0 = pdfencryption.decryptByteArray(abyte0);
                }
            }
        }
        return abyte0;
    }

    public static byte[] getStreamBytesRaw(PRStream prstream)
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = prstream.getReader().getSafeFile();
        byte abyte0[];
        randomaccessfileorarray.reOpen();
        abyte0 = getStreamBytesRaw(prstream, randomaccessfileorarray);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        return abyte0;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    public void eliminateSharedStreams()
    {
        if(!sharedStreams)
            return;
        sharedStreams = false;
        if(pageRefs.size() == 1)
            return;
        ArrayList arraylist = new ArrayList();
        ArrayList arraylist1 = new ArrayList();
        IntHashtable inthashtable = new IntHashtable();
        for(int i = 1; i <= pageRefs.size(); i++)
        {
            PdfDictionary pdfdictionary = pageRefs.getPageN(i);
            if(pdfdictionary == null)
                continue;
            PdfObject pdfobject = getPdfObject(pdfdictionary.get(PdfName.CONTENTS));
            if(pdfobject == null)
                continue;
            if(pdfobject.isStream())
            {
                PRIndirectReference prindirectreference1 = (PRIndirectReference)pdfdictionary.get(PdfName.CONTENTS);
                if(inthashtable.containsKey(prindirectreference1.getNumber()))
                {
                    arraylist.add(prindirectreference1);
                    arraylist1.add(new PRStream((PRStream)pdfobject, null));
                } else
                {
                    inthashtable.put(prindirectreference1.getNumber(), 1);
                }
                continue;
            }
            if(!pdfobject.isArray())
                continue;
            PdfArray pdfarray = (PdfArray)pdfobject;
            for(int k = 0; k < pdfarray.size(); k++)
            {
                PRIndirectReference prindirectreference2 = (PRIndirectReference)pdfarray.getPdfObject(k);
                if(inthashtable.containsKey(prindirectreference2.getNumber()))
                {
                    arraylist.add(prindirectreference2);
                    arraylist1.add(new PRStream((PRStream)getPdfObject(prindirectreference2), null));
                } else
                {
                    inthashtable.put(prindirectreference2.getNumber(), 1);
                }
            }

        }

        if(arraylist1.isEmpty())
            return;
        for(int j = 0; j < arraylist1.size(); j++)
        {
            xrefObj.add(arraylist1.get(j));
            PRIndirectReference prindirectreference = (PRIndirectReference)arraylist.get(j);
            prindirectreference.setNumber(xrefObj.size() - 1, 0);
        }

    }

    public boolean isTampered()
    {
        return tampered;
    }

    public void setTampered(boolean flag)
    {
        tampered = flag;
        pageRefs.keepPages();
    }

    public byte[] getMetadata()
        throws IOException
    {
        PdfObject pdfobject;
        RandomAccessFileOrArray randomaccessfileorarray;
        pdfobject = getPdfObject(catalog.get(PdfName.METADATA));
        if(!(pdfobject instanceof PRStream))
            return null;
        randomaccessfileorarray = getSafeFile();
        Object obj = null;
        byte abyte0[];
        randomaccessfileorarray.reOpen();
        abyte0 = getStreamBytes((PRStream)pdfobject, randomaccessfileorarray);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_69;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
        return abyte0;
    }

    public int getLastXref()
    {
        return lastXref;
    }

    public int getXrefSize()
    {
        return xrefObj.size();
    }

    public int getEofPos()
    {
        return eofPos;
    }

    public char getPdfVersion()
    {
        return pdfVersion;
    }

    public boolean isEncrypted()
    {
        return encrypted;
    }

    public int getPermissions()
    {
        return pValue;
    }

    public boolean is128Key()
    {
        return rValue == 3;
    }

    public PdfDictionary getTrailer()
    {
        return trailer;
    }

    PdfEncryption getDecrypt()
    {
        return decrypt;
    }

    static boolean equalsn(byte abyte0[], byte abyte1[])
    {
        int i = abyte1.length;
        for(int j = 0; j < i; j++)
            if(abyte0[j] != abyte1[j])
                return false;

        return true;
    }

    static boolean existsName(PdfDictionary pdfdictionary, PdfName pdfname, PdfName pdfname1)
    {
        PdfObject pdfobject = getPdfObjectRelease(pdfdictionary.get(pdfname));
        if(pdfobject == null || !pdfobject.isName())
        {
            return false;
        } else
        {
            PdfName pdfname2 = (PdfName)pdfobject;
            return pdfname2.equals(pdfname1);
        }
    }

    static String getFontName(PdfDictionary pdfdictionary)
    {
        if(pdfdictionary == null)
            return null;
        PdfObject pdfobject = getPdfObjectRelease(pdfdictionary.get(PdfName.BASEFONT));
        if(pdfobject == null || !pdfobject.isName())
            return null;
        else
            return PdfName.decodeName(pdfobject.toString());
    }

    static String getSubsetPrefix(PdfDictionary pdfdictionary)
    {
        if(pdfdictionary == null)
            return null;
        String s = getFontName(pdfdictionary);
        if(s == null)
            return null;
        if(s.length() < 8 || s.charAt(6) != '+')
            return null;
        for(int i = 0; i < 6; i++)
        {
            char c = s.charAt(i);
            if(c < 'A' || c > 'Z')
                return null;
        }

        return s;
    }

    public int shuffleSubsetNames()
    {
        int i = 0;
        for(int j = 1; j < xrefObj.size(); j++)
        {
            PdfObject pdfobject = getPdfObjectRelease(j);
            if(pdfobject == null || !pdfobject.isDictionary())
                continue;
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            if(!existsName(pdfdictionary, PdfName.TYPE, PdfName.FONT))
                continue;
            if(existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.TYPE1) || existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.MMTYPE1) || existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.TRUETYPE))
            {
                String s = getSubsetPrefix(pdfdictionary);
                if(s == null)
                    continue;
                String s2 = BaseFont.createSubsetPrefix() + s.substring(7);
                PdfName pdfname = new PdfName(s2);
                pdfdictionary.put(PdfName.BASEFONT, pdfname);
                setXrefPartialObject(j, pdfdictionary);
                i++;
                PdfDictionary pdfdictionary2 = pdfdictionary.getAsDict(PdfName.FONTDESCRIPTOR);
                if(pdfdictionary2 != null)
                    pdfdictionary2.put(PdfName.FONTNAME, pdfname);
                continue;
            }
            if(!existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.TYPE0))
                continue;
            String s1 = getSubsetPrefix(pdfdictionary);
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.DESCENDANTFONTS);
            if(pdfarray == null || pdfarray.isEmpty())
                continue;
            PdfDictionary pdfdictionary1 = pdfarray.getAsDict(0);
            String s3 = getSubsetPrefix(pdfdictionary1);
            if(s3 == null)
                continue;
            String s4 = BaseFont.createSubsetPrefix();
            if(s1 != null)
                pdfdictionary.put(PdfName.BASEFONT, new PdfName(s4 + s1.substring(7)));
            setXrefPartialObject(j, pdfdictionary);
            PdfName pdfname1 = new PdfName(s4 + s3.substring(7));
            pdfdictionary1.put(PdfName.BASEFONT, pdfname1);
            i++;
            PdfDictionary pdfdictionary3 = pdfdictionary1.getAsDict(PdfName.FONTDESCRIPTOR);
            if(pdfdictionary3 != null)
                pdfdictionary3.put(PdfName.FONTNAME, pdfname1);
        }

        return i;
    }

    public int createFakeFontSubsets()
    {
        int i = 0;
        for(int j = 1; j < xrefObj.size(); j++)
        {
            PdfObject pdfobject = getPdfObjectRelease(j);
            if(pdfobject == null || !pdfobject.isDictionary())
                continue;
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            if(!existsName(pdfdictionary, PdfName.TYPE, PdfName.FONT) || !existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.TYPE1) && !existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.MMTYPE1) && !existsName(pdfdictionary, PdfName.SUBTYPE, PdfName.TRUETYPE))
                continue;
            String s = getSubsetPrefix(pdfdictionary);
            if(s != null)
                continue;
            s = getFontName(pdfdictionary);
            if(s == null)
                continue;
            String s1 = BaseFont.createSubsetPrefix() + s;
            PdfDictionary pdfdictionary1 = (PdfDictionary)getPdfObjectRelease(pdfdictionary.get(PdfName.FONTDESCRIPTOR));
            if(pdfdictionary1 != null && (pdfdictionary1.get(PdfName.FONTFILE) != null || pdfdictionary1.get(PdfName.FONTFILE2) != null || pdfdictionary1.get(PdfName.FONTFILE3) != null))
            {
                PdfDictionary pdfdictionary2 = pdfdictionary.getAsDict(PdfName.FONTDESCRIPTOR);
                PdfName pdfname = new PdfName(s1);
                pdfdictionary.put(PdfName.BASEFONT, pdfname);
                pdfdictionary2.put(PdfName.FONTNAME, pdfname);
                setXrefPartialObject(j, pdfdictionary);
                i++;
            }
        }

        return i;
    }

    private static PdfArray getNameArray(PdfObject pdfobject)
    {
        if(pdfobject == null)
            return null;
        pdfobject = getPdfObjectRelease(pdfobject);
        if(pdfobject == null)
            return null;
        if(pdfobject.isArray())
            return (PdfArray)pdfobject;
        if(pdfobject.isDictionary())
        {
            PdfObject pdfobject1 = getPdfObjectRelease(((PdfDictionary)pdfobject).get(PdfName.D));
            if(pdfobject1 != null && pdfobject1.isArray())
                return (PdfArray)pdfobject1;
        }
        return null;
    }

    public HashMap getNamedDestination()
    {
        HashMap hashmap = getNamedDestinationFromNames();
        hashmap.putAll(getNamedDestinationFromStrings());
        return hashmap;
    }

    public HashMap getNamedDestinationFromNames()
    {
        HashMap hashmap = new HashMap();
        if(catalog.get(PdfName.DESTS) != null)
        {
            PdfDictionary pdfdictionary = (PdfDictionary)getPdfObjectRelease(catalog.get(PdfName.DESTS));
            if(pdfdictionary == null)
                return hashmap;
            Set set = pdfdictionary.getKeys();
            Iterator iterator = set.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PdfName pdfname = (PdfName)iterator.next();
                String s = PdfName.decodeName(pdfname.toString());
                PdfArray pdfarray = getNameArray(pdfdictionary.get(pdfname));
                if(pdfarray != null)
                    hashmap.put(s, pdfarray);
            } while(true);
        }
        return hashmap;
    }

    public HashMap getNamedDestinationFromStrings()
    {
        if(catalog.get(PdfName.NAMES) != null)
        {
            PdfDictionary pdfdictionary = (PdfDictionary)getPdfObjectRelease(catalog.get(PdfName.NAMES));
            if(pdfdictionary != null)
            {
                pdfdictionary = (PdfDictionary)getPdfObjectRelease(pdfdictionary.get(PdfName.DESTS));
                if(pdfdictionary != null)
                {
                    HashMap hashmap = PdfNameTree.readTree(pdfdictionary);
                    for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext();)
                    {
                        java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                        PdfArray pdfarray = getNameArray((PdfObject)entry.getValue());
                        if(pdfarray != null)
                            entry.setValue(pdfarray);
                        else
                            iterator.remove();
                    }

                    return hashmap;
                }
            }
        }
        return new HashMap();
    }

    private boolean replaceNamedDestination(PdfObject pdfobject, HashMap hashmap)
    {
        pdfobject = getPdfObject(pdfobject);
        int i = lastXrefPartial;
        releaseLastXrefPartial();
        if(pdfobject != null && pdfobject.isDictionary())
        {
            PdfObject pdfobject1 = getPdfObjectRelease(((PdfDictionary)pdfobject).get(PdfName.DEST));
            String s = null;
            if(pdfobject1 != null)
            {
                if(pdfobject1.isName())
                    s = PdfName.decodeName(pdfobject1.toString());
                else
                if(pdfobject1.isString())
                    s = pdfobject1.toString();
                PdfArray pdfarray = (PdfArray)hashmap.get(s);
                if(pdfarray != null)
                {
                    ((PdfDictionary)pdfobject).put(PdfName.DEST, pdfarray);
                    setXrefPartialObject(i, pdfobject);
                    return true;
                }
            } else
            if((pdfobject1 = getPdfObject(((PdfDictionary)pdfobject).get(PdfName.A))) != null)
            {
                int j = lastXrefPartial;
                releaseLastXrefPartial();
                PdfDictionary pdfdictionary = (PdfDictionary)pdfobject1;
                PdfName pdfname = (PdfName)getPdfObjectRelease(pdfdictionary.get(PdfName.S));
                if(PdfName.GOTO.equals(pdfname))
                {
                    PdfObject pdfobject2 = getPdfObjectRelease(pdfdictionary.get(PdfName.D));
                    if(pdfobject2 != null)
                        if(pdfobject2.isName())
                            s = PdfName.decodeName(pdfobject2.toString());
                        else
                        if(pdfobject2.isString())
                            s = pdfobject2.toString();
                    PdfArray pdfarray1 = (PdfArray)hashmap.get(s);
                    if(pdfarray1 != null)
                    {
                        pdfdictionary.put(PdfName.D, pdfarray1);
                        setXrefPartialObject(j, pdfobject1);
                        setXrefPartialObject(i, pdfobject);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void removeFields()
    {
        pageRefs.resetReleasePage();
        for(int i = 1; i <= pageRefs.size(); i++)
        {
            PdfDictionary pdfdictionary = pageRefs.getPageN(i);
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.ANNOTS);
            if(pdfarray == null)
            {
                pageRefs.releasePage(i);
                continue;
            }
            for(int j = 0; j < pdfarray.size(); j++)
            {
                PdfObject pdfobject = getPdfObjectRelease(pdfarray.getPdfObject(j));
                if(pdfobject == null || !pdfobject.isDictionary())
                    continue;
                PdfDictionary pdfdictionary1 = (PdfDictionary)pdfobject;
                if(PdfName.WIDGET.equals(pdfdictionary1.get(PdfName.SUBTYPE)))
                    pdfarray.remove(j--);
            }

            if(pdfarray.isEmpty())
                pdfdictionary.remove(PdfName.ANNOTS);
            else
                pageRefs.releasePage(i);
        }

        catalog.remove(PdfName.ACROFORM);
        pageRefs.resetReleasePage();
    }

    public void removeAnnotations()
    {
        pageRefs.resetReleasePage();
        for(int i = 1; i <= pageRefs.size(); i++)
        {
            PdfDictionary pdfdictionary = pageRefs.getPageN(i);
            if(pdfdictionary.get(PdfName.ANNOTS) == null)
                pageRefs.releasePage(i);
            else
                pdfdictionary.remove(PdfName.ANNOTS);
        }

        catalog.remove(PdfName.ACROFORM);
        pageRefs.resetReleasePage();
    }

    public ArrayList getLinks(int i)
    {
        pageRefs.resetReleasePage();
        ArrayList arraylist = new ArrayList();
        PdfDictionary pdfdictionary = pageRefs.getPageN(i);
        if(pdfdictionary.get(PdfName.ANNOTS) != null)
        {
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.ANNOTS);
            for(int j = 0; j < pdfarray.size(); j++)
            {
                PdfDictionary pdfdictionary1 = (PdfDictionary)getPdfObjectRelease(pdfarray.getPdfObject(j));
                if(PdfName.LINK.equals(pdfdictionary1.get(PdfName.SUBTYPE)))
                    arraylist.add(new PdfAnnotation.PdfImportedLink(pdfdictionary1));
            }

        }
        pageRefs.releasePage(i);
        pageRefs.resetReleasePage();
        return arraylist;
    }

    private void iterateBookmarks(PdfObject pdfobject, HashMap hashmap)
    {
        PdfDictionary pdfdictionary;
        for(; pdfobject != null; pdfobject = pdfdictionary.get(PdfName.NEXT))
        {
            replaceNamedDestination(pdfobject, hashmap);
            pdfdictionary = (PdfDictionary)getPdfObjectRelease(pdfobject);
            PdfObject pdfobject1 = pdfdictionary.get(PdfName.FIRST);
            if(pdfobject1 != null)
                iterateBookmarks(pdfobject1, hashmap);
        }

    }

    public void consolidateNamedDestinations()
    {
        if(consolidateNamedDestinations)
            return;
        consolidateNamedDestinations = true;
        HashMap hashmap = getNamedDestination();
        if(hashmap.isEmpty())
            return;
        for(int i = 1; i <= pageRefs.size(); i++)
        {
            PdfDictionary pdfdictionary1 = pageRefs.getPageN(i);
            PdfObject pdfobject;
            PdfArray pdfarray = (PdfArray)getPdfObject(pdfobject = pdfdictionary1.get(PdfName.ANNOTS));
            int j = lastXrefPartial;
            releaseLastXrefPartial();
            if(pdfarray == null)
            {
                pageRefs.releasePage(i);
                continue;
            }
            boolean flag = false;
            for(int k = 0; k < pdfarray.size(); k++)
            {
                PdfObject pdfobject1 = pdfarray.getPdfObject(k);
                if(replaceNamedDestination(pdfobject1, hashmap) && !pdfobject1.isIndirect())
                    flag = true;
            }

            if(flag)
                setXrefPartialObject(j, pdfarray);
            if(!flag || pdfobject.isIndirect())
                pageRefs.releasePage(i);
        }

        PdfDictionary pdfdictionary = (PdfDictionary)getPdfObjectRelease(catalog.get(PdfName.OUTLINES));
        if(pdfdictionary == null)
        {
            return;
        } else
        {
            iterateBookmarks(pdfdictionary.get(PdfName.FIRST), hashmap);
            return;
        }
    }

    protected static PdfDictionary duplicatePdfDictionary(PdfDictionary pdfdictionary, PdfDictionary pdfdictionary1, PdfReader pdfreader)
    {
        if(pdfdictionary1 == null)
            pdfdictionary1 = new PdfDictionary();
        PdfName pdfname;
        for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext(); pdfdictionary1.put(pdfname, duplicatePdfObject(pdfdictionary.get(pdfname), pdfreader)))
            pdfname = (PdfName)iterator.next();

        return pdfdictionary1;
    }

    protected static PdfObject duplicatePdfObject(PdfObject pdfobject, PdfReader pdfreader)
    {
        if(pdfobject == null)
            return null;
        switch(pdfobject.type())
        {
        case 6: // '\006'
            return duplicatePdfDictionary((PdfDictionary)pdfobject, null, pdfreader);

        case 7: // '\007'
            PRStream prstream = (PRStream)pdfobject;
            PRStream prstream1 = new PRStream(prstream, null, pdfreader);
            duplicatePdfDictionary(prstream, prstream1, pdfreader);
            return prstream1;

        case 5: // '\005'
            PdfArray pdfarray = new PdfArray();
            for(java.util.ListIterator listiterator = ((PdfArray)pdfobject).listIterator(); listiterator.hasNext(); pdfarray.add(duplicatePdfObject((PdfObject)listiterator.next(), pdfreader)));
            return pdfarray;

        case 10: // '\n'
            PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
            return new PRIndirectReference(pdfreader, prindirectreference.getNumber(), prindirectreference.getGeneration());

        case 8: // '\b'
        case 9: // '\t'
        default:
            return pdfobject;
        }
    }

    public void close()
    {
        if(!partial)
            return;
        try
        {
            tokens.close();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected void removeUnusedNode(PdfObject pdfobject, boolean aflag[])
    {
        Stack stack = new Stack();
        stack.push(pdfobject);
label0:
        do
        {
            ArrayList arraylist;
            PdfDictionary pdfdictionary;
            PdfName apdfname[];
            Object aobj[];
            int i;
label1:
            {
                if(stack.empty())
                    break label0;
                Object obj = stack.pop();
                if(obj == null)
                    continue;
                arraylist = null;
                pdfdictionary = null;
                apdfname = null;
                aobj = null;
                i = 0;
                if(obj instanceof PdfObject)
                {
                    pdfobject = (PdfObject)obj;
                    switch(pdfobject.type())
                    {
                    case 6: // '\006'
                    case 7: // '\007'
                        pdfdictionary = (PdfDictionary)pdfobject;
                        apdfname = new PdfName[pdfdictionary.size()];
                        pdfdictionary.getKeys().toArray(apdfname);
                        break label1;

                    case 5: // '\005'
                        arraylist = ((PdfArray)pdfobject).getArrayList();
                        break label1;

                    case 10: // '\n'
                        PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
                        int l = prindirectreference.getNumber();
                        if(!aflag[l])
                        {
                            aflag[l] = true;
                            stack.push(getPdfObjectRelease(prindirectreference));
                        }
                        break;
                    }
                    continue;
                }
                aobj = (Object[])obj;
                if(aobj[0] instanceof ArrayList)
                {
                    arraylist = (ArrayList)aobj[0];
                    i = ((Integer)aobj[1]).intValue();
                } else
                {
                    apdfname = (PdfName[])aobj[0];
                    pdfdictionary = (PdfDictionary)aobj[1];
                    i = ((Integer)aobj[2]).intValue();
                }
            }
            if(arraylist != null)
            {
                int j = i;
                do
                {
label2:
                    {
                        if(j >= arraylist.size())
                            continue label0;
                        PdfObject pdfobject1 = (PdfObject)arraylist.get(j);
                        if(pdfobject1.isIndirect())
                        {
                            int i1 = ((PRIndirectReference)pdfobject1).getNumber();
                            if(i1 >= xrefObj.size() || !partial && xrefObj.get(i1) == null)
                            {
                                arraylist.set(j, PdfNull.PDFNULL);
                                break label2;
                            }
                        }
                        if(aobj == null)
                        {
                            stack.push(((Object) (new Object[] {
                                arraylist, new Integer(j + 1)
                            })));
                        } else
                        {
                            aobj[1] = new Integer(j + 1);
                            stack.push(((Object) (aobj)));
                        }
                        stack.push(pdfobject1);
                        continue label0;
                    }
                    j++;
                } while(true);
            }
            int k = i;
label3:
            do
            {
label4:
                {
                    if(k >= apdfname.length)
                        break label3;
                    PdfName pdfname = apdfname[k];
                    PdfObject pdfobject2 = pdfdictionary.get(pdfname);
                    if(pdfobject2.isIndirect())
                    {
                        int j1 = ((PRIndirectReference)pdfobject2).getNumber();
                        if(j1 >= xrefObj.size() || !partial && xrefObj.get(j1) == null)
                        {
                            pdfdictionary.put(pdfname, PdfNull.PDFNULL);
                            break label4;
                        }
                    }
                    if(aobj == null)
                    {
                        stack.push(((Object) (new Object[] {
                            apdfname, pdfdictionary, new Integer(k + 1)
                        })));
                    } else
                    {
                        aobj[2] = new Integer(k + 1);
                        stack.push(((Object) (aobj)));
                    }
                    stack.push(pdfobject2);
                    break label3;
                }
                k++;
            } while(true);
        } while(true);
    }

    public int removeUnusedObjects()
    {
        boolean aflag[] = new boolean[xrefObj.size()];
        removeUnusedNode(trailer, aflag);
        int i = 0;
        if(partial)
        {
            for(int j = 1; j < aflag.length; j++)
                if(!aflag[j])
                {
                    xref[j * 2] = -1;
                    xref[j * 2 + 1] = 0;
                    xrefObj.set(j, null);
                    i++;
                }

        } else
        {
            for(int k = 1; k < aflag.length; k++)
                if(!aflag[k])
                {
                    xrefObj.set(k, null);
                    i++;
                }

        }
        return i;
    }

    public AcroFields getAcroFields()
    {
        return new AcroFields(this, null);
    }

    public String getJavaScript(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        PdfDictionary pdfdictionary = (PdfDictionary)getPdfObjectRelease(catalog.get(PdfName.NAMES));
        if(pdfdictionary == null)
            return null;
        PdfDictionary pdfdictionary1 = (PdfDictionary)getPdfObjectRelease(pdfdictionary.get(PdfName.JAVASCRIPT));
        if(pdfdictionary1 == null)
            return null;
        HashMap hashmap = PdfNameTree.readTree(pdfdictionary1);
        String as[] = new String[hashmap.size()];
        as = (String[])hashmap.keySet().toArray(as);
        Arrays.sort(as);
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < as.length; i++)
        {
            PdfDictionary pdfdictionary2 = (PdfDictionary)getPdfObjectRelease((PdfIndirectReference)hashmap.get(as[i]));
            if(pdfdictionary2 == null)
                continue;
            PdfObject pdfobject = getPdfObjectRelease(pdfdictionary2.get(PdfName.JS));
            if(pdfobject == null)
                continue;
            if(pdfobject.isString())
            {
                stringbuffer.append(((PdfString)pdfobject).toUnicodeString()).append('\n');
                continue;
            }
            if(!pdfobject.isStream())
                continue;
            byte abyte0[] = getStreamBytes((PRStream)pdfobject, randomaccessfileorarray);
            if(abyte0.length >= 2 && abyte0[0] == -2 && abyte0[1] == -1)
                stringbuffer.append(PdfEncodings.convertToString(abyte0, "UnicodeBig"));
            else
                stringbuffer.append(PdfEncodings.convertToString(abyte0, "PDF"));
            stringbuffer.append('\n');
        }

        return stringbuffer.toString();
    }

    public String getJavaScript()
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = getSafeFile();
        String s;
        randomaccessfileorarray.reOpen();
        s = getJavaScript(randomaccessfileorarray);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        return s;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    public void selectPages(String s)
    {
        selectPages(SequenceList.expand(s, getNumberOfPages()));
    }

    public void selectPages(List list)
    {
        pageRefs.selectPages(list);
        removeUnusedObjects();
    }

    public void setViewerPreferences(int i)
    {
        viewerPreferences.setViewerPreferences(i);
        setViewerPreferences(viewerPreferences);
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        viewerPreferences.addViewerPreference(pdfname, pdfobject);
        setViewerPreferences(viewerPreferences);
    }

    void setViewerPreferences(PdfViewerPreferencesImp pdfviewerpreferencesimp)
    {
        pdfviewerpreferencesimp.addToCatalog(catalog);
    }

    public int getSimpleViewerPreferences()
    {
        return PdfViewerPreferencesImp.getViewerPreferences(catalog).getPageLayoutAndMode();
    }

    public boolean isAppendable()
    {
        return appendable;
    }

    public void setAppendable(boolean flag)
    {
        appendable = flag;
        if(flag)
            getPdfObject(trailer.get(PdfName.ROOT));
    }

    public boolean isNewXrefType()
    {
        return newXrefType;
    }

    public int getFileLength()
    {
        return fileLength;
    }

    public boolean isHybridXref()
    {
        return hybridXref;
    }

    PdfIndirectReference getCryptoRef()
    {
        if(cryptoRef == null)
            return null;
        else
            return new PdfIndirectReference(0, cryptoRef.getNumber(), cryptoRef.getGeneration());
    }

    public void removeUsageRights()
    {
        PdfDictionary pdfdictionary = catalog.getAsDict(PdfName.PERMS);
        if(pdfdictionary == null)
            return;
        pdfdictionary.remove(PdfName.UR);
        pdfdictionary.remove(PdfName.UR3);
        if(pdfdictionary.size() == 0)
            catalog.remove(PdfName.PERMS);
    }

    public int getCertificationLevel()
    {
        PdfDictionary pdfdictionary = catalog.getAsDict(PdfName.PERMS);
        if(pdfdictionary == null)
            return 0;
        pdfdictionary = pdfdictionary.getAsDict(PdfName.DOCMDP);
        if(pdfdictionary == null)
            return 0;
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.REFERENCE);
        if(pdfarray == null || pdfarray.size() == 0)
            return 0;
        pdfdictionary = pdfarray.getAsDict(0);
        if(pdfdictionary == null)
            return 0;
        pdfdictionary = pdfdictionary.getAsDict(PdfName.TRANSFORMPARAMS);
        if(pdfdictionary == null)
            return 0;
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.P);
        if(pdfnumber == null)
            return 0;
        else
            return pdfnumber.intValue();
    }

    public final boolean isOpenedWithFullPermissions()
    {
        return !encrypted || ownerPasswordUsed;
    }

    public int getCryptoMode()
    {
        if(decrypt == null)
            return -1;
        else
            return decrypt.getCryptoMode();
    }

    public boolean isMetadataEncrypted()
    {
        if(decrypt == null)
            return false;
        else
            return decrypt.isMetadataEncrypted();
    }

    public byte[] computeUserPassword()
    {
        if(!encrypted || !ownerPasswordUsed)
            return null;
        else
            return decrypt.computeUserPassword(password);
    }

    static final PdfName pageInhCandidates[];
    static final byte endstream[] = PdfEncodings.convertToBytes("endstream", null);
    static final byte endobj[] = PdfEncodings.convertToBytes("endobj", null);
    protected PRTokeniser tokens;
    protected int xref[];
    protected HashMap objStmMark;
    protected IntHashtable objStmToOffset;
    protected boolean newXrefType;
    private ArrayList xrefObj;
    PdfDictionary rootPages;
    protected PdfDictionary trailer;
    protected PdfDictionary catalog;
    protected PageRefs pageRefs;
    protected PRAcroForm acroForm;
    protected boolean acroFormParsed;
    protected boolean encrypted;
    protected boolean rebuilt;
    protected int freeXref;
    protected boolean tampered;
    protected int lastXref;
    protected int eofPos;
    protected char pdfVersion;
    protected PdfEncryption decrypt;
    protected byte password[];
    protected Key certificateKey;
    protected Certificate certificate;
    protected String certificateKeyProvider;
    private boolean ownerPasswordUsed;
    protected ArrayList strings;
    protected boolean sharedStreams;
    protected boolean consolidateNamedDestinations;
    protected int rValue;
    protected int pValue;
    private int objNum;
    private int objGen;
    private int fileLength;
    private boolean hybridXref;
    private int lastXrefPartial;
    private boolean partial;
    private PRIndirectReference cryptoRef;
    private PdfViewerPreferencesImp viewerPreferences;
    private boolean encryptionError;
    private boolean appendable;

    static 
    {
        pageInhCandidates = (new PdfName[] {
            PdfName.MEDIABOX, PdfName.ROTATE, PdfName.RESOURCES, PdfName.CROPBOX
        });
    }




}
