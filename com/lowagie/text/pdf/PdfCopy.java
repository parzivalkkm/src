// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfWriter, PdfDocument, PdfDictionary, PdfName, 
//            PRStream, PdfArray, PdfObject, PRIndirectReference, 
//            PdfLiteral, PdfBoolean, PdfRectangle, PageResources, 
//            PdfPage, PdfString, PdfTemplate, BadPdfFormatException, 
//            PdfException, PdfReaderInstance, PdfReader, RandomAccessFileOrArray, 
//            PdfNull, PdfImportedPage, PdfPages, PdfFormField, 
//            PdfIndirectObject, PdfIndirectReference, PdfStream, PdfOutline, 
//            PdfAnnotation, PdfContents, PdfContentByte, ByteBuffer

public class PdfCopy extends PdfWriter
{
    public static class StampContent extends PdfContentByte
    {

        public PdfContentByte getDuplicate()
        {
            return new StampContent(writer, pageResources);
        }

        PageResources getPageResources()
        {
            return pageResources;
        }

        PageResources pageResources;

        StampContent(PdfWriter pdfwriter, PageResources pageresources)
        {
            super(pdfwriter);
            pageResources = pageresources;
        }
    }

    public static class PageStamp
    {

        public PdfContentByte getUnderContent()
        {
            if(under == null)
            {
                if(pageResources == null)
                {
                    pageResources = new PageResources();
                    PdfDictionary pdfdictionary = pageN.getAsDict(PdfName.RESOURCES);
                    pageResources.setOriginalResources(pdfdictionary, cstp.namePtr);
                }
                under = new StampContent(cstp, pageResources);
            }
            return under;
        }

        public PdfContentByte getOverContent()
        {
            if(over == null)
            {
                if(pageResources == null)
                {
                    pageResources = new PageResources();
                    PdfDictionary pdfdictionary = pageN.getAsDict(PdfName.RESOURCES);
                    pageResources.setOriginalResources(pdfdictionary, cstp.namePtr);
                }
                over = new StampContent(cstp, pageResources);
            }
            return over;
        }

        public void alterContents()
            throws IOException
        {
            if(over == null && under == null)
                return;
            PdfArray pdfarray = null;
            PdfObject pdfobject = PdfReader.getPdfObject(pageN.get(PdfName.CONTENTS), pageN);
            if(pdfobject == null)
            {
                pdfarray = new PdfArray();
                pageN.put(PdfName.CONTENTS, pdfarray);
            } else
            if(pdfobject.isArray())
                pdfarray = (PdfArray)pdfobject;
            else
            if(pdfobject.isStream())
            {
                pdfarray = new PdfArray();
                pdfarray.add(pageN.get(PdfName.CONTENTS));
                pageN.put(PdfName.CONTENTS, pdfarray);
            } else
            {
                pdfarray = new PdfArray();
                pageN.put(PdfName.CONTENTS, pdfarray);
            }
            ByteBuffer bytebuffer = new ByteBuffer();
            if(under != null)
            {
                bytebuffer.append(PdfContents.SAVESTATE);
                applyRotation(pageN, bytebuffer);
                bytebuffer.append(under.getInternalBuffer());
                bytebuffer.append(PdfContents.RESTORESTATE);
            }
            if(over != null)
                bytebuffer.append(PdfContents.SAVESTATE);
            PdfStream pdfstream = new PdfStream(bytebuffer.toByteArray());
            pdfstream.flateCompress(cstp.getCompressionLevel());
            PdfIndirectReference pdfindirectreference = cstp.addToBody(pdfstream).getIndirectReference();
            pdfarray.addFirst(pdfindirectreference);
            bytebuffer.reset();
            if(over != null)
            {
                bytebuffer.append(' ');
                bytebuffer.append(PdfContents.RESTORESTATE);
                bytebuffer.append(PdfContents.SAVESTATE);
                applyRotation(pageN, bytebuffer);
                bytebuffer.append(over.getInternalBuffer());
                bytebuffer.append(PdfContents.RESTORESTATE);
                PdfStream pdfstream1 = new PdfStream(bytebuffer.toByteArray());
                pdfstream1.flateCompress(cstp.getCompressionLevel());
                pdfarray.add(cstp.addToBody(pdfstream1).getIndirectReference());
            }
            pageN.put(PdfName.RESOURCES, pageResources.getResources());
        }

