// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.exceptions.BadPasswordException;
import com.lowagie.text.pdf.collection.PdfCollection;
import com.lowagie.text.pdf.internal.PdfVersionImp;
import com.lowagie.text.pdf.internal.PdfViewerPreferencesImp;
import com.lowagie.text.xml.xmp.XmpReader;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import org.xml.sax.SAXException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfWriter, PdfDocument, IntHashtable, PdfEncryption, 
//            PdfDictionary, PdfNumber, PRStream, PdfDate, 
//            PdfStream, PdfArray, PRIndirectReference, PdfIndirectReference, 
//            PdfName, PdfString, ByteBuffer, RandomAccessFileOrArray, 
//            PdfObject, StampContent, PdfRectangle, AcroFields, 
//            PdfAppearance, PdfTemplate, PdfFormField, PdfAnnotation, 
//            PdfException, PdfLayer, PdfReader, OutputStreamCounter, 
//            XfaForm, PdfPageLabels, PdfIndirectObject, PdfOCProperties, 
//            PdfContents, PageResources, PdfReaderInstance, FdfReader, 
//            PdfContentByte, PdfNameTree, PdfTransition, PdfAction

class PdfStamperImp extends PdfWriter
{
    static class PageStamp
    {

        PdfDictionary pageN;
        StampContent under;
        StampContent over;
        PageResources pageResources;
        int replacePoint;

