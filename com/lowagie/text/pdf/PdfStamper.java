// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.collection.PdfCollection;
import com.lowagie.text.pdf.interfaces.PdfEncryptionSettings;
import com.lowagie.text.pdf.interfaces.PdfViewerPreferences;
import java.io.*;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStamperImp, PdfLiteral, PdfString, PdfDictionary, 
//            ByteBuffer, PdfSignatureAppearance, PdfException, PdfName, 
//            PdfSigGenericPKCS, PdfPKCS7, PdfReader, PdfFormField, 
//            PdfAcroForm, PdfEncodings, PdfFileSpecification, PdfContentByte, 
//            PdfImportedPage, PdfWriter, AcroFields, PdfAnnotation, 
//            FdfReader, PdfObject, PdfAction, PdfTransition

public class PdfStamper
    implements PdfViewerPreferences, PdfEncryptionSettings
{

    public PdfStamper(PdfReader pdfreader, OutputStream outputstream)
        throws DocumentException, IOException
    {
        stamper = new PdfStamperImp(pdfreader, outputstream, '\0', false);
    }

    public PdfStamper(PdfReader pdfreader, OutputStream outputstream, char c)
        throws DocumentException, IOException
    {
        stamper = new PdfStamperImp(pdfreader, outputstream, c, false);
    }

    public PdfStamper(PdfReader pdfreader, OutputStream outputstream, char c, boolean flag)
        throws DocumentException, IOException
    {
        stamper = new PdfStamperImp(pdfreader, outputstream, c, flag);
    }

    public HashMap getMoreInfo()
    {
        return moreInfo;
    }

    public void setMoreInfo(HashMap hashmap)
    {
        moreInfo = hashmap;
    }

    public void replacePage(PdfReader pdfreader, int i, int j)
    {
        stamper.replacePage(pdfreader, i, j);
    }

    public void insertPage(int i, Rectangle rectangle)
    {
        stamper.insertPage(i, rectangle);
    }

    public PdfSignatureAppearance getSignatureAppearance()
    {
        return sigApp;
    }

    public void close()
        throws DocumentException, IOException
    {
        if(!hasSignature)
        {
            stamper.close(moreInfo);
            return;
        }
        sigApp.preClose();
        PdfSigGenericPKCS pdfsiggenericpkcs = sigApp.getSigStandard();
        PdfLiteral pdfliteral = (PdfLiteral)pdfsiggenericpkcs.get(PdfName.CONTENTS);
        int i = (pdfliteral.getPosLength() - 2) / 2;
        byte abyte0[] = new byte[8192];
        InputStream inputstream = sigApp.getRangeStream();
        int j;
        try
        {
            while((j = inputstream.read(abyte0)) > 0) 
                pdfsiggenericpkcs.getSigner().update(abyte0, 0, j);
        }
        catch(SignatureException signatureexception)
        {
            throw new ExceptionConverter(signatureexception);
        }
        abyte0 = new byte[i];
        byte abyte1[] = pdfsiggenericpkcs.getSignerContents();
        System.arraycopy(abyte1, 0, abyte0, 0, abyte1.length);
        PdfString pdfstring = new PdfString(abyte0);
        pdfstring.setHexWriting(true);
        PdfDictionary pdfdictionary = new PdfDictionary();
        pdfdictionary.put(PdfName.CONTENTS, pdfstring);
        sigApp.close(pdfdictionary);
        stamper.reader.close();
    }

    public PdfContentByte getUnderContent(int i)
    {
        return stamper.getUnderContent(i);
    }

    public PdfContentByte getOverContent(int i)
    {
        return stamper.getOverContent(i);
    }

    public boolean isRotateContents()
    {
        return stamper.isRotateContents();
    }

    public void setRotateContents(boolean flag)
    {
        stamper.setRotateContents(flag);
    }

    public void setEncryption(byte abyte0[], byte abyte1[], int i, boolean flag)
        throws DocumentException
    {
        if(stamper.isAppend())
            throw new DocumentException("Append mode does not support changing the encryption status.");
        if(stamper.isContentWritten())
        {
            throw new DocumentException("Content was already written to the output.");
        } else
        {
            stamper.setEncryption(abyte0, abyte1, i, flag ? 1 : 0);
            return;
        }
    }

    public void setEncryption(byte abyte0[], byte abyte1[], int i, int j)
        throws DocumentException
    {
        if(stamper.isAppend())
            throw new DocumentException("Append mode does not support changing the encryption status.");
        if(stamper.isContentWritten())
        {
            throw new DocumentException("Content was already written to the output.");
        } else
        {
            stamper.setEncryption(abyte0, abyte1, i, j);
            return;
        }
    }

    public void setEncryption(boolean flag, String s, String s1, int i)
        throws DocumentException
    {
        setEncryption(DocWriter.getISOBytes(s), DocWriter.getISOBytes(s1), i, flag);
    }

    public void setEncryption(int i, String s, String s1, int j)
        throws DocumentException
    {
        setEncryption(DocWriter.getISOBytes(s), DocWriter.getISOBytes(s1), j, i);
    }

    public void setEncryption(Certificate acertificate[], int ai[], int i)
        throws DocumentException
    {
        if(stamper.isAppend())
            throw new DocumentException("Append mode does not support changing the encryption status.");
        if(stamper.isContentWritten())
        {
            throw new DocumentException("Content was already written to the output.");
        } else
        {
            stamper.setEncryption(acertificate, ai, i);
            return;
        }
    }

    public PdfImportedPage getImportedPage(PdfReader pdfreader, int i)
    {
        return stamper.getImportedPage(pdfreader, i);
    }

    public PdfWriter getWriter()
    {
        return stamper;
    }

    public PdfReader getReader()
    {
        return stamper.reader;
    }

    public AcroFields getAcroFields()
    {
        return stamper.getAcroFields();
    }

    public void setFormFlattening(boolean flag)
    {
        stamper.setFormFlattening(flag);
    }

    public void setFreeTextFlattening(boolean flag)
    {
        stamper.setFreeTextFlattening(flag);
    }

    public void addAnnotation(PdfAnnotation pdfannotation, int i)
    {
        stamper.addAnnotation(pdfannotation, i);
    }

    public PdfFormField addSignature(String s, int i, float f, float f1, float f2, float f3)
    {
        PdfAcroForm pdfacroform = stamper.getAcroForm();
        PdfFormField pdfformfield = PdfFormField.createSignature(stamper);
        pdfacroform.setSignatureParams(pdfformfield, s, f, f1, f2, f3);
        pdfacroform.drawSignatureAppearences(pdfformfield, f, f1, f2, f3);
        addAnnotation(pdfformfield, i);
        return pdfformfield;
    }

    public void addComments(FdfReader fdfreader)
        throws IOException
    {
        stamper.addComments(fdfreader);
    }

    public void setOutlines(List list)
    {
        stamper.setOutlines(list);
    }

    public void setThumbnail(Image image, int i)
        throws PdfException, DocumentException
    {
        stamper.setThumbnail(image, i);
    }

    public boolean partialFormFlattening(String s)
    {
        return stamper.partialFormFlattening(s);
    }

    public void addJavaScript(String s)
    {
        stamper.addJavaScript(s, !PdfEncodings.isPdfDocEncoding(s));
    }

    public void addFileAttachment(String s, byte abyte0[], String s1, String s2)
        throws IOException
    {
        addFileAttachment(s, PdfFileSpecification.fileEmbedded(stamper, s1, s2, abyte0));
    }

    public void addFileAttachment(String s, PdfFileSpecification pdffilespecification)
        throws IOException
    {
        stamper.addFileAttachment(s, pdffilespecification);
    }

    public void makePackage(PdfName pdfname)
    {
        PdfCollection pdfcollection = new PdfCollection(0);
        pdfcollection.put(PdfName.VIEW, pdfname);
        stamper.makePackage(pdfcollection);
    }

    public void makePackage(PdfCollection pdfcollection)
    {
        stamper.makePackage(pdfcollection);
    }

    public void setViewerPreferences(int i)
    {
        stamper.setViewerPreferences(i);
    }

    public void addViewerPreference(PdfName pdfname, PdfObject pdfobject)
    {
        stamper.addViewerPreference(pdfname, pdfobject);
    }

    public void setXmpMetadata(byte abyte0[])
    {
        stamper.setXmpMetadata(abyte0);
    }

    public boolean isFullCompression()
    {
        return stamper.isFullCompression();
    }

    public void setFullCompression()
    {
        if(stamper.isAppend())
        {
            return;
        } else
        {
            stamper.setFullCompression();
            return;
        }
    }

    public void setPageAction(PdfName pdfname, PdfAction pdfaction, int i)
        throws PdfException
    {
        stamper.setPageAction(pdfname, pdfaction, i);
    }

    public void setDuration(int i, int j)
    {
        stamper.setDuration(i, j);
    }

    public void setTransition(PdfTransition pdftransition, int i)
    {
        stamper.setTransition(pdftransition, i);
    }

    public static PdfStamper createSignature(PdfReader pdfreader, OutputStream outputstream, char c, File file, boolean flag)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper;
        if(file == null)
        {
            ByteBuffer bytebuffer = new ByteBuffer();
            pdfstamper = new PdfStamper(pdfreader, bytebuffer, c, flag);
            pdfstamper.sigApp = new PdfSignatureAppearance(pdfstamper.stamper);
            pdfstamper.sigApp.setSigout(bytebuffer);
        } else
        {
            if(file.isDirectory())
                file = File.createTempFile("pdf", null, file);
            FileOutputStream fileoutputstream = new FileOutputStream(file);
            pdfstamper = new PdfStamper(pdfreader, fileoutputstream, c, flag);
            pdfstamper.sigApp = new PdfSignatureAppearance(pdfstamper.stamper);
            pdfstamper.sigApp.setTempFile(file);
        }
        pdfstamper.sigApp.setOriginalout(outputstream);
        pdfstamper.sigApp.setStamper(pdfstamper);
        pdfstamper.hasSignature = true;
        PdfDictionary pdfdictionary = pdfreader.getCatalog();
        PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObject(pdfdictionary.get(PdfName.ACROFORM), pdfdictionary);
        if(pdfdictionary1 != null)
        {
            pdfdictionary1.remove(PdfName.NEEDAPPEARANCES);
            pdfstamper.stamper.markUsed(pdfdictionary1);
        }
        return pdfstamper;
    }

    public static PdfStamper createSignature(PdfReader pdfreader, OutputStream outputstream, char c)
        throws DocumentException, IOException
    {
        return createSignature(pdfreader, outputstream, c, null, false);
    }

    public static PdfStamper createSignature(PdfReader pdfreader, OutputStream outputstream, char c, File file)
        throws DocumentException, IOException
    {
        return createSignature(pdfreader, outputstream, c, file, false);
    }

    public Map getPdfLayers()
    {
        return stamper.getPdfLayers();
    }

    protected PdfStamperImp stamper;
    private HashMap moreInfo;
    private boolean hasSignature;
    private PdfSignatureAppearance sigApp;
}