        void applyRotation(PdfDictionary pdfdictionary, ByteBuffer bytebuffer)
        {
            if(!cstp.rotateContents)
                return;
            Rectangle rectangle = reader.getPageSizeWithRotation(pdfdictionary);
            int i = rectangle.getRotation();
            switch(i)
            {
            case 90: // 'Z'
                bytebuffer.append(PdfContents.ROTATE90);
                bytebuffer.append(rectangle.getTop());
                bytebuffer.append(' ').append('0').append(PdfContents.ROTATEFINAL);
                break;

            case 180: 
                bytebuffer.append(PdfContents.ROTATE180);
                bytebuffer.append(rectangle.getRight());
                bytebuffer.append(' ');
                bytebuffer.append(rectangle.getTop());
                bytebuffer.append(PdfContents.ROTATEFINAL);
                break;

            case 270: 
                bytebuffer.append(PdfContents.ROTATE270);
                bytebuffer.append('0').append(' ');
                bytebuffer.append(rectangle.getRight());
                bytebuffer.append(PdfContents.ROTATEFINAL);
                break;
            }
        }

        private void addDocumentField(PdfIndirectReference pdfindirectreference)
        {
            if(cstp.fieldArray == null)
                cstp.fieldArray = new PdfArray();
            cstp.fieldArray.add(pdfindirectreference);
        }

        private void expandFields(PdfFormField pdfformfield, ArrayList arraylist)
        {
            arraylist.add(pdfformfield);
            ArrayList arraylist1 = pdfformfield.getKids();
            if(arraylist1 != null)
            {
                for(int i = 0; i < arraylist1.size(); i++)
                    expandFields((PdfFormField)arraylist1.get(i), arraylist);

            }
        }

        public void addAnnotation(PdfAnnotation pdfannotation)
        {
            ArrayList arraylist;
            PdfFormField pdfformfield;
            try
            {
                arraylist = new ArrayList();
                if(!pdfannotation.isForm())
                    break MISSING_BLOCK_LABEL_61;
                pdfformfield = (PdfFormField)pdfannotation;
                if(pdfformfield.getParent() != null)
                    return;
            }
            catch(IOException ioexception)
            {
                throw new ExceptionConverter(ioexception);
            }
            expandFields(pdfformfield, arraylist);
            if(cstp.fieldTemplates == null)
                cstp.fieldTemplates = new HashMap();
            break MISSING_BLOCK_LABEL_67;
            arraylist.add(pdfannotation);
            for(int i = 0; i < arraylist.size(); i++)
            {
                pdfannotation = (PdfAnnotation)arraylist.get(i);
                if(pdfannotation.isForm())
                {
                    if(!pdfannotation.isUsed())
                    {
                        HashMap hashmap = pdfannotation.getTemplates();
                        if(hashmap != null)
                            cstp.fieldTemplates.putAll(hashmap);
                    }
                    PdfFormField pdfformfield1 = (PdfFormField)pdfannotation;
                    if(pdfformfield1.getParent() == null)
                        addDocumentField(pdfformfield1.getIndRef());
                }
                if(pdfannotation.isAnnotation())
                {
                    PdfObject pdfobject = PdfReader.getPdfObject(pageN.get(PdfName.ANNOTS), pageN);
                    PdfArray pdfarray = null;
                    if(pdfobject == null || !pdfobject.isArray())
                    {
                        pdfarray = new PdfArray();
                        pageN.put(PdfName.ANNOTS, pdfarray);
                    } else
                    {
                        pdfarray = (PdfArray)pdfobject;
                    }
                    pdfarray.add(pdfannotation.getIndRef());
                    if(!pdfannotation.isUsed())
                    {
                        PdfRectangle pdfrectangle = (PdfRectangle)pdfannotation.get(PdfName.RECT);
                        if(pdfrectangle != null && (pdfrectangle.left() != 0.0F || pdfrectangle.right() != 0.0F || pdfrectangle.top() != 0.0F || pdfrectangle.bottom() != 0.0F))
                        {
                            int j = reader.getPageRotation(pageN);
                            Rectangle rectangle = reader.getPageSizeWithRotation(pageN);
                            switch(j)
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
                }
                if(!pdfannotation.isUsed())
                {
                    pdfannotation.setUsed();
                    cstp.addToBody(pdfannotation, pdfannotation.getIndRef());
                }
            }

            break MISSING_BLOCK_LABEL_555;
        }

        PdfDictionary pageN;
        StampContent under;
        StampContent over;
        PageResources pageResources;
        PdfReader reader;
        PdfCopy cstp;

        PageStamp(PdfReader pdfreader, PdfDictionary pdfdictionary, PdfCopy pdfcopy)
        {
            pageN = pdfdictionary;
            reader = pdfreader;
            cstp = pdfcopy;
        }
    }

    protected static class RefKey
    {

        public int hashCode()
        {
            return (gen << 16) + num;
        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof RefKey))
            {
                return false;
            } else
            {
                RefKey refkey = (RefKey)obj;
                return gen == refkey.gen && num == refkey.num;
            }
        }