        PageStamp(PdfStamperImp pdfstamperimp, PdfReader pdfreader, PdfDictionary pdfdictionary)
        {
            replacePoint = 0;
            pageN = pdfdictionary;
            pageResources = new PageResources();
            PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.RESOURCES);
            pageResources.setOriginalResources(pdfdictionary1, pdfstamperimp.namePtr);
        }
    }


    PdfStamperImp(PdfReader pdfreader, OutputStream outputstream, char c, boolean flag)
        throws DocumentException, IOException
    {
        super(new PdfDocument(), outputstream);
        readers2intrefs = new HashMap();
        readers2file = new HashMap();
        myXref = new IntHashtable();
        pagesToContent = new HashMap();
        closed = false;
        rotateContents = true;
        flat = false;
        flatFreeText = false;
        partialFlattening = new HashSet();
        useVp = false;
        viewerPreferences = new PdfViewerPreferencesImp();
        fieldTemplates = new HashMap();
        fieldsAdded = false;
        sigFlags = 0;
        if(!pdfreader.isOpenedWithFullPermissions())
            throw new BadPasswordException("PdfReader not opened with owner password");
        if(pdfreader.isTampered())
            throw new DocumentException("The original document was reused. Read it again from file.");
        pdfreader.setTampered(true);
        reader = pdfreader;
        file = pdfreader.getSafeFile();
        append = flag;
        if(flag)
        {
            if(pdfreader.isRebuilt())
                throw new DocumentException("Append mode requires a document without errors even if recovery was possible.");
            if(pdfreader.isEncrypted())
                crypto = new PdfEncryption(pdfreader.getDecrypt());
            pdf_version.setAppendmode(true);
            file.reOpen();
            byte abyte0[] = new byte[8192];
            int i;
            while((i = file.read(abyte0)) > 0) 
                os.write(abyte0, 0, i);
            file.close();
            prevxref = pdfreader.getLastXref();
            pdfreader.setAppendable(true);
        } else
        if(c == 0)
            super.setPdfVersion(pdfreader.getPdfVersion());
        else
            super.setPdfVersion(c);
        super.open();
        pdf.addWriter(this);
        if(flag)
        {
            body.setRefnum(pdfreader.getXrefSize());
            marked = new IntHashtable();
            if(pdfreader.isNewXrefType())
                fullCompression = true;
            if(pdfreader.isHybridXref())
                fullCompression = false;
        }
        initialXrefSize = pdfreader.getXrefSize();
    }

    void close(HashMap hashmap)
        throws IOException
    {
        PdfDate pdfdate;
        if(closed)
            return;
        if(useVp)
        {
            reader.setViewerPreferences(viewerPreferences);
            markUsed(reader.getTrailer().get(PdfName.ROOT));
        }
        if(flat)
            flatFields();
        if(flatFreeText)
            flatFreeTextFields();
        addFieldResources();
        PdfDictionary pdfdictionary = reader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.ACROFORM), reader.getCatalog());
        if(acroFields != null && acroFields.getXfa().isChanged())
        {
            markUsed(pdfdictionary1);
            if(!flat)
                acroFields.getXfa().setXfa(this);
        }
        if(sigFlags != 0 && pdfdictionary1 != null)
        {
            pdfdictionary1.put(PdfName.SIGFLAGS, new PdfNumber(sigFlags));
            markUsed(pdfdictionary1);
            markUsed(pdfdictionary);
        }
        closed = true;
        addSharedObjectsToBody();
        setOutlines();
        setJavaScript();
        addFileAttachments();
        if(openAction != null)
            pdfdictionary.put(PdfName.OPENACTION, openAction);
        if(pdf.pageLabels != null)
            pdfdictionary.put(PdfName.PAGELABELS, pdf.pageLabels.getDictionary(this));
        byte abyte0[] = null;
        PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.METADATA));
        if(pdfobject != null && pdfobject.isStream())
        {
            abyte0 = PdfReader.getStreamBytesRaw((PRStream)pdfobject);
            PdfReader.killIndirect(pdfdictionary.get(PdfName.METADATA));
        }
        if(xmpMetadata != null)
            abyte0 = xmpMetadata;
        pdfdate = new PdfDate();
        if(abyte0 != null)
        {
            PdfStream pdfstream;
            try
            {
                XmpReader xmpreader = new XmpReader(abyte0);
                xmpreader.replace("http://ns.adobe.com/xap/1.0/", "ModifyDate", pdfdate.getW3CDate());
                xmpreader.replace("http://ns.adobe.com/xap/1.0/", "MetadataDate", pdfdate.getW3CDate());
                pdfstream = new PdfStream(xmpreader.serializeDoc());
            }
            catch(SAXException saxexception)
            {
                pdfstream = new PdfStream(abyte0);
            }
            catch(IOException ioexception)
            {
                pdfstream = new PdfStream(abyte0);
            }
            pdfstream.put(PdfName.TYPE, PdfName.METADATA);
            pdfstream.put(PdfName.SUBTYPE, PdfName.XML);
            if(crypto != null && !crypto.isMetadataEncrypted())
            {
                PdfArray pdfarray = new PdfArray();
                pdfarray.add(PdfName.CRYPT);
                pdfstream.put(PdfName.FILTER, pdfarray);
            }
            if(append && pdfobject != null)
            {
                body.add(pdfstream, pdfobject.getIndRef());
            } else
            {
                pdfdictionary.put(PdfName.METADATA, body.add(pdfstream).getIndirectReference());
                markUsed(pdfdictionary);
            }
        }
        if(!documentOCG.isEmpty())
        {
            fillOCProperties(false);
            PdfDictionary pdfdictionary2 = pdfdictionary.getAsDict(PdfName.OCPROPERTIES);
            if(pdfdictionary2 == null)
            {
                reader.getCatalog().put(PdfName.OCPROPERTIES, OCProperties);
            } else
            {
                pdfdictionary2.put(PdfName.OCGS, OCProperties.get(PdfName.OCGS));
                PdfDictionary pdfdictionary3 = pdfdictionary2.getAsDict(PdfName.D);
                pdfdictionary3.put(PdfName.ORDER, OCProperties.getAsDict(PdfName.D).get(PdfName.ORDER));
                pdfdictionary3.put(PdfName.RBGROUPS, OCProperties.getAsDict(PdfName.D).get(PdfName.RBGROUPS));
                pdfdictionary3.put(PdfName.OFF, OCProperties.getAsDict(PdfName.D).get(PdfName.OFF));
                pdfdictionary3.put(PdfName.AS, OCProperties.getAsDict(PdfName.D).get(PdfName.AS));
            }
        }
        Object obj = null;
        PRIndirectReference prindirectreference;
        file.reOpen();
        alterContents();
        prindirectreference = (PRIndirectReference)reader.trailer.get(PdfName.INFO);
        int i = -1;
        if(prindirectreference != null)
            i = prindirectreference.getNumber();
        int j = ((PRIndirectReference)reader.trailer.get(PdfName.ROOT)).getNumber();
        if(append)
        {
            int ai[] = marked.getKeys();
            for(int l = 0; l < ai.length; l++)
            {
                int j1 = ai[l];
                PdfObject pdfobject4 = reader.getPdfObjectRelease(j1);
                if(pdfobject4 != null && i != j1 && j1 < initialXrefSize)
                    addToBody(pdfobject4, j1, j1 != j);
            }

            for(int i1 = initialXrefSize; i1 < reader.getXrefSize(); i1++)
            {
                PdfObject pdfobject3 = reader.getPdfObject(i1);
                if(pdfobject3 != null)
                    addToBody(pdfobject3, getNewObjectNumber(reader, i1, 0));
            }

        } else
        {
            for(int k = 1; k < reader.getXrefSize(); k++)
            {
                PdfObject pdfobject2 = reader.getPdfObjectRelease(k);
                if(pdfobject2 != null && i != k)
                    addToBody(pdfobject2, getNewObjectNumber(reader, k, 0), k != j);
            }

        }
        try
        {
            file.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_1027;
        Exception exception1;
        exception1;
        try
        {
            file.close();
        }
        catch(Exception exception2) { }
        throw exception1;
        PdfIndirectReference pdfindirectreference = null;
        PdfObject pdfobject1 = null;
        if(crypto != null)
        {
            if(append)
            {
                pdfindirectreference = reader.getCryptoRef();
            } else
            {
                PdfIndirectObject pdfindirectobject = addToBody(crypto.getEncryptionDictionary(), false);
                pdfindirectreference = pdfindirectobject.getIndirectReference();
            }
            pdfobject1 = crypto.getFileID();
        } else
        {
            pdfobject1 = PdfEncryption.createInfoId(PdfEncryption.createDocumentId());
        }
        PRIndirectReference prindirectreference1 = (PRIndirectReference)reader.trailer.get(PdfName.ROOT);
        PdfIndirectReference pdfindirectreference1 = new PdfIndirectReference(0, getNewObjectNumber(reader, prindirectreference1.getNumber(), 0));
        PdfIndirectReference pdfindirectreference2 = null;
        PdfDictionary pdfdictionary4 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
        PdfDictionary pdfdictionary5 = new PdfDictionary();
        if(pdfdictionary4 != null)
        {
            PdfName pdfname;
            PdfObject pdfobject5;
            for(Iterator iterator = pdfdictionary4.getKeys().iterator(); iterator.hasNext(); pdfdictionary5.put(pdfname, pdfobject5))
            {
                pdfname = (PdfName)iterator.next();
                pdfobject5 = PdfReader.getPdfObject(pdfdictionary4.get(pdfname));
            }

        }
        if(hashmap != null)
        {
            for(Iterator iterator1 = hashmap.entrySet().iterator(); iterator1.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
                String s = (String)entry.getKey();
                PdfName pdfname1 = new PdfName(s);
                String s1 = (String)entry.getValue();
                if(s1 == null)
                    pdfdictionary5.remove(pdfname1);
                else
                    pdfdictionary5.put(pdfname1, new PdfString(s1, "UnicodeBig"));
            }

        }
        pdfdictionary5.put(PdfName.MODDATE, pdfdate);
        if(append)
        {
            if(prindirectreference == null)
                pdfindirectreference2 = addToBody(pdfdictionary5, false).getIndirectReference();
            else
                pdfindirectreference2 = addToBody(pdfdictionary5, prindirectreference.getNumber(), false).getIndirectReference();
        } else
        {
            pdfindirectreference2 = addToBody(pdfdictionary5, false).getIndirectReference();
        }
        body.writeCrossReferenceTable(os, pdfindirectreference1, pdfindirectreference2, pdfindirectreference, pdfobject1, prevxref);
        if(fullCompression)
        {
            os.write(getISOBytes("startxref\n"));
            os.write(getISOBytes(String.valueOf(body.offset())));
            os.write(getISOBytes("\n%%EOF\n"));
        } else
        {
            PdfWriter.PdfTrailer pdftrailer = new PdfWriter.PdfTrailer(body.size(), body.offset(), pdfindirectreference1, pdfindirectreference2, pdfindirectreference, pdfobject1, prevxref);
            pdftrailer.toPdf(this, os);
        }
        os.flush();
        if(isCloseStream())
            os.close();
        reader.close();
        return;
    }

    void applyRotation(PdfDictionary pdfdictionary, ByteBuffer bytebuffer)
    {
        if(!rotateContents)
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

    void alterContents()
        throws IOException
    {
        PageStamp pagestamp;
        for(Iterator iterator = pagesToContent.values().iterator(); iterator.hasNext(); alterResources(pagestamp))
        {
            pagestamp = (PageStamp)iterator.next();
            PdfDictionary pdfdictionary = pagestamp.pageN;
            markUsed(pdfdictionary);
            PdfArray pdfarray = null;
            PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.CONTENTS), pdfdictionary);
            if(pdfobject == null)
            {
                pdfarray = new PdfArray();
                pdfdictionary.put(PdfName.CONTENTS, pdfarray);
            } else
            if(pdfobject.isArray())
            {
                pdfarray = (PdfArray)pdfobject;
                markUsed(pdfarray);
            } else
            if(pdfobject.isStream())
            {
                pdfarray = new PdfArray();
                pdfarray.add(pdfdictionary.get(PdfName.CONTENTS));
                pdfdictionary.put(PdfName.CONTENTS, pdfarray);
            } else
            {
                pdfarray = new PdfArray();
                pdfdictionary.put(PdfName.CONTENTS, pdfarray);
            }
            ByteBuffer bytebuffer = new ByteBuffer();
            if(pagestamp.under != null)
            {
                bytebuffer.append(PdfContents.SAVESTATE);
                applyRotation(pdfdictionary, bytebuffer);
                bytebuffer.append(pagestamp.under.getInternalBuffer());
                bytebuffer.append(PdfContents.RESTORESTATE);
            }
            if(pagestamp.over != null)
                bytebuffer.append(PdfContents.SAVESTATE);
            PdfStream pdfstream = new PdfStream(bytebuffer.toByteArray());
            pdfstream.flateCompress(compressionLevel);
            pdfarray.addFirst(addToBody(pdfstream).getIndirectReference());
            bytebuffer.reset();
            if(pagestamp.over != null)
            {
                bytebuffer.append(' ');
                bytebuffer.append(PdfContents.RESTORESTATE);
                ByteBuffer bytebuffer1 = pagestamp.over.getInternalBuffer();
                bytebuffer.append(bytebuffer1.getBuffer(), 0, pagestamp.replacePoint);
                bytebuffer.append(PdfContents.SAVESTATE);
                applyRotation(pdfdictionary, bytebuffer);
                bytebuffer.append(bytebuffer1.getBuffer(), pagestamp.replacePoint, bytebuffer1.size() - pagestamp.replacePoint);
                bytebuffer.append(PdfContents.RESTORESTATE);
                PdfStream pdfstream1 = new PdfStream(bytebuffer.toByteArray());
                pdfstream1.flateCompress(compressionLevel);
                pdfarray.add(addToBody(pdfstream1).getIndirectReference());
            }
        }

    }

    void alterResources(PageStamp pagestamp)
    {
        pagestamp.pageN.put(PdfName.RESOURCES, pagestamp.pageResources.getResources());
    }

    protected int getNewObjectNumber(PdfReader pdfreader, int i, int j)
    {
        IntHashtable inthashtable = (IntHashtable)readers2intrefs.get(pdfreader);
        if(inthashtable != null)
        {
            int k = inthashtable.get(i);
            if(k == 0)
            {
                k = getIndirectReferenceNumber();
                inthashtable.put(i, k);
            }
            return k;
        }
        if(currentPdfReaderInstance == null)
        {
            if(append && i < initialXrefSize)
                return i;
            int l = myXref.get(i);
            if(l == 0)
            {
                l = getIndirectReferenceNumber();
                myXref.put(i, l);
            }
            return l;
        } else
        {
            return currentPdfReaderInstance.getNewObjectNumber(i, j);
        }
    }

    RandomAccessFileOrArray getReaderFile(PdfReader pdfreader)
    {
        if(readers2intrefs.containsKey(pdfreader))
        {
            RandomAccessFileOrArray randomaccessfileorarray = (RandomAccessFileOrArray)readers2file.get(pdfreader);
            if(randomaccessfileorarray != null)
                return randomaccessfileorarray;
            else
                return pdfreader.getSafeFile();
        }
        if(currentPdfReaderInstance == null)
            return file;
        else
            return currentPdfReaderInstance.getReaderFile();
    }

    public void registerReader(PdfReader pdfreader, boolean flag)
        throws IOException
    {
        if(readers2intrefs.containsKey(pdfreader))
            return;
        readers2intrefs.put(pdfreader, new IntHashtable());
        if(flag)
        {
            RandomAccessFileOrArray randomaccessfileorarray = pdfreader.getSafeFile();
            readers2file.put(pdfreader, randomaccessfileorarray);
            randomaccessfileorarray.reOpen();
        }
    }

    public void unRegisterReader(PdfReader pdfreader)
    {
        if(!readers2intrefs.containsKey(pdfreader))
            return;
        readers2intrefs.remove(pdfreader);
        RandomAccessFileOrArray randomaccessfileorarray = (RandomAccessFileOrArray)readers2file.get(pdfreader);
        if(randomaccessfileorarray == null)
            return;
        readers2file.remove(pdfreader);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
    }

    static void findAllObjects(PdfReader pdfreader, PdfObject pdfobject, IntHashtable inthashtable)
    {
        if(pdfobject == null)
            return;
        switch(pdfobject.type())
        {
        case 10: // '\n'
            PRIndirectReference prindirectreference = (PRIndirectReference)pdfobject;
            if(pdfreader != prindirectreference.getReader())
                return;
            if(inthashtable.containsKey(prindirectreference.getNumber()))
            {
                return;
            } else
            {
                inthashtable.put(prindirectreference.getNumber(), 1);
                findAllObjects(pdfreader, PdfReader.getPdfObject(pdfobject), inthashtable);
                return;
            }

        case 5: // '\005'
            PdfArray pdfarray = (PdfArray)pdfobject;
            for(int i = 0; i < pdfarray.size(); i++)
                findAllObjects(pdfreader, pdfarray.getPdfObject(i), inthashtable);

            return;

        case 6: // '\006'
        case 7: // '\007'
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            PdfName pdfname;
            for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext(); findAllObjects(pdfreader, pdfdictionary.get(pdfname), inthashtable))
                pdfname = (PdfName)iterator.next();

            return;

        case 8: // '\b'
        case 9: // '\t'
        default:
            return;
        }
    }

    public void addComments(FdfReader fdfreader)
        throws IOException
    {
        if(readers2intrefs.containsKey(fdfreader))
            return;
        PdfDictionary pdfdictionary = fdfreader.getCatalog();
        pdfdictionary = pdfdictionary.getAsDict(PdfName.FDF);
        if(pdfdictionary == null)
            return;
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.ANNOTS);
        if(pdfarray == null || pdfarray.size() == 0)
            return;
        registerReader(fdfreader, false);
        IntHashtable inthashtable = new IntHashtable();
        HashMap hashmap = new HashMap();
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i < pdfarray.size(); i++)
        {
            PdfObject pdfobject = pdfarray.getPdfObject(i);
            PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfobject);
            PdfNumber pdfnumber = pdfdictionary1.getAsNumber(PdfName.PAGE);
            if(pdfnumber == null || pdfnumber.intValue() >= reader.getNumberOfPages())
                continue;
            findAllObjects(fdfreader, pdfobject, inthashtable);
            arraylist.add(pdfobject);
            if(pdfobject.type() != 10)
                continue;
            PdfObject pdfobject2 = PdfReader.getPdfObject(pdfdictionary1.get(PdfName.NM));
            if(pdfobject2 != null && pdfobject2.type() == 3)
                hashmap.put(pdfobject2.toString(), pdfobject);
        }

        int ai[] = inthashtable.getKeys();
        for(int j = 0; j < ai.length; j++)
        {
            int l = ai[j];
            Object obj = fdfreader.getPdfObject(l);
            if(((PdfObject) (obj)).type() == 6)
            {
                PdfObject pdfobject3 = PdfReader.getPdfObject(((PdfDictionary)obj).get(PdfName.IRT));
                if(pdfobject3 != null && pdfobject3.type() == 3)
                {
                    PdfObject pdfobject4 = (PdfObject)hashmap.get(pdfobject3.toString());
                    if(pdfobject4 != null)
                    {
                        PdfDictionary pdfdictionary4 = new PdfDictionary();
                        pdfdictionary4.merge((PdfDictionary)obj);
                        pdfdictionary4.put(PdfName.IRT, pdfobject4);
                        obj = pdfdictionary4;
                    }
                }
            }
            addToBody(((PdfObject) (obj)), getNewObjectNumber(fdfreader, l, 0));
        }

        for(int k = 0; k < arraylist.size(); k++)
        {
            PdfObject pdfobject1 = (PdfObject)arraylist.get(k);
            PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObject(pdfobject1);
            PdfNumber pdfnumber1 = pdfdictionary2.getAsNumber(PdfName.PAGE);
            PdfDictionary pdfdictionary3 = reader.getPageN(pdfnumber1.intValue() + 1);
            PdfArray pdfarray1 = (PdfArray)PdfReader.getPdfObject(pdfdictionary3.get(PdfName.ANNOTS), pdfdictionary3);
            if(pdfarray1 == null)
            {
                pdfarray1 = new PdfArray();
                pdfdictionary3.put(PdfName.ANNOTS, pdfarray1);
                markUsed(pdfdictionary3);
            }
            markUsed(pdfarray1);
            pdfarray1.add(pdfobject1);
        }

    }

    PageStamp getPageStamp(int i)
    {
        PdfDictionary pdfdictionary = reader.getPageN(i);
        PageStamp pagestamp = (PageStamp)pagesToContent.get(pdfdictionary);
        if(pagestamp == null)
        {
            pagestamp = new PageStamp(this, reader, pdfdictionary);
            pagesToContent.put(pdfdictionary, pagestamp);
        }
        return pagestamp;
    }

    PdfContentByte getUnderContent(int i)
    {
        if(i < 1 || i > reader.getNumberOfPages())
            return null;
        PageStamp pagestamp = getPageStamp(i);
        if(pagestamp.under == null)
            pagestamp.under = new StampContent(this, pagestamp);
        return pagestamp.under;
    }

    PdfContentByte getOverContent(int i)
    {
        if(i < 1 || i > reader.getNumberOfPages())
            return null;
        PageStamp pagestamp = getPageStamp(i);
        if(pagestamp.over == null)
            pagestamp.over = new StampContent(this, pagestamp);
        return pagestamp.over;
    }

    void correctAcroFieldPages(int i)
    {
        if(acroFields == null)
            return;
        if(i > reader.getNumberOfPages())
            return;
        HashMap hashmap = acroFields.getFields();
        for(Iterator iterator = hashmap.values().iterator(); iterator.hasNext();)
        {
            AcroFields.Item item = (AcroFields.Item)iterator.next();
            int j = 0;
            while(j < item.size()) 
            {
                int k = item.getPage(j).intValue();
                if(k >= i)
                    item.forcePage(j, k + 1);
                j++;
            }
        }

    }

    private static void moveRectangle(PdfDictionary pdfdictionary, PdfReader pdfreader, int i, PdfName pdfname, String s)
    {
        Rectangle rectangle = pdfreader.getBoxSize(i, s);
        if(rectangle == null)
            pdfdictionary.remove(pdfname);
        else
            pdfdictionary.put(pdfname, new PdfRectangle(rectangle));
    }

    void replacePage(PdfReader pdfreader, int i, int j)
    {
        PdfDictionary pdfdictionary = reader.getPageN(j);
        if(pagesToContent.containsKey(pdfdictionary))
        {
            throw new IllegalStateException("This page cannot be replaced: new content was already added");
        } else
        {
            PdfImportedPage pdfimportedpage = getImportedPage(pdfreader, i);
            PdfDictionary pdfdictionary1 = reader.getPageNRelease(j);
            pdfdictionary1.remove(PdfName.RESOURCES);
            pdfdictionary1.remove(PdfName.CONTENTS);
            moveRectangle(pdfdictionary1, pdfreader, i, PdfName.MEDIABOX, "media");
            moveRectangle(pdfdictionary1, pdfreader, i, PdfName.CROPBOX, "crop");
            moveRectangle(pdfdictionary1, pdfreader, i, PdfName.TRIMBOX, "trim");
            moveRectangle(pdfdictionary1, pdfreader, i, PdfName.ARTBOX, "art");
            moveRectangle(pdfdictionary1, pdfreader, i, PdfName.BLEEDBOX, "bleed");
            pdfdictionary1.put(PdfName.ROTATE, new PdfNumber(pdfreader.getPageRotation(i)));
            PdfContentByte pdfcontentbyte = getOverContent(j);
            pdfcontentbyte.addTemplate(pdfimportedpage, 0.0F, 0.0F);
            PageStamp pagestamp = (PageStamp)pagesToContent.get(pdfdictionary);
            pagestamp.replacePoint = pagestamp.over.getInternalBuffer().size();
            return;
        }
    }

    void insertPage(int i, Rectangle rectangle)
    {
        Rectangle rectangle1 = new Rectangle(rectangle);
        int j = rectangle1.getRotation() % 360;
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.PAGE);
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        PdfArray pdfarray = new PdfArray();
        pdfarray.add(PdfName.PDF);
        pdfarray.add(PdfName.TEXT);
        pdfarray.add(PdfName.IMAGEB);
        pdfarray.add(PdfName.IMAGEC);
        pdfarray.add(PdfName.IMAGEI);
        pdfdictionary1.put(PdfName.PROCSET, pdfarray);
        pdfdictionary.put(PdfName.RESOURCES, pdfdictionary1);
        pdfdictionary.put(PdfName.ROTATE, new PdfNumber(j));
        pdfdictionary.put(PdfName.MEDIABOX, new PdfRectangle(rectangle1, j));
        PRIndirectReference prindirectreference = reader.addPdfObject(pdfdictionary);
        PdfDictionary pdfdictionary2;
        PRIndirectReference prindirectreference1;
        if(i > reader.getNumberOfPages())
        {
            PdfDictionary pdfdictionary3 = reader.getPageNRelease(reader.getNumberOfPages());
            prindirectreference1 = (PRIndirectReference)pdfdictionary3.get(PdfName.PARENT);
            prindirectreference1 = new PRIndirectReference(reader, prindirectreference1.getNumber());
            pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference1);
            PdfArray pdfarray1 = (PdfArray)PdfReader.getPdfObject(pdfdictionary2.get(PdfName.KIDS), pdfdictionary2);
            pdfarray1.add(prindirectreference);
            markUsed(pdfarray1);
            reader.pageRefs.insertPage(i, prindirectreference);
        } else
        {
            if(i < 1)
                i = 1;
            PdfDictionary pdfdictionary4 = reader.getPageN(i);
            PRIndirectReference prindirectreference2 = reader.getPageOrigRef(i);
            reader.releasePage(i);
            prindirectreference1 = (PRIndirectReference)pdfdictionary4.get(PdfName.PARENT);
            prindirectreference1 = new PRIndirectReference(reader, prindirectreference1.getNumber());
            pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference1);
            PdfArray pdfarray2 = (PdfArray)PdfReader.getPdfObject(pdfdictionary2.get(PdfName.KIDS), pdfdictionary2);
            int k = pdfarray2.size();
            int l = prindirectreference2.getNumber();
            int i1 = 0;
            do
            {
                if(i1 >= k)
                    break;
                PRIndirectReference prindirectreference3 = (PRIndirectReference)pdfarray2.getPdfObject(i1);
                if(l == prindirectreference3.getNumber())
                {
                    pdfarray2.add(i1, prindirectreference);
                    break;
                }
                i1++;
            } while(true);
            if(k == pdfarray2.size())
                throw new RuntimeException("Internal inconsistence.");
            markUsed(pdfarray2);
            reader.pageRefs.insertPage(i, prindirectreference);
            correctAcroFieldPages(i);
        }
        pdfdictionary.put(PdfName.PARENT, prindirectreference1);
        for(; pdfdictionary2 != null; pdfdictionary2 = pdfdictionary2.getAsDict(PdfName.PARENT))
        {
            markUsed(pdfdictionary2);
            PdfNumber pdfnumber = (PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary2.get(PdfName.COUNT));
            pdfdictionary2.put(PdfName.COUNT, new PdfNumber(pdfnumber.intValue() + 1));
        }

    }

    boolean isRotateContents()
    {
        return rotateContents;
    }

    void setRotateContents(boolean flag)
    {
        rotateContents = flag;
    }

    boolean isContentWritten()
    {
        return body.size() > 1;
    }

    AcroFields getAcroFields()
    {
        if(acroFields == null)
            acroFields = new AcroFields(reader, this);
        return acroFields;
    }

    void setFormFlattening(boolean flag)
    {
        flat = flag;
    }

    void setFreeTextFlattening(boolean flag)
    {
        flatFreeText = flag;
    }

    boolean partialFormFlattening(String s)
    {
        getAcroFields();
        if(acroFields.getXfa().isXfaPresent())
            throw new UnsupportedOperationException("Partial form flattening is not supported with XFA forms.");
        if(!acroFields.getFields().containsKey(s))
        {
            return false;
        } else
        {
            partialFlattening.add(s);
            return true;
        }
    }

    void flatFields()
    {
        if(append)
            throw new IllegalArgumentException("Field flattening is not supported in append mode.");
        getAcroFields();
        HashMap hashmap = acroFields.getFields();
        if(fieldsAdded && partialFlattening.isEmpty())
        {
            for(Iterator iterator = hashmap.keySet().iterator(); iterator.hasNext(); partialFlattening.add(iterator.next()));
        }
        PdfDictionary pdfdictionary = reader.getCatalog().getAsDict(PdfName.ACROFORM);
        PdfArray pdfarray = null;
        if(pdfdictionary != null)
            pdfarray = (PdfArray)PdfReader.getPdfObject(pdfdictionary.get(PdfName.FIELDS), pdfdictionary);
        Iterator iterator1 = hashmap.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator1.next();
            String s = (String)entry.getKey();
            if(partialFlattening.isEmpty() || partialFlattening.contains(s))
            {
                AcroFields.Item item = (AcroFields.Item)entry.getValue();
                int k = 0;
                while(k < item.size()) 
                {
                    PdfDictionary pdfdictionary2 = item.getMerged(k);
                    PdfNumber pdfnumber = pdfdictionary2.getAsNumber(PdfName.F);
                    int l = 0;
                    if(pdfnumber != null)
                        l = pdfnumber.intValue();
                    int i1 = item.getPage(k).intValue();
                    PdfDictionary pdfdictionary3 = pdfdictionary2.getAsDict(PdfName.AP);
                    if(pdfdictionary3 != null && (l & 4) != 0 && (l & 2) == 0)
                    {
                        PdfObject pdfobject1 = pdfdictionary3.get(PdfName.N);
                        PdfAppearance pdfappearance = null;
                        if(pdfobject1 != null)
                        {
                            PdfObject pdfobject2 = PdfReader.getPdfObject(pdfobject1);
                            if((pdfobject1 instanceof PdfIndirectReference) && !pdfobject1.isIndirect())
                                pdfappearance = new PdfAppearance((PdfIndirectReference)pdfobject1);
                            else
                            if(pdfobject2 instanceof PdfStream)
                            {
                                ((PdfDictionary)pdfobject2).put(PdfName.SUBTYPE, PdfName.FORM);
                                pdfappearance = new PdfAppearance((PdfIndirectReference)pdfobject1);
                            } else
                            if(pdfobject2 != null && pdfobject2.isDictionary())
                            {
                                PdfName pdfname = pdfdictionary2.getAsName(PdfName.AS);
                                if(pdfname != null)
                                {
                                    PdfIndirectReference pdfindirectreference = (PdfIndirectReference)((PdfDictionary)pdfobject2).get(pdfname);
                                    if(pdfindirectreference != null)
                                    {
                                        pdfappearance = new PdfAppearance(pdfindirectreference);
                                        if(pdfindirectreference.isIndirect())
                                        {
                                            PdfObject pdfobject3 = PdfReader.getPdfObject(pdfindirectreference);
                                            ((PdfDictionary)pdfobject3).put(PdfName.SUBTYPE, PdfName.FORM);
                                        }
                                    }
                                }
                            }
                        }
                        if(pdfappearance != null)
                        {
                            Rectangle rectangle = PdfReader.getNormalizedRectangle(pdfdictionary2.getAsArray(PdfName.RECT));
                            PdfContentByte pdfcontentbyte = getOverContent(i1);
                            pdfcontentbyte.setLiteral("Q ");
                            pdfcontentbyte.addTemplate(pdfappearance, rectangle.getLeft(), rectangle.getBottom());
                            pdfcontentbyte.setLiteral("q ");
                        }
                    }
                    if(!partialFlattening.isEmpty())
                    {
                        PdfDictionary pdfdictionary4 = reader.getPageN(i1);
                        PdfArray pdfarray2 = pdfdictionary4.getAsArray(PdfName.ANNOTS);
                        if(pdfarray2 != null)
                        {
label0:
                            for(int j1 = 0; j1 < pdfarray2.size(); j1++)
                            {
                                PdfObject pdfobject4 = pdfarray2.getPdfObject(j1);
                                if(!pdfobject4.isIndirect())
                                    continue;
                                PdfIndirectReference pdfindirectreference1 = item.getWidgetRef(k);
                                if(!pdfindirectreference1.isIndirect() || ((PRIndirectReference)pdfobject4).getNumber() != ((PRIndirectReference)pdfindirectreference1).getNumber())
                                    continue;
                                pdfarray2.remove(j1--);
                                PRIndirectReference prindirectreference = (PRIndirectReference)pdfindirectreference1;
                                do
                                {
                                    PdfDictionary pdfdictionary5 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
                                    PRIndirectReference prindirectreference1 = (PRIndirectReference)pdfdictionary5.get(PdfName.PARENT);
                                    PdfReader.killIndirect(prindirectreference);
                                    if(prindirectreference1 == null)
                                    {
                                        int k1 = 0;
                                        do
                                        {
                                            if(k1 >= pdfarray.size())
                                                continue label0;
                                            PdfObject pdfobject5 = pdfarray.getPdfObject(k1);
                                            if(pdfobject5.isIndirect() && ((PRIndirectReference)pdfobject5).getNumber() == prindirectreference.getNumber())
                                            {
                                                pdfarray.remove(k1);
                                                k1--;
                                            }
                                            k1++;
                                        } while(true);
                                    }
                                    PdfDictionary pdfdictionary6 = (PdfDictionary)PdfReader.getPdfObject(prindirectreference1);
                                    PdfArray pdfarray3 = pdfdictionary6.getAsArray(PdfName.KIDS);
                                    for(int l1 = 0; l1 < pdfarray3.size(); l1++)
                                    {
                                        PdfObject pdfobject6 = pdfarray3.getPdfObject(l1);
                                        if(pdfobject6.isIndirect() && ((PRIndirectReference)pdfobject6).getNumber() == prindirectreference.getNumber())
                                        {
                                            pdfarray3.remove(l1);
                                            l1--;
                                        }
                                    }

                                    if(!pdfarray3.isEmpty())
                                        continue label0;
                                    prindirectreference = prindirectreference1;
                                } while(true);
                            }

                            if(pdfarray2.isEmpty())
                            {
                                PdfReader.killIndirect(pdfdictionary4.get(PdfName.ANNOTS));
                                pdfdictionary4.remove(PdfName.ANNOTS);
                            }
                        }
                    }
                    k++;
                }
            }
        } while(true);
        if(!fieldsAdded && partialFlattening.isEmpty())
        {
            for(int i = 1; i <= reader.getNumberOfPages(); i++)
            {
                PdfDictionary pdfdictionary1 = reader.getPageN(i);
                PdfArray pdfarray1 = pdfdictionary1.getAsArray(PdfName.ANNOTS);
                if(pdfarray1 == null)
                    continue;
                for(int j = 0; j < pdfarray1.size(); j++)
                {
                    PdfObject pdfobject = pdfarray1.getDirectObject(j);
                    if((!(pdfobject instanceof PdfIndirectReference) || pdfobject.isIndirect()) && (!pdfobject.isDictionary() || PdfName.WIDGET.equals(((PdfDictionary)pdfobject).get(PdfName.SUBTYPE))))
                    {
                        pdfarray1.remove(j);
                        j--;
                    }
                }

                if(pdfarray1.isEmpty())
                {
                    PdfReader.killIndirect(pdfdictionary1.get(PdfName.ANNOTS));
                    pdfdictionary1.remove(PdfName.ANNOTS);
                }
            }

            eliminateAcroformObjects();
        }
    }

    void eliminateAcroformObjects()
    {
        PdfObject pdfobject = reader.getCatalog().get(PdfName.ACROFORM);
        if(pdfobject == null)
            return;
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObject(pdfobject);
        reader.killXref(pdfdictionary.get(PdfName.XFA));
        pdfdictionary.remove(PdfName.XFA);
        PdfObject pdfobject1 = pdfdictionary.get(PdfName.FIELDS);
        if(pdfobject1 != null)
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            pdfdictionary1.put(PdfName.KIDS, pdfobject1);
            sweepKids(pdfdictionary1);
            PdfReader.killIndirect(pdfobject1);
            pdfdictionary.put(PdfName.FIELDS, new PdfArray());
        }
    }

    void sweepKids(PdfObject pdfobject)
    {
        PdfObject pdfobject1 = PdfReader.killIndirect(pdfobject);
        if(pdfobject1 == null || !pdfobject1.isDictionary())
            return;
        PdfDictionary pdfdictionary = (PdfDictionary)pdfobject1;
        PdfArray pdfarray = (PdfArray)PdfReader.killIndirect(pdfdictionary.get(PdfName.KIDS));
        if(pdfarray == null)
            return;
        for(int i = 0; i < pdfarray.size(); i++)
            sweepKids(pdfarray.getPdfObject(i));

    }

    private void flatFreeTextFields()
    {
        if(append)
            throw new IllegalArgumentException("FreeText flattening is not supported in append mode.");
        for(int i = 1; i <= reader.getNumberOfPages(); i++)
        {
            PdfDictionary pdfdictionary = reader.getPageN(i);
            PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.ANNOTS);
            if(pdfarray == null)
                continue;
            for(int j = 0; j < pdfarray.size(); j++)
            {
                PdfObject pdfobject = pdfarray.getDirectObject(j);
                if((pdfobject instanceof PdfIndirectReference) && !pdfobject.isIndirect())
                    continue;
                PdfDictionary pdfdictionary2 = (PdfDictionary)pdfobject;
                if(!((PdfName)pdfdictionary2.get(PdfName.SUBTYPE)).equals(PdfName.FREETEXT))
                    continue;
                PdfNumber pdfnumber = pdfdictionary2.getAsNumber(PdfName.F);
                int l = pdfnumber == null ? 0 : pdfnumber.intValue();
                if((l & 4) == 0 || (l & 2) != 0)
                    continue;
                PdfObject pdfobject1 = pdfdictionary2.get(PdfName.AP);
                if(pdfobject1 == null)
                    continue;
                PdfDictionary pdfdictionary3 = (pdfobject1 instanceof PdfIndirectReference) ? (PdfDictionary)PdfReader.getPdfObject(pdfobject1) : (PdfDictionary)pdfobject1;
                PdfObject pdfobject2 = pdfdictionary3.get(PdfName.N);
                PdfAppearance pdfappearance = null;
                PdfObject pdfobject3 = PdfReader.getPdfObject(pdfobject2);
                if((pdfobject2 instanceof PdfIndirectReference) && !pdfobject2.isIndirect())
                    pdfappearance = new PdfAppearance((PdfIndirectReference)pdfobject2);
                else
                if(pdfobject3 instanceof PdfStream)
                {
                    ((PdfDictionary)pdfobject3).put(PdfName.SUBTYPE, PdfName.FORM);
                    pdfappearance = new PdfAppearance((PdfIndirectReference)pdfobject2);
                } else
                if(pdfobject3.isDictionary())
                {
                    PdfName pdfname = pdfdictionary3.getAsName(PdfName.AS);
                    if(pdfname != null)
                    {
                        PdfIndirectReference pdfindirectreference = (PdfIndirectReference)((PdfDictionary)pdfobject3).get(pdfname);
                        if(pdfindirectreference != null)
                        {
                            pdfappearance = new PdfAppearance(pdfindirectreference);
                            if(pdfindirectreference.isIndirect())
                            {
                                PdfObject pdfobject4 = PdfReader.getPdfObject(pdfindirectreference);
                                ((PdfDictionary)pdfobject4).put(PdfName.SUBTYPE, PdfName.FORM);
                            }
                        }
                    }
                }
                if(pdfappearance != null)
                {
                    Rectangle rectangle = PdfReader.getNormalizedRectangle(pdfdictionary2.getAsArray(PdfName.RECT));
                    PdfContentByte pdfcontentbyte = getOverContent(i);
                    pdfcontentbyte.setLiteral("Q ");
                    pdfcontentbyte.addTemplate(pdfappearance, rectangle.getLeft(), rectangle.getBottom());
                    pdfcontentbyte.setLiteral("q ");
                }
            }

            for(int k = 0; k < pdfarray.size(); k++)
            {
                PdfDictionary pdfdictionary1 = pdfarray.getAsDict(k);
                if(pdfdictionary1 != null && PdfName.FREETEXT.equals(pdfdictionary1.get(PdfName.SUBTYPE)))
                {
                    pdfarray.remove(k);
                    k--;
                }
            }

            if(pdfarray.isEmpty())
            {
                PdfReader.killIndirect(pdfdictionary.get(PdfName.ANNOTS));
                pdfdictionary.remove(PdfName.ANNOTS);
            }
        }

    }

    public PdfIndirectReference getPageReference(int i)
    {
        PRIndirectReference prindirectreference = reader.getPageOrigRef(i);
        if(prindirectreference == null)
            throw new IllegalArgumentException("Invalid page number " + i);
        else
            return prindirectreference;
    }

    public void addAnnotation(PdfAnnotation pdfannotation)
    {
        throw new RuntimeException("Unsupported in this context. Use PdfStamper.addAnnotation()");
    }

    void addDocumentField(PdfIndirectReference pdfindirectreference)
    {
        PdfDictionary pdfdictionary = reader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.ACROFORM), pdfdictionary);
        if(pdfdictionary1 == null)
        {
            pdfdictionary1 = new PdfDictionary();
            pdfdictionary.put(PdfName.ACROFORM, pdfdictionary1);
            markUsed(pdfdictionary);
        }
        PdfArray pdfarray = (PdfArray)PdfReader.getPdfObject(pdfdictionary1.get(PdfName.FIELDS), pdfdictionary1);
        if(pdfarray == null)
        {
            pdfarray = new PdfArray();
            pdfdictionary1.put(PdfName.FIELDS, pdfarray);
            markUsed(pdfdictionary1);
        }
        if(!pdfdictionary1.contains(PdfName.DA))
        {
            pdfdictionary1.put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
            markUsed(pdfdictionary1);
        }
        pdfarray.add(pdfindirectreference);
        markUsed(pdfarray);
    }

    void addFieldResources()
        throws IOException
    {
        if(fieldTemplates.isEmpty())
            return;
        PdfDictionary pdfdictionary = reader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.ACROFORM), pdfdictionary);
        if(pdfdictionary1 == null)
        {
            pdfdictionary1 = new PdfDictionary();
            pdfdictionary.put(PdfName.ACROFORM, pdfdictionary1);
            markUsed(pdfdictionary);
        }
        PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary1.get(PdfName.DR), pdfdictionary1);
        if(pdfdictionary2 == null)
        {
            pdfdictionary2 = new PdfDictionary();
            pdfdictionary1.put(PdfName.DR, pdfdictionary2);
            markUsed(pdfdictionary1);
        }
        markUsed(pdfdictionary2);
        PdfTemplate pdftemplate;
        for(Iterator iterator = fieldTemplates.keySet().iterator(); iterator.hasNext(); PdfFormField.mergeResources(pdfdictionary2, (PdfDictionary)pdftemplate.getResources(), this))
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
        if(pdfdictionary1.get(PdfName.DA) == null)
        {
            pdfdictionary1.put(PdfName.DA, new PdfString("/Helv 0 Tf 0 g "));
            markUsed(pdfdictionary1);
        }
    }

    void expandFields(PdfFormField pdfformfield, ArrayList arraylist)
    {
        arraylist.add(pdfformfield);
        ArrayList arraylist1 = pdfformfield.getKids();
        if(arraylist1 != null)
        {
            for(int i = 0; i < arraylist1.size(); i++)
                expandFields((PdfFormField)arraylist1.get(i), arraylist);

        }
    }

    void addAnnotation(PdfAnnotation pdfannotation, PdfDictionary pdfdictionary)
    {
        ArrayList arraylist;
        PdfFormField pdfformfield;
        try
        {
            arraylist = new ArrayList();
            if(!pdfannotation.isForm())
                break MISSING_BLOCK_LABEL_50;
            fieldsAdded = true;
            getAcroFields();
            pdfformfield = (PdfFormField)pdfannotation;
            if(pdfformfield.getParent() != null)
                return;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        expandFields(pdfformfield, arraylist);
        break MISSING_BLOCK_LABEL_56;
        arraylist.add(pdfannotation);
        for(int i = 0; i < arraylist.size(); i++)
        {
            pdfannotation = (PdfAnnotation)arraylist.get(i);
            if(pdfannotation.getPlaceInPage() > 0)
                pdfdictionary = reader.getPageN(pdfannotation.getPlaceInPage());
            if(pdfannotation.isForm())
            {
                if(!pdfannotation.isUsed())
                {
                    HashMap hashmap = pdfannotation.getTemplates();
                    if(hashmap != null)
                        fieldTemplates.putAll(hashmap);
                }
                PdfFormField pdfformfield1 = (PdfFormField)pdfannotation;
                if(pdfformfield1.getParent() == null)
                    addDocumentField(pdfformfield1.getIndRef());
            }
            if(pdfannotation.isAnnotation())
            {
                PdfObject pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.ANNOTS), pdfdictionary);
                PdfArray pdfarray = null;
                if(pdfobject == null || !pdfobject.isArray())
                {
                    pdfarray = new PdfArray();
                    pdfdictionary.put(PdfName.ANNOTS, pdfarray);
                    markUsed(pdfdictionary);
                } else
                {
                    pdfarray = (PdfArray)pdfobject;
                }
                pdfarray.add(pdfannotation.getIndRef());
                markUsed(pdfarray);
                if(!pdfannotation.isUsed())
                {
                    PdfRectangle pdfrectangle = (PdfRectangle)pdfannotation.get(PdfName.RECT);
                    if(pdfrectangle != null && (pdfrectangle.left() != 0.0F || pdfrectangle.right() != 0.0F || pdfrectangle.top() != 0.0F || pdfrectangle.bottom() != 0.0F))
                    {
                        int j = reader.getPageRotation(pdfdictionary);
                        Rectangle rectangle = reader.getPageSizeWithRotation(pdfdictionary);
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
                addToBody(pdfannotation, pdfannotation.getIndRef());
            }
        }

        break MISSING_BLOCK_LABEL_556;
    }

    void addAnnotation(PdfAnnotation pdfannotation, int i)
    {
        pdfannotation.setPage(i);
        addAnnotation(pdfannotation, reader.getPageN(i));
    }

    private void outlineTravel(PRIndirectReference prindirectreference)
    {
        PdfDictionary pdfdictionary;
        for(; prindirectreference != null; prindirectreference = (PRIndirectReference)pdfdictionary.get(PdfName.NEXT))
        {
            pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(prindirectreference);
            PRIndirectReference prindirectreference1 = (PRIndirectReference)pdfdictionary.get(PdfName.FIRST);
            if(prindirectreference1 != null)
                outlineTravel(prindirectreference1);
            PdfReader.killIndirect(pdfdictionary.get(PdfName.DEST));
            PdfReader.killIndirect(pdfdictionary.get(PdfName.A));
            PdfReader.killIndirect(prindirectreference);
        }

    }

    void deleteOutlines()
    {
        PdfDictionary pdfdictionary = reader.getCatalog();
        PRIndirectReference prindirectreference = (PRIndirectReference)pdfdictionary.get(PdfName.OUTLINES);
        if(prindirectreference == null)
        {
            return;
        } else
        {
            outlineTravel(prindirectreference);
            PdfReader.killIndirect(prindirectreference);
            pdfdictionary.remove(PdfName.OUTLINES);
            markUsed(pdfdictionary);
            return;
        }
    }

    void setJavaScript()
        throws IOException
    {
        HashMap hashmap = pdf.getDocumentLevelJS();
        if(hashmap.isEmpty())
            return;
        PdfDictionary pdfdictionary = reader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.NAMES), pdfdictionary);
        if(pdfdictionary1 == null)
        {
            pdfdictionary1 = new PdfDictionary();
            pdfdictionary.put(PdfName.NAMES, pdfdictionary1);
            markUsed(pdfdictionary);
        }
        markUsed(pdfdictionary1);
        PdfDictionary pdfdictionary2 = PdfNameTree.writeTree(hashmap, this);
        pdfdictionary1.put(PdfName.JAVASCRIPT, addToBody(pdfdictionary2).getIndirectReference());
    }

    void addFileAttachments()
        throws IOException
    {
        HashMap hashmap = pdf.getDocumentFileAttachment();
        if(hashmap.isEmpty())
            return;
        PdfDictionary pdfdictionary = reader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.NAMES), pdfdictionary);
        if(pdfdictionary1 == null)
        {
            pdfdictionary1 = new PdfDictionary();
            pdfdictionary.put(PdfName.NAMES, pdfdictionary1);
            markUsed(pdfdictionary);
        }
        markUsed(pdfdictionary1);
        HashMap hashmap1 = PdfNameTree.readTree((PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.EMBEDDEDFILES)));
        java.util.Map.Entry entry;
        String s1;
        for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext(); hashmap1.put(s1, entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            String s = (String)entry.getKey();
            int i = 0;
            for(s1 = s; hashmap1.containsKey(s1); s1 = s1 + " " + i)
                i++;

        }

        PdfDictionary pdfdictionary2 = PdfNameTree.writeTree(hashmap1, this);
        pdfdictionary1.put(PdfName.EMBEDDEDFILES, addToBody(pdfdictionary2).getIndirectReference());
    }

    void makePackage(PdfCollection pdfcollection)
    {
        PdfDictionary pdfdictionary = reader.getCatalog();
        pdfdictionary.put(PdfName.COLLECTION, pdfcollection);
    }

    void setOutlines()
        throws IOException
    {
        if(newBookmarks == null)
            return;
        deleteOutlines();
        if(newBookmarks.isEmpty())
        {
            return;
        } else
        {
            PdfDictionary pdfdictionary = reader.getCatalog();
            boolean flag = pdfdictionary.get(PdfName.DESTS) != null;
            writeOutlines(pdfdictionary, flag);
            markUsed(pdfdictionary);
            return;
        }
    }

    public void setViewerPreferences(int i)
    {
        useVp = true;
        viewerPreferences.setViewerPreferences(i);
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        useVp = true;
        viewerPreferences.addViewerPreference(pdfname, pdfobject);
    }

    public void setSigFlags(int i)
    {
        sigFlags |= i;
    }

    public void setPageAction(PdfName pdfname, PdfAction pdfaction)
        throws PdfException
    {
        throw new UnsupportedOperationException("Use setPageAction(PdfName actionType, PdfAction action, int page)");
    }

    void setPageAction(PdfName pdfname, PdfAction pdfaction, int i)
        throws PdfException
    {
        if(!pdfname.equals(PAGE_OPEN) && !pdfname.equals(PAGE_CLOSE))
            throw new PdfException("Invalid page additional action type: " + pdfname.toString());
        PdfDictionary pdfdictionary = reader.getPageN(i);
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.AA), pdfdictionary);
        if(pdfdictionary1 == null)
        {
            pdfdictionary1 = new PdfDictionary();
            pdfdictionary.put(PdfName.AA, pdfdictionary1);
            markUsed(pdfdictionary);
        }
        pdfdictionary1.put(pdfname, pdfaction);
        markUsed(pdfdictionary1);
    }

    public void setDuration(int i)
    {
        throw new UnsupportedOperationException("Use setPageAction(PdfName actionType, PdfAction action, int page)");
    }

    public void setTransition(PdfTransition pdftransition)
    {
        throw new UnsupportedOperationException("Use setPageAction(PdfName actionType, PdfAction action, int page)");
    }

    void setDuration(int i, int j)
    {
        PdfDictionary pdfdictionary = reader.getPageN(j);
        if(i < 0)
            pdfdictionary.remove(PdfName.DUR);
        else
            pdfdictionary.put(PdfName.DUR, new PdfNumber(i));
        markUsed(pdfdictionary);
    }

    void setTransition(PdfTransition pdftransition, int i)
    {
        PdfDictionary pdfdictionary = reader.getPageN(i);
        if(pdftransition == null)
            pdfdictionary.remove(PdfName.TRANS);
        else
            pdfdictionary.put(PdfName.TRANS, pdftransition.getTransitionDictionary());
        markUsed(pdfdictionary);
    }

    protected void markUsed(PdfObject pdfobject)
    {
        if(append && pdfobject != null)
        {
            PdfIndirectReference pdfindirectreference = null;
            if(pdfobject.type() == 10)
                pdfindirectreference = (PdfIndirectReference)pdfobject;
            else
                pdfindirectreference = pdfobject.getIndRef();
            if(pdfindirectreference != null)
                marked.put(pdfindirectreference.getNumber(), 1);
        }
    }

    protected void markUsed(int i)
    {
        if(append)
            marked.put(i, 1);
    }

    boolean isAppend()
    {
        return append;
    }

    public void setAdditionalAction(PdfName pdfname, PdfAction pdfaction)
        throws PdfException
    {
        if(!pdfname.equals(DOCUMENT_CLOSE) && !pdfname.equals(WILL_SAVE) && !pdfname.equals(DID_SAVE) && !pdfname.equals(WILL_PRINT) && !pdfname.equals(DID_PRINT))
            throw new PdfException("Invalid additional action type: " + pdfname.toString());
        PdfDictionary pdfdictionary = reader.getCatalog().getAsDict(PdfName.AA);
        if(pdfdictionary == null)
        {
            if(pdfaction == null)
                return;
            pdfdictionary = new PdfDictionary();
            reader.getCatalog().put(PdfName.AA, pdfdictionary);
        }
        markUsed(pdfdictionary);
        if(pdfaction == null)
            pdfdictionary.remove(pdfname);
        else
            pdfdictionary.put(pdfname, pdfaction);
    }

    public void setOpenAction(PdfAction pdfaction)
    {
        openAction = pdfaction;
    }

    public void setOpenAction(String s)
    {
        throw new UnsupportedOperationException("Open actions by name are not supported.");
    }

    public void setThumbnail(Image image)
    {
        throw new UnsupportedOperationException("Use PdfStamper.setThumbnail().");
    }

    void setThumbnail(Image image, int i)
        throws PdfException, DocumentException
    {
        PdfIndirectReference pdfindirectreference = getImageReference(addDirectImageSimple(image));
        reader.resetReleasePage();
        PdfDictionary pdfdictionary = reader.getPageN(i);
        pdfdictionary.put(PdfName.THUMB, pdfindirectreference);
        reader.resetReleasePage();
    }

    public PdfContentByte getDirectContentUnder()
    {
        throw new UnsupportedOperationException("Use PdfStamper.getUnderContent() or PdfStamper.getOverContent()");
    }

    public PdfContentByte getDirectContent()
    {
        throw new UnsupportedOperationException("Use PdfStamper.getUnderContent() or PdfStamper.getOverContent()");
    }

    protected void readOCProperties()
    {
        if(!documentOCG.isEmpty())
            return;
        PdfDictionary pdfdictionary = reader.getCatalog().getAsDict(PdfName.OCPROPERTIES);
        if(pdfdictionary == null)
            return;
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.OCGS);
        HashMap hashmap = new HashMap();
        PdfIndirectReference pdfindirectreference;
        PdfLayer pdflayer;
        for(java.util.ListIterator listiterator = pdfarray.listIterator(); listiterator.hasNext(); hashmap.put(pdfindirectreference.toString(), pdflayer))
        {
            pdfindirectreference = (PdfIndirectReference)listiterator.next();
            pdflayer = new PdfLayer(null);
            pdflayer.setRef(pdfindirectreference);
            pdflayer.setOnPanel(false);
            pdflayer.merge((PdfDictionary)PdfReader.getPdfObject(pdfindirectreference));
        }

        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.D);
        PdfArray pdfarray1 = pdfdictionary1.getAsArray(PdfName.OFF);
        if(pdfarray1 != null)
        {
            PdfLayer pdflayer1;
            for(java.util.ListIterator listiterator1 = pdfarray1.listIterator(); listiterator1.hasNext(); pdflayer1.setOn(false))
            {
                PdfIndirectReference pdfindirectreference1 = (PdfIndirectReference)listiterator1.next();
                pdflayer1 = (PdfLayer)hashmap.get(pdfindirectreference1.toString());
            }

        }
        PdfArray pdfarray2 = pdfdictionary1.getAsArray(PdfName.ORDER);
        if(pdfarray2 != null)
            addOrder(null, pdfarray2, hashmap);
        documentOCG.addAll(hashmap.values());
        OCGRadioGroup = pdfdictionary1.getAsArray(PdfName.RBGROUPS);
        OCGLocked = pdfdictionary1.getAsArray(PdfName.LOCKED);
    }

    private void addOrder(PdfLayer pdflayer, PdfArray pdfarray, Map map)
    {
        for(int i = 0; i < pdfarray.size(); i++)
        {
            PdfObject pdfobject = pdfarray.getPdfObject(i);
            if(pdfobject.isIndirect())
            {
                PdfLayer pdflayer1 = (PdfLayer)map.get(pdfobject.toString());
                pdflayer1.setOnPanel(true);
                registerLayer(pdflayer1);
                if(pdflayer != null)
                    pdflayer.addChild(pdflayer1);
                if(pdfarray.size() > i + 1 && pdfarray.getPdfObject(i + 1).isArray())
                {
                    i++;
                    addOrder(pdflayer1, (PdfArray)pdfarray.getPdfObject(i), map);
                }
                continue;
            }
            if(!pdfobject.isArray())
                continue;
            PdfArray pdfarray1 = (PdfArray)pdfobject;
            if(pdfarray1.isEmpty())
                return;
            pdfobject = pdfarray1.getPdfObject(0);
            if(pdfobject.isString())
            {
                PdfLayer pdflayer2 = new PdfLayer(pdfobject.toString());
                pdflayer2.setOnPanel(true);
                registerLayer(pdflayer2);
                if(pdflayer != null)
                    pdflayer.addChild(pdflayer2);
                PdfArray pdfarray2 = new PdfArray();
                for(java.util.ListIterator listiterator = pdfarray1.listIterator(); listiterator.hasNext(); pdfarray2.add((PdfObject)listiterator.next()));
                addOrder(pdflayer2, pdfarray2, map);
            } else
            {
                addOrder(pdflayer, (PdfArray)pdfobject, map);
            }
        }

    }

    public Map getPdfLayers()
    {
        if(documentOCG.isEmpty())
            readOCProperties();
        HashMap hashmap = new HashMap();
        PdfLayer pdflayer;
        String s;
        for(Iterator iterator = documentOCG.iterator(); iterator.hasNext(); hashmap.put(s, pdflayer))
        {
            pdflayer = (PdfLayer)iterator.next();
            if(pdflayer.getTitle() == null)
                s = pdflayer.getAsString(PdfName.NAME).toString();
            else
                s = pdflayer.getTitle();
            if(!hashmap.containsKey(s))
                continue;
            int i = 2;
            String s1;
            for(s1 = s + "(" + i + ")"; hashmap.containsKey(s1); s1 = s + "(" + i + ")")
                i++;

            s = s1;
        }

        return hashmap;
    }

    HashMap readers2intrefs;
    HashMap readers2file;
    RandomAccessFileOrArray file;
    PdfReader reader;
    IntHashtable myXref;
    HashMap pagesToContent;
    boolean closed;
    private boolean rotateContents;
    protected AcroFields acroFields;
    protected boolean flat;
    protected boolean flatFreeText;
    protected int namePtr[] = {
        0
    };
    protected HashSet partialFlattening;
    protected boolean useVp;
    protected PdfViewerPreferencesImp viewerPreferences;
    protected HashMap fieldTemplates;
    protected boolean fieldsAdded;
    protected int sigFlags;
    protected boolean append;
    protected IntHashtable marked;
    protected int initialXrefSize;
    protected PdfAction openAction;
}