        public String toString()
        {
            return Integer.toString(num) + ' ' + gen;
        }

        int num;
        int gen;

        RefKey(int i, int j)
        {
            num = i;
            gen = j;
        }

        RefKey(PdfIndirectReference pdfindirectreference)
        {
            num = pdfindirectreference.getNumber();
            gen = pdfindirectreference.getGeneration();
        }

        RefKey(PRIndirectReference prindirectreference)
        {
            num = prindirectreference.getNumber();
            gen = prindirectreference.getGeneration();
        }
    }

    static class IndirectReferences
    {

        void setCopied()
        {
            hasCopied = true;
        }

        boolean getCopied()
        {
            return hasCopied;
        }

        PdfIndirectReference getRef()
        {
            return theRef;
        }

        PdfIndirectReference theRef;
        boolean hasCopied;

        IndirectReferences(PdfIndirectReference pdfindirectreference)
        {
            theRef = pdfindirectreference;
            hasCopied = false;
        }
    }


    public PdfCopy(Document document, OutputStream outputstream)
        throws DocumentException
    {
        super(new PdfDocument(), outputstream);
        currentObjectNum = 1;
        rotateContents = true;
        document.addDocListener(pdf);
        pdf.addWriter(this);
        indirectMap = new HashMap();
    }

    public boolean isRotateContents()
    {
        return rotateContents;
    }

    public void setRotateContents(boolean flag)
    {
        rotateContents = flag;
    }

    public PdfImportedPage getImportedPage(PdfReader pdfreader, int i)
    {
        if(currentPdfReaderInstance != null)
        {
            if(currentPdfReaderInstance.getReader() != pdfreader)
            {
                try
                {
                    currentPdfReaderInstance.getReader().close();
                    currentPdfReaderInstance.getReaderFile().close();
                }
                catch(IOException ioexception) { }
                currentPdfReaderInstance = pdfreader.getPdfReaderInstance(this);
            }
        } else
        {
            currentPdfReaderInstance = pdfreader.getPdfReaderInstance(this);
        }
        return currentPdfReaderInstance.getImportedPage(i);
    }

    protected PdfIndirectReference copyIndirect(PRIndirectReference prindirectreference)
        throws IOException, BadPdfFormatException
    {
        RefKey refkey = new RefKey(prindirectreference);
        IndirectReferences indirectreferences = (IndirectReferences)indirects.get(refkey);
        PdfIndirectReference pdfindirectreference;
        if(indirectreferences != null)
        {
            pdfindirectreference = indirectreferences.getRef();
            if(indirectreferences.getCopied())
                return pdfindirectreference;
        } else
        {
            pdfindirectreference = body.getPdfIndirectReference();
            indirectreferences = new IndirectReferences(pdfindirectreference);
            indirects.put(refkey, indirectreferences);
        }
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(prindirectreference);
        if(pdfobject != null && pdfobject.isDictionary())
        {
            PdfObject pdfobject1 = PdfReader.getPdfObjectRelease(((PdfDictionary)pdfobject).get(PdfName.TYPE));
            if(pdfobject1 != null && PdfName.PAGE.equals(pdfobject1))
                return pdfindirectreference;
        }
        indirectreferences.setCopied();
        pdfobject = copyObject(pdfobject);
        addToBody(pdfobject, pdfindirectreference);
        return pdfindirectreference;
    }

    protected PdfDictionary copyDictionary(PdfDictionary pdfdictionary)
        throws IOException, BadPdfFormatException
    {
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.TYPE));
        Iterator iterator = pdfdictionary.getKeys().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfName pdfname = (PdfName)iterator.next();
            PdfObject pdfobject1 = pdfdictionary.get(pdfname);
            if(pdfobject != null && PdfName.PAGE.equals(pdfobject))
            {
                if(!pdfname.equals(PdfName.B) && !pdfname.equals(PdfName.PARENT))
                    pdfdictionary1.put(pdfname, copyObject(pdfobject1));
            } else
            {
                pdfdictionary1.put(pdfname, copyObject(pdfobject1));
            }
        } while(true);
        return pdfdictionary1;
    }

    protected PdfStream copyStream(PRStream prstream)
        throws IOException, BadPdfFormatException
    {
        PRStream prstream1 = new PRStream(prstream, null);
        PdfName pdfname;
        PdfObject pdfobject;
        for(Iterator iterator = prstream.getKeys().iterator(); iterator.hasNext(); prstream1.put(pdfname, copyObject(pdfobject)))
        {
            pdfname = (PdfName)iterator.next();
            pdfobject = prstream.get(pdfname);
        }

        return prstream1;
    }

    protected PdfArray copyArray(PdfArray pdfarray)
        throws IOException, BadPdfFormatException
    {
        PdfArray pdfarray1 = new PdfArray();
        PdfObject pdfobject;
        for(java.util.ListIterator listiterator = pdfarray.listIterator(); listiterator.hasNext(); pdfarray1.add(copyObject(pdfobject)))
            pdfobject = (PdfObject)listiterator.next();

        return pdfarray1;
    }

    protected PdfObject copyObject(PdfObject pdfobject)
        throws IOException, BadPdfFormatException
    {
        if(pdfobject == null)
            return PdfNull.PDFNULL;
        switch(pdfobject.type)
        {
        case 6: // '\006'
            return copyDictionary((PdfDictionary)pdfobject);

        case 10: // '\n'
            return copyIndirect((PRIndirectReference)pdfobject);

        case 5: // '\005'
            return copyArray((PdfArray)pdfobject);

        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 8: // '\b'
            return pdfobject;

        case 7: // '\007'
            return copyStream((PRStream)pdfobject);
        }
        if(pdfobject.type < 0)
        {
            String s = ((PdfLiteral)pdfobject).toString();
            if(s.equals("true") || s.equals("false"))
                return new PdfBoolean(s);
            else
                return new PdfLiteral(s);
        } else
        {
            System.out.println("CANNOT COPY type " + pdfobject.type);
            return null;
        }
    }

    protected int setFromIPage(PdfImportedPage pdfimportedpage)
    {
        int i = pdfimportedpage.getPageNumber();
        PdfReaderInstance pdfreaderinstance = currentPdfReaderInstance = pdfimportedpage.getPdfReaderInstance();
        reader = pdfreaderinstance.getReader();
        setFromReader(reader);
        return i;
    }

    protected void setFromReader(PdfReader pdfreader)
    {
        reader = pdfreader;
        indirects = (HashMap)indirectMap.get(pdfreader);
        if(indirects == null)
        {
            indirects = new HashMap();
            indirectMap.put(pdfreader, indirects);
            PdfDictionary pdfdictionary = pdfreader.getCatalog();
            PRIndirectReference prindirectreference = null;
            PdfObject pdfobject = pdfdictionary.get(PdfName.ACROFORM);
            if(pdfobject == null || pdfobject.type() != 10)
                return;
            prindirectreference = (PRIndirectReference)pdfobject;
            if(acroForm == null)
                acroForm = body.getPdfIndirectReference();
            indirects.put(new RefKey(prindirectreference), new IndirectReferences(acroForm));
        }
    }

    public void addPage(PdfImportedPage pdfimportedpage)
        throws IOException, BadPdfFormatException
    {
        int i = setFromIPage(pdfimportedpage);
        PdfDictionary pdfdictionary = reader.getPageN(i);
        PRIndirectReference prindirectreference = reader.getPageOrigRef(i);
        reader.releasePage(i);
        RefKey refkey = new RefKey(prindirectreference);
        IndirectReferences indirectreferences = (IndirectReferences)indirects.get(refkey);
        if(indirectreferences != null && !indirectreferences.getCopied())
        {
            pageReferences.add(indirectreferences.getRef());
            indirectreferences.setCopied();
        }
        PdfIndirectReference pdfindirectreference = getCurrentPage();
        if(indirectreferences == null)
        {
            indirectreferences = new IndirectReferences(pdfindirectreference);
            indirects.put(refkey, indirectreferences);
        }
        indirectreferences.setCopied();
        PdfDictionary pdfdictionary1 = copyDictionary(pdfdictionary);
        root.addPage(pdfdictionary1);
        currentPageNumber++;
    }

    public void addPage(Rectangle rectangle, int i)
    {
        PdfRectangle pdfrectangle = new PdfRectangle(rectangle, i);
        PageResources pageresources = new PageResources();
        PdfPage pdfpage = new PdfPage(pdfrectangle, new HashMap(), pageresources.getResources(), 0);
        pdfpage.put(PdfName.TABS, getTabs());
        root.addPage(pdfpage);
        currentPageNumber++;
    }

    public void copyAcroForm(PdfReader pdfreader)
        throws IOException, BadPdfFormatException
    {
        setFromReader(pdfreader);
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PRIndirectReference prindirectreference = null;
        PdfObject pdfobject = pdfdictionary.get(PdfName.ACROFORM);
        if(pdfobject != null && pdfobject.type() == 10)
            prindirectreference = (PRIndirectReference)pdfobject;
        if(prindirectreference == null)
            return;
        RefKey refkey = new RefKey(prindirectreference);
        IndirectReferences indirectreferences = (IndirectReferences)indirects.get(refkey);
        PdfIndirectReference pdfindirectreference;
        if(indirectreferences != null)
        {
            acroForm = pdfindirectreference = indirectreferences.getRef();
        } else
        {
            acroForm = pdfindirectreference = body.getPdfIndirectReference();
            indirectreferences = new IndirectReferences(pdfindirectreference);
            indirects.put(refkey, indirectreferences);
        }
        if(!indirectreferences.getCopied())
        {
            indirectreferences.setCopied();
            PdfDictionary pdfdictionary1 = copyDictionary((PdfDictionary)PdfReader.getPdfObject(prindirectreference));
            addToBody(pdfdictionary1, pdfindirectreference);
        }
    }

    protected PdfDictionary getCatalog(PdfIndirectReference pdfindirectreference)
    {
        try
        {
            PdfDocument.PdfCatalog pdfcatalog = pdf.getCatalog(pdfindirectreference);
            if(fieldArray == null)
            {
                if(acroForm != null)
                    pdfcatalog.put(PdfName.ACROFORM, acroForm);
            } else
            {
                addFieldResources(pdfcatalog);
            }
            return pdfcatalog;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    private void addFieldResources(PdfDictionary pdfdictionary)
        throws IOException
    {
        if(fieldArray == null)
            return;
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary.put(PdfName.ACROFORM, pdfdictionary1);
        pdfdictionary1.put(PdfName.FIELDS, fieldArray);
        pdfdictionary1.put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
        if(fieldTemplates.isEmpty())
            return;
        PdfDictionary pdfdictionary2 = new PdfDictionary();
        pdfdictionary1.put(PdfName.DR, pdfdictionary2);
        PdfTemplate pdftemplate;
        for(Iterator iterator = fieldTemplates.keySet().iterator(); iterator.hasNext(); PdfFormField.mergeResources(pdfdictionary2, (PdfDictionary)pdftemplate.getResources()))
            pdftemplate = (PdfTemplate)iterator.next();

        PdfDictionary pdfdictionary3 = pdfdictionary2.getAsDict(PdfName.FONT);
        if(pdfdictionary3 == null)
        {
            pdfdictionary3 = new PdfDictionary();
            pdfdictionary2.put(PdfName.FONT, pdfdictionary3);
        }
        if(!pdfdictionary3.contains(PdfName.HELV))
        {
            PdfDictionary pdfdictionary4 = new PdfDictionary(PdfName.FONT);
            pdfdictionary4.put(PdfName.BASEFONT, PdfName.HELVETICA);
            pdfdictionary4.put(PdfName.ENCODING, PdfName.WIN_ANSI_ENCODING);
            pdfdictionary4.put(PdfName.NAME, PdfName.HELV);
            pdfdictionary4.put(PdfName.SUBTYPE, PdfName.TYPE1);
            pdfdictionary3.put(PdfName.HELV, addToBody(pdfdictionary4).getIndirectReference());
        }
        if(!pdfdictionary3.contains(PdfName.ZADB))
        {
            PdfDictionary pdfdictionary5 = new PdfDictionary(PdfName.FONT);
            pdfdictionary5.put(PdfName.BASEFONT, PdfName.ZAPFDINGBATS);
            pdfdictionary5.put(PdfName.NAME, PdfName.ZADB);
            pdfdictionary5.put(PdfName.SUBTYPE, PdfName.TYPE1);
            pdfdictionary3.put(PdfName.ZADB, addToBody(pdfdictionary5).getIndirectReference());
        }
    }

    public void close()
    {
        if(open)
        {
            PdfReaderInstance pdfreaderinstance = currentPdfReaderInstance;
            pdf.close();
            super.close();
            if(pdfreaderinstance != null)
                try
                {
                    pdfreaderinstance.getReader().close();
                    pdfreaderinstance.getReaderFile().close();
                }
                catch(IOException ioexception) { }
        }
    }

    public PdfIndirectReference add(PdfOutline pdfoutline)
    {
        return null;
    }

    public void addAnnotation(PdfAnnotation pdfannotation)
    {
    }

    PdfIndirectReference add(PdfPage pdfpage, PdfContents pdfcontents)
        throws PdfException
    {
        return null;
    }

    public void freeReader(PdfReader pdfreader)
        throws IOException
    {
        indirectMap.remove(pdfreader);
        if(currentPdfReaderInstance != null && currentPdfReaderInstance.getReader() == pdfreader)
        {
            try
            {
                currentPdfReaderInstance.getReader().close();
                currentPdfReaderInstance.getReaderFile().close();
            }
            catch(IOException ioexception) { }
            currentPdfReaderInstance = null;
        }
    }

    public PageStamp createPageStamp(PdfImportedPage pdfimportedpage)
    {
        int i = pdfimportedpage.getPageNumber();
        PdfReader pdfreader = pdfimportedpage.getPdfReaderInstance().getReader();
        PdfDictionary pdfdictionary = pdfreader.getPageN(i);
        return new PageStamp(pdfreader, pdfdictionary, this);
    }

    protected HashMap indirects;
    protected HashMap indirectMap;
    protected int currentObjectNum;
    protected PdfReader reader;
    protected PdfIndirectReference acroForm;
    protected int namePtr[] = {
        0
    };
    private boolean rotateContents;
    protected PdfArray fieldArray;
    protected HashMap fieldTemplates;

}
