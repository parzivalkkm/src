// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.*;
import java.security.PrivateKey;
import java.security.cert.*;
import java.text.SimpleDateFormat;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfTemplate, PdfName, ColumnText, PdfNumber, 
//            PdfDictionary, PdfDate, PdfString, PdfLiteral, 
//            ByteBuffer, PdfArray, PdfStamperImp, AcroFields, 
//            PdfReader, PdfPKCS7, PdfObject, PdfFormField, 
//            PdfAnnotation, PdfSigGenericPKCS, PdfStamper

public class PdfSignatureAppearance
{
    public static interface SignatureEvent
    {

        public abstract void getSignatureDictionary(PdfDictionary pdfdictionary);
    }

    private static class RangeStream extends InputStream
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
            if(rangePosition >= range[range.length - 2] + range[range.length - 1])
                return -1;
            for(int k = 0; k < range.length; k += 2)
            {
                int l = range[k];
                int i1 = l + range[k + 1];
                if(rangePosition < l)
                    rangePosition = l;
                if(rangePosition >= l && rangePosition < i1)
                {
                    int j1 = Math.min(j, i1 - rangePosition);
                    if(raf == null)
                    {
                        System.arraycopy(bout, rangePosition, abyte0, i, j1);
                    } else
                    {
                        raf.seek(rangePosition);
                        raf.readFully(abyte0, i, j1);
                    }
                    rangePosition += j1;
                    return j1;
                }
            }

            return -1;
        }

        private byte b[];
        private RandomAccessFile raf;
        private byte bout[];
        private int range[];
        private int rangePosition;

        private RangeStream(RandomAccessFile randomaccessfile, byte abyte0[], int ai[])
        {
            b = new byte[1];
            rangePosition = 0;
            raf = randomaccessfile;
            bout = abyte0;
            range = ai;
        }

    }


    PdfSignatureAppearance(PdfStamperImp pdfstamperimp)
    {
        app = new PdfTemplate[5];
        page = 1;
        preClosed = false;
        render = 0;
        signatureGraphic = null;
        runDirection = 1;
        certificationLevel = 0;
        writer = pdfstamperimp;
        signDate = new GregorianCalendar();
        fieldName = getNewSigName();
    }

    public int getRender()
    {
        return render;
    }

    public void setRender(int i)
    {
        render = i;
    }

    public Image getSignatureGraphic()
    {
        return signatureGraphic;
    }

    public void setSignatureGraphic(Image image1)
    {
        signatureGraphic = image1;
    }

    public void setLayer2Text(String s)
    {
        layer2Text = s;
    }

    public String getLayer2Text()
    {
        return layer2Text;
    }

    public void setLayer4Text(String s)
    {
        layer4Text = s;
    }

    public String getLayer4Text()
    {
        return layer4Text;
    }

    public Rectangle getRect()
    {
        return rect;
    }

    public boolean isInvisible()
    {
        return rect == null || rect.getWidth() == 0.0F || rect.getHeight() == 0.0F;
    }

    public void setCrypto(PrivateKey privatekey, Certificate acertificate[], CRL acrl[], PdfName pdfname)
    {
        privKey = privatekey;
        certChain = acertificate;
        crlList = acrl;
        filter = pdfname;
    }

    public void setVisibleSignature(Rectangle rectangle, int i, String s)
    {
        if(s != null)
        {
            if(s.indexOf('.') >= 0)
                throw new IllegalArgumentException("Field names cannot contain a dot.");
            AcroFields acrofields = writer.getAcroFields();
            AcroFields.Item item = acrofields.getFieldItem(s);
            if(item != null)
                throw new IllegalArgumentException("The field " + s + " already exists.");
            fieldName = s;
        }
        if(i < 1 || i > writer.reader.getNumberOfPages())
        {
            throw new IllegalArgumentException("Invalid page number: " + i);
        } else
        {
            pageRect = new Rectangle(rectangle);
            pageRect.normalize();
            rect = new Rectangle(pageRect.getWidth(), pageRect.getHeight());
            page = i;
            newField = true;
            return;
        }
    }

    public void setVisibleSignature(String s)
    {
        AcroFields acrofields = writer.getAcroFields();
        AcroFields.Item item = acrofields.getFieldItem(s);
        if(item == null)
            throw new IllegalArgumentException("The field " + s + " does not exist.");
        PdfDictionary pdfdictionary = item.getMerged(0);
        if(!PdfName.SIG.equals(PdfReader.getPdfObject(pdfdictionary.get(PdfName.FT))))
            throw new IllegalArgumentException("The field " + s + " is not a signature field.");
        fieldName = s;
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.RECT);
        float f = pdfarray.getAsNumber(0).floatValue();
        float f1 = pdfarray.getAsNumber(1).floatValue();
        float f2 = pdfarray.getAsNumber(2).floatValue();
        float f3 = pdfarray.getAsNumber(3).floatValue();
        pageRect = new Rectangle(f, f1, f2, f3);
        pageRect.normalize();
        page = item.getPage(0).intValue();
        int i = writer.reader.getPageRotation(page);
        Rectangle rectangle = writer.reader.getPageSizeWithRotation(page);
        switch(i)
        {
        case 90: // 'Z'
            pageRect = new Rectangle(pageRect.getBottom(), rectangle.getTop() - pageRect.getLeft(), pageRect.getTop(), rectangle.getTop() - pageRect.getRight());
            break;

        case 180: 
            pageRect = new Rectangle(rectangle.getRight() - pageRect.getLeft(), rectangle.getTop() - pageRect.getBottom(), rectangle.getRight() - pageRect.getRight(), rectangle.getTop() - pageRect.getTop());
            break;

        case 270: 
            pageRect = new Rectangle(rectangle.getRight() - pageRect.getBottom(), pageRect.getLeft(), rectangle.getRight() - pageRect.getTop(), pageRect.getRight());
            break;
        }
        if(i != 0)
            pageRect.normalize();
        rect = new Rectangle(pageRect.getWidth(), pageRect.getHeight());
    }

    public PdfTemplate getLayer(int i)
    {
        if(i < 0 || i >= app.length)
            return null;
        PdfTemplate pdftemplate = app[i];
        if(pdftemplate == null)
        {
            pdftemplate = app[i] = new PdfTemplate(writer);
            pdftemplate.setBoundingBox(rect);
            writer.addDirectTemplateSimple(pdftemplate, new PdfName("n" + i));
        }
        return pdftemplate;
    }

    public PdfTemplate getTopLayer()
    {
        if(frm == null)
        {
            frm = new PdfTemplate(writer);
            frm.setBoundingBox(rect);
            writer.addDirectTemplateSimple(frm, new PdfName("FRM"));
        }
        return frm;
    }

    public PdfTemplate getAppearance()
        throws DocumentException
    {
        if(isInvisible())
        {
            PdfTemplate pdftemplate = new PdfTemplate(writer);
            pdftemplate.setBoundingBox(new Rectangle(0.0F, 0.0F));
            writer.addDirectTemplateSimple(pdftemplate, null);
            return pdftemplate;
        }
        if(app[0] == null)
        {
            PdfTemplate pdftemplate1 = app[0] = new PdfTemplate(writer);
            pdftemplate1.setBoundingBox(new Rectangle(100F, 100F));
            writer.addDirectTemplateSimple(pdftemplate1, new PdfName("n0"));
            pdftemplate1.setLiteral("% DSBlank\n");
        }
        if(app[1] == null && !acro6Layers)
        {
            PdfTemplate pdftemplate2 = app[1] = new PdfTemplate(writer);
            pdftemplate2.setBoundingBox(new Rectangle(100F, 100F));
            writer.addDirectTemplateSimple(pdftemplate2, new PdfName("n1"));
            pdftemplate2.setLiteral("% DSUnknown\nq\n1 G\n1 g\n0.1 0 0 0.1 9 0 cm\n0 J 0 j 4 M []0 d\n1 i \n0 g\n313 292 m\n313 404 325 453 432 529 c\n478 561 504 597 504 645 c\n504 736 440 760 391 760 c\n286 760 271 681 265 626 c\n265 625 l\n100 625 l\n100 828 253 898 381 898 c\n451 898 679 878 679 650 c\n679 555 628 499 538 435 c\n488 399 467 376 467 292 c\n313 292 l\nh\n308 214 170 -164 re\nf\n0.44 G\n1.2 w\n1 1 0.4 rg\n287 318 m\n287 430 299 479 406 555 c\n451 587 478 623 478 671 c\n478 762 414 786 365 786 c\n260 786 245 707 239 652 c\n239 651 l\n74 651 l\n74 854 227 924 355 924 c\n425 924 653 904 653 676 c\n653 581 602 525 512 461 c\n462 425 441 402 441 318 c\n287 318 l\nh\n282 240 170 -164 re\nB\nQ\n");
        }
        if(app[2] == null)
        {
            String s;
            if(layer2Text == null)
            {
                StringBuffer stringbuffer = new StringBuffer();
                stringbuffer.append("Digitally signed by ").append(PdfPKCS7.getSubjectFields((X509Certificate)certChain[0]).getField("CN")).append('\n');
                SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss z");
                stringbuffer.append("Date: ").append(simpledateformat.format(signDate.getTime()));
                if(reason != null)
                    stringbuffer.append('\n').append("Reason: ").append(reason);
                if(location != null)
                    stringbuffer.append('\n').append("Location: ").append(location);
                s = stringbuffer.toString();
            } else
            {
                s = layer2Text;
            }
            PdfTemplate pdftemplate5 = app[2] = new PdfTemplate(writer);
            pdftemplate5.setBoundingBox(rect);
            writer.addDirectTemplateSimple(pdftemplate5, new PdfName("n2"));
            if(image != null)
                if(imageScale == 0.0F)
                {
                    pdftemplate5.addImage(image, rect.getWidth(), 0.0F, 0.0F, rect.getHeight(), 0.0F, 0.0F);
                } else
                {
                    float f = imageScale;
                    if(imageScale < 0.0F)
                        f = Math.min(rect.getWidth() / image.getWidth(), rect.getHeight() / image.getHeight());
                    float f2 = image.getWidth() * f;
                    float f5 = image.getHeight() * f;
                    float f7 = (rect.getWidth() - f2) / 2.0F;
                    float f9 = (rect.getHeight() - f5) / 2.0F;
                    pdftemplate5.addImage(image, f2, 0.0F, 0.0F, f5, f7, f9);
                }
            Font font1;
            if(layer2Font == null)
                font1 = new Font();
            else
                font1 = new Font(layer2Font);
            float f3 = font1.getSize();
            Rectangle rectangle1 = null;
            Rectangle rectangle3 = null;
            if(render == 1 || render == 2 && signatureGraphic != null)
            {
                rectangle3 = new Rectangle(2.0F, 2.0F, rect.getWidth() / 2.0F - 2.0F, rect.getHeight() - 2.0F);
                rectangle1 = new Rectangle(rect.getWidth() / 2.0F + 1.0F, 2.0F, rect.getWidth() - 1.0F, rect.getHeight() - 2.0F);
                if(rect.getHeight() > rect.getWidth())
                {
                    rectangle3 = new Rectangle(2.0F, rect.getHeight() / 2.0F, rect.getWidth() - 2.0F, rect.getHeight());
                    rectangle1 = new Rectangle(2.0F, 2.0F, rect.getWidth() - 2.0F, rect.getHeight() / 2.0F - 2.0F);
                }
            } else
            {
                rectangle1 = new Rectangle(2.0F, 2.0F, rect.getWidth() - 2.0F, rect.getHeight() * 0.7F - 2.0F);
            }
            if(render == 1)
            {
                String s2 = PdfPKCS7.getSubjectFields((X509Certificate)certChain[0]).getField("CN");
                Rectangle rectangle5 = new Rectangle(rectangle3.getWidth() - 2.0F, rectangle3.getHeight() - 2.0F);
                float f10 = fitText(font1, s2, rectangle5, -1F, runDirection);
                ColumnText columntext3 = new ColumnText(pdftemplate5);
                columntext3.setRunDirection(runDirection);
                columntext3.setSimpleColumn(new Phrase(s2, font1), rectangle3.getLeft(), rectangle3.getBottom(), rectangle3.getRight(), rectangle3.getTop(), f10, 0);
                columntext3.go();
            } else
            if(render == 2)
            {
                ColumnText columntext1 = new ColumnText(pdftemplate5);
                columntext1.setRunDirection(runDirection);
                columntext1.setSimpleColumn(rectangle3.getLeft(), rectangle3.getBottom(), rectangle3.getRight(), rectangle3.getTop(), 0.0F, 2);
                Image image1 = Image.getInstance(signatureGraphic);
                image1.scaleToFit(rectangle3.getWidth(), rectangle3.getHeight());
                Paragraph paragraph = new Paragraph();
                float f11 = 0.0F;
                float f12 = -image1.getScaledHeight() + 15F;
                f11 += (rectangle3.getWidth() - image1.getScaledWidth()) / 2.0F;
                f12 -= (rectangle3.getHeight() - image1.getScaledHeight()) / 2.0F;
                paragraph.add(new Chunk(image1, f11 + (rectangle3.getWidth() - image1.getScaledWidth()) / 2.0F, f12, false));
                columntext1.addElement(paragraph);
                columntext1.go();
            }
            if(f3 <= 0.0F)
            {
                Rectangle rectangle4 = new Rectangle(rectangle1.getWidth(), rectangle1.getHeight());
                f3 = fitText(font1, s, rectangle4, 12F, runDirection);
            }
            ColumnText columntext2 = new ColumnText(pdftemplate5);
            columntext2.setRunDirection(runDirection);
            columntext2.setSimpleColumn(new Phrase(s, font1), rectangle1.getLeft(), rectangle1.getBottom(), rectangle1.getRight(), rectangle1.getTop(), f3, 0);
            columntext2.go();
        }
        if(app[3] == null && !acro6Layers)
        {
            PdfTemplate pdftemplate3 = app[3] = new PdfTemplate(writer);
            pdftemplate3.setBoundingBox(new Rectangle(100F, 100F));
            writer.addDirectTemplateSimple(pdftemplate3, new PdfName("n3"));
            pdftemplate3.setLiteral("% DSBlank\n");
        }
        if(app[4] == null && !acro6Layers)
        {
            PdfTemplate pdftemplate4 = app[4] = new PdfTemplate(writer);
            pdftemplate4.setBoundingBox(new Rectangle(0.0F, rect.getHeight() * 0.7F, rect.getRight(), rect.getTop()));
            writer.addDirectTemplateSimple(pdftemplate4, new PdfName("n4"));
            Font font;
            if(layer2Font == null)
                font = new Font();
            else
                font = new Font(layer2Font);
            float f1 = font.getSize();
            String s1 = "Signature Not Verified";
            if(layer4Text != null)
                s1 = layer4Text;
            Rectangle rectangle2 = new Rectangle(rect.getWidth() - 4F, rect.getHeight() * 0.3F - 4F);
            f1 = fitText(font, s1, rectangle2, 15F, runDirection);
            ColumnText columntext = new ColumnText(pdftemplate4);
            columntext.setRunDirection(runDirection);
            columntext.setSimpleColumn(new Phrase(s1, font), 2.0F, 0.0F, rect.getWidth() - 2.0F, rect.getHeight() - 2.0F, f1, 0);
            columntext.go();
        }
        int i = writer.reader.getPageRotation(page);
        Rectangle rectangle = new Rectangle(rect);
        for(int j = i; j > 0; j -= 90)
            rectangle = rectangle.rotate();

        if(frm == null)
        {
            frm = new PdfTemplate(writer);
            frm.setBoundingBox(rectangle);
            writer.addDirectTemplateSimple(frm, new PdfName("FRM"));
            float f4 = Math.min(rect.getWidth(), rect.getHeight()) * 0.9F;
            float f6 = (rect.getWidth() - f4) / 2.0F;
            float f8 = (rect.getHeight() - f4) / 2.0F;
            f4 /= 100F;
            if(i == 90)
                frm.concatCTM(0.0F, 1.0F, -1F, 0.0F, rect.getHeight(), 0.0F);
            else
            if(i == 180)
                frm.concatCTM(-1F, 0.0F, 0.0F, -1F, rect.getWidth(), rect.getHeight());
            else
            if(i == 270)
                frm.concatCTM(0.0F, -1F, 1.0F, 0.0F, 0.0F, rect.getWidth());
            frm.addTemplate(app[0], 0.0F, 0.0F);
            if(!acro6Layers)
                frm.addTemplate(app[1], f4, 0.0F, 0.0F, f4, f6, f8);
            frm.addTemplate(app[2], 0.0F, 0.0F);
            if(!acro6Layers)
            {
                frm.addTemplate(app[3], f4, 0.0F, 0.0F, f4, f6, f8);
                frm.addTemplate(app[4], 0.0F, 0.0F);
            }
        }
        PdfTemplate pdftemplate6 = new PdfTemplate(writer);
        pdftemplate6.setBoundingBox(rectangle);
        writer.addDirectTemplateSimple(pdftemplate6, null);
        pdftemplate6.addTemplate(frm, 0.0F, 0.0F);
        return pdftemplate6;
    }

    public static float fitText(Font font, String s, Rectangle rectangle, float f, int i)
    {
        int k;
        float f1;
        float f2;
        float f3;
        float f4;
        int l1;
        try
        {
            ColumnText columntext = null;
            int j = 0;
            if(f <= 0.0F)
            {
                int l = 0;
                int i1 = 0;
                char ac[] = s.toCharArray();
                for(int j1 = 0; j1 < ac.length; j1++)
                {
                    if(ac[j1] == '\n')
                    {
                        i1++;
                        continue;
                    }
                    if(ac[j1] == '\r')
                        l++;
                }

                int k1 = Math.max(l, i1) + 1;
                f = Math.abs(rectangle.getHeight()) / (float)k1 - 0.001F;
            }
            font.setSize(f);
            Phrase phrase = new Phrase(s, font);
            columntext = new ColumnText(null);
            columntext.setSimpleColumn(phrase, rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), f, 0);
            columntext.setRunDirection(i);
            j = columntext.go(true);
            if((j & 1) != 0)
                return f;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        f1 = 0.1F;
        f2 = 0.0F;
        f3 = f;
        f4 = f;
        l1 = 0;
_L3:
        if(l1 >= 50)
            break MISSING_BLOCK_LABEL_308;
        f4 = (f2 + f3) / 2.0F;
        ColumnText columntext1 = new ColumnText(null);
        font.setSize(f4);
        columntext1.setSimpleColumn(new Phrase(s, font), rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), f4, 0);
        columntext1.setRunDirection(i);
        k = columntext1.go(true);
        if((k & 1) == 0) goto _L2; else goto _L1
_L1:
        if(f3 - f2 < f4 * f1)
            return f4;
        f2 = f4;
        break MISSING_BLOCK_LABEL_302;
_L2:
        f3 = f4;
        l1++;
          goto _L3
        return f4;
    }

    public void setExternalDigest(byte abyte0[], byte abyte1[], String s)
    {
        externalDigest = abyte0;
        externalRSAdata = abyte1;
        digestEncryptionAlgorithm = s;
    }

    public String getReason()
    {
        return reason;
    }

    public void setReason(String s)
    {
        reason = s;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String s)
    {
        location = s;
    }

    public String getProvider()
    {
        return provider;
    }

    public void setProvider(String s)
    {
        provider = s;
    }

    public PrivateKey getPrivKey()
    {
        return privKey;
    }

    public Certificate[] getCertChain()
    {
        return certChain;
    }

    public CRL[] getCrlList()
    {
        return crlList;
    }

    public PdfName getFilter()
    {
        return filter;
    }

    public boolean isNewField()
    {
        return newField;
    }

    public int getPage()
    {
        return page;
    }

    public String getFieldName()
    {
        return fieldName;
    }

    public Rectangle getPageRect()
    {
        return pageRect;
    }

    public Calendar getSignDate()
    {
        return signDate;
    }

    public void setSignDate(Calendar calendar)
    {
        signDate = calendar;
    }

    ByteBuffer getSigout()
    {
        return sigout;
    }

    void setSigout(ByteBuffer bytebuffer)
    {
        sigout = bytebuffer;
    }

    OutputStream getOriginalout()
    {
        return originalout;
    }

    void setOriginalout(OutputStream outputstream)
    {
        originalout = outputstream;
    }

    public File getTempFile()
    {
        return tempFile;
    }

    void setTempFile(File file)
    {
        tempFile = file;
    }

    public String getNewSigName()
    {
        AcroFields acrofields = writer.getAcroFields();
        String s = "Signature";
        int i = 0;
        boolean flag = false;
label0:
        do
        {
            if(flag)
                break;
            i++;
            String s1 = s + i;
            if(acrofields.getFieldItem(s1) != null)
                continue;
            s1 = s1 + ".";
            flag = true;
            Iterator iterator = acrofields.getFields().keySet().iterator();
            String s2;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                s2 = (String)iterator.next();
            } while(!s2.startsWith(s1));
            flag = false;
        } while(true);
        s = s + i;
        return s;
    }

    public void preClose()
        throws IOException, DocumentException
    {
        preClose(null);
    }

    public void preClose(HashMap hashmap)
        throws IOException, DocumentException
    {
        if(preClosed)
            throw new DocumentException("Document already pre closed.");
        preClosed = true;
        AcroFields acrofields = writer.getAcroFields();
        String s = getFieldName();
        boolean flag = !isInvisible() && !isNewField();
        PdfIndirectReference pdfindirectreference = writer.getPdfIndirectReference();
        writer.setSigFlags(3);
        if(flag)
        {
            PdfDictionary pdfdictionary = acrofields.getFieldItem(s).getWidget(0);
            writer.markUsed(pdfdictionary);
            pdfdictionary.put(PdfName.P, writer.getPageReference(getPage()));
            pdfdictionary.put(PdfName.V, pdfindirectreference);
            PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.F));
            int l = 0;
            if(pdfobject != null && pdfobject.isNumber())
                l = ((PdfNumber)pdfobject).intValue();
            l |= 0x80;
            pdfdictionary.put(PdfName.F, new PdfNumber(l));
            PdfDictionary pdfdictionary2 = new PdfDictionary();
            pdfdictionary2.put(PdfName.N, getAppearance().getIndirectReference());
            pdfdictionary.put(PdfName.AP, pdfdictionary2);
        } else
        {
            PdfFormField pdfformfield = PdfFormField.createSignature(writer);
            pdfformfield.setFieldName(s);
            pdfformfield.put(PdfName.V, pdfindirectreference);
            pdfformfield.setFlags(132);
            int j = getPage();
            if(!isInvisible())
                pdfformfield.setWidget(getPageRect(), null);
            else
                pdfformfield.setWidget(new Rectangle(0.0F, 0.0F), null);
            pdfformfield.setAppearance(PdfAnnotation.APPEARANCE_NORMAL, getAppearance());
            pdfformfield.setPage(j);
            writer.addAnnotation(pdfformfield, j);
        }
        exclusionLocations = new HashMap();
        if(cryptoDictionary == null)
        {
            if(PdfName.ADOBE_PPKLITE.equals(getFilter()))
                sigStandard = new PdfSigGenericPKCS.PPKLite(getProvider());
            else
            if(PdfName.ADOBE_PPKMS.equals(getFilter()))
                sigStandard = new PdfSigGenericPKCS.PPKMS(getProvider());
            else
            if(PdfName.VERISIGN_PPKVS.equals(getFilter()))
                sigStandard = new PdfSigGenericPKCS.VeriSign(getProvider());
            else
                throw new IllegalArgumentException("Unknown filter: " + getFilter());
            sigStandard.setExternalDigest(externalDigest, externalRSAdata, digestEncryptionAlgorithm);
            if(getReason() != null)
                sigStandard.setReason(getReason());
            if(getLocation() != null)
                sigStandard.setLocation(getLocation());
            if(getContact() != null)
                sigStandard.setContact(getContact());
            sigStandard.put(PdfName.M, new PdfDate(getSignDate()));
            sigStandard.setSignInfo(getPrivKey(), getCertChain(), getCrlList());
            PdfString pdfstring = (PdfString)sigStandard.get(PdfName.CONTENTS);
            PdfLiteral pdfliteral2 = new PdfLiteral((pdfstring.toString().length() + (PdfName.ADOBE_PPKLITE.equals(getFilter()) ? 0 : 64)) * 2 + 2);
            exclusionLocations.put(PdfName.CONTENTS, pdfliteral2);
            sigStandard.put(PdfName.CONTENTS, pdfliteral2);
            pdfliteral2 = new PdfLiteral(80);
            exclusionLocations.put(PdfName.BYTERANGE, pdfliteral2);
            sigStandard.put(PdfName.BYTERANGE, pdfliteral2);
            if(certificationLevel > 0)
                addDocMDP(sigStandard);
            if(signatureEvent != null)
                signatureEvent.getSignatureDictionary(sigStandard);
            writer.addToBody(sigStandard, pdfindirectreference, false);
        } else
        {
            PdfLiteral pdfliteral = new PdfLiteral(80);
            exclusionLocations.put(PdfName.BYTERANGE, pdfliteral);
            cryptoDictionary.put(PdfName.BYTERANGE, pdfliteral);
            PdfLiteral pdfliteral1;
            PdfName pdfname;
            for(Iterator iterator = hashmap.entrySet().iterator(); iterator.hasNext(); cryptoDictionary.put(pdfname, pdfliteral1))
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                pdfname = (PdfName)entry.getKey();
                Integer integer = (Integer)entry.getValue();
                pdfliteral1 = new PdfLiteral(integer.intValue());
                exclusionLocations.put(pdfname, pdfliteral1);
            }

            if(certificationLevel > 0)
                addDocMDP(cryptoDictionary);
            if(signatureEvent != null)
                signatureEvent.getSignatureDictionary(cryptoDictionary);
            writer.addToBody(cryptoDictionary, pdfindirectreference, false);
        }
        if(certificationLevel > 0)
        {
            PdfDictionary pdfdictionary1 = new PdfDictionary();
            pdfdictionary1.put(new PdfName("DocMDP"), pdfindirectreference);
            writer.reader.getCatalog().put(new PdfName("Perms"), pdfdictionary1);
        }
        writer.close(stamper.getMoreInfo());
        range = new int[exclusionLocations.size() * 2];
        int i = ((PdfLiteral)exclusionLocations.get(PdfName.BYTERANGE)).getPosition();
        exclusionLocations.remove(PdfName.BYTERANGE);
        int k = 1;
        for(Iterator iterator1 = exclusionLocations.values().iterator(); iterator1.hasNext();)
        {
            PdfLiteral pdfliteral3 = (PdfLiteral)iterator1.next();
            int l1 = pdfliteral3.getPosition();
            range[k++] = l1;
            range[k++] = pdfliteral3.getPosLength() + l1;
        }

        Arrays.sort(range, 1, range.length - 1);
        for(int i1 = 3; i1 < range.length - 2; i1 += 2)
            range[i1] -= range[i1 - 1];

        if(tempFile == null)
        {
            bout = sigout.getBuffer();
            boutLen = sigout.size();
            range[range.length - 1] = boutLen - range[range.length - 2];
            ByteBuffer bytebuffer = new ByteBuffer();
            bytebuffer.append('[');
            for(int k1 = 0; k1 < range.length; k1++)
                bytebuffer.append(range[k1]).append(' ');

            bytebuffer.append(']');
            System.arraycopy(bytebuffer.getBuffer(), 0, bout, i, bytebuffer.size());
        } else
        {
            try
            {
                raf = new RandomAccessFile(tempFile, "rw");
                int j1 = (int)raf.length();
                range[range.length - 1] = j1 - range[range.length - 2];
                ByteBuffer bytebuffer1 = new ByteBuffer();
                bytebuffer1.append('[');
                for(int i2 = 0; i2 < range.length; i2++)
                    bytebuffer1.append(range[i2]).append(' ');

                bytebuffer1.append(']');
                raf.seek(i);
                raf.write(bytebuffer1.getBuffer(), 0, bytebuffer1.size());
            }
            catch(IOException ioexception)
            {
                try
                {
                    raf.close();
                }
                catch(Exception exception) { }
                try
                {
                    tempFile.delete();
                }
                catch(Exception exception1) { }
                throw ioexception;
            }
        }
    }

    public void close(PdfDictionary pdfdictionary)
        throws IOException, DocumentException
    {
        try
        {
            if(!preClosed)
                throw new DocumentException("preClose() must be called first.");
            ByteBuffer bytebuffer = new ByteBuffer();
            for(Iterator iterator = pdfdictionary.getKeys().iterator(); iterator.hasNext();)
            {
                PdfName pdfname = (PdfName)iterator.next();
                PdfObject pdfobject = pdfdictionary.get(pdfname);
                PdfLiteral pdfliteral = (PdfLiteral)exclusionLocations.get(pdfname);
                if(pdfliteral == null)
                    throw new IllegalArgumentException("The key " + pdfname.toString() + " didn't reserve space in preClose().");
                bytebuffer.reset();
                pdfobject.toPdf(null, bytebuffer);
                if(bytebuffer.size() > pdfliteral.getPosLength())
                    throw new IllegalArgumentException("The key " + pdfname.toString() + " is too big. Is " + bytebuffer.size() + ", reserved " + pdfliteral.getPosLength());
                if(tempFile == null)
                {
                    System.arraycopy(bytebuffer.getBuffer(), 0, bout, pdfliteral.getPosition(), bytebuffer.size());
                } else
                {
                    raf.seek(pdfliteral.getPosition());
                    raf.write(bytebuffer.getBuffer(), 0, bytebuffer.size());
                }
            }

            if(pdfdictionary.size() != exclusionLocations.size())
                throw new IllegalArgumentException("The update dictionary has less keys than required.");
            if(tempFile == null)
                originalout.write(bout, 0, boutLen);
            else
            if(originalout != null)
            {
                raf.seek(0L);
                int i = (int)raf.length();
                byte abyte0[] = new byte[8192];
                int j;
                for(; i > 0; i -= j)
                {
                    j = raf.read(abyte0, 0, Math.min(abyte0.length, i));
                    if(j < 0)
                        throw new EOFException("Unexpected EOF");
                    originalout.write(abyte0, 0, j);
                }

            }
        }
        finally
        {
            if(tempFile != null)
            {
                try
                {
                    raf.close();
                }
                catch(Exception exception1) { }
                if(originalout != null)
                    try
                    {
                        tempFile.delete();
                    }
                    catch(Exception exception2) { }
            }
            if(originalout != null)
                try
                {
                    originalout.close();
                }
                catch(Exception exception3) { }
        }
    }

    private void addDocMDP(PdfDictionary pdfdictionary)
    {
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        PdfDictionary pdfdictionary2 = new PdfDictionary();
        pdfdictionary2.put(PdfName.P, new PdfNumber(certificationLevel));
        pdfdictionary2.put(PdfName.V, new PdfName("1.2"));
        pdfdictionary2.put(PdfName.TYPE, PdfName.TRANSFORMPARAMS);
        pdfdictionary1.put(PdfName.TRANSFORMMETHOD, PdfName.DOCMDP);
        pdfdictionary1.put(PdfName.TYPE, PdfName.SIGREF);
        pdfdictionary1.put(PdfName.TRANSFORMPARAMS, pdfdictionary2);
        pdfdictionary1.put(new PdfName("DigestValue"), new PdfString("aa"));
        PdfArray pdfarray = new PdfArray();
        pdfarray.add(new PdfNumber(0));
        pdfarray.add(new PdfNumber(0));
        pdfdictionary1.put(new PdfName("DigestLocation"), pdfarray);
        pdfdictionary1.put(new PdfName("DigestMethod"), new PdfName("MD5"));
        pdfdictionary1.put(PdfName.DATA, writer.reader.getTrailer().get(PdfName.ROOT));
        PdfArray pdfarray1 = new PdfArray();
        pdfarray1.add(pdfdictionary1);
        pdfdictionary.put(PdfName.REFERENCE, pdfarray1);
    }

    public InputStream getRangeStream()
    {
        return new RangeStream(raf, bout, range);
    }

    public PdfDictionary getCryptoDictionary()
    {
        return cryptoDictionary;
    }

    public void setCryptoDictionary(PdfDictionary pdfdictionary)
    {
        cryptoDictionary = pdfdictionary;
    }

    public PdfStamper getStamper()
    {
        return stamper;
    }

    void setStamper(PdfStamper pdfstamper)
    {
        stamper = pdfstamper;
    }

    public boolean isPreClosed()
    {
        return preClosed;
    }

    public PdfSigGenericPKCS getSigStandard()
    {
        return sigStandard;
    }

    public String getContact()
    {
        return contact;
    }

    public void setContact(String s)
    {
        contact = s;
    }

    public Font getLayer2Font()
    {
        return layer2Font;
    }

    public void setLayer2Font(Font font)
    {
        layer2Font = font;
    }

    public boolean isAcro6Layers()
    {
        return acro6Layers;
    }

    public void setAcro6Layers(boolean flag)
    {
        acro6Layers = flag;
    }

    public void setRunDirection(int i)
    {
        if(i < 0 || i > 3)
        {
            throw new RuntimeException("Invalid run direction: " + i);
        } else
        {
            runDirection = i;
            return;
        }
    }

    public int getRunDirection()
    {
        return runDirection;
    }

    public SignatureEvent getSignatureEvent()
    {
        return signatureEvent;
    }

    public void setSignatureEvent(SignatureEvent signatureevent)
    {
        signatureEvent = signatureevent;
    }

    public Image getImage()
    {
        return image;
    }

    public void setImage(Image image1)
    {
        image = image1;
    }

    public float getImageScale()
    {
        return imageScale;
    }

    public void setImageScale(float f)
    {
        imageScale = f;
    }

    public int getCertificationLevel()
    {
        return certificationLevel;
    }

    public void setCertificationLevel(int i)
    {
        certificationLevel = i;
    }

    public static final int SignatureRenderDescription = 0;
    public static final int SignatureRenderNameAndDescription = 1;
    public static final int SignatureRenderGraphicAndDescription = 2;
    public static final PdfName SELF_SIGNED;
    public static final PdfName VERISIGN_SIGNED;
    public static final PdfName WINCER_SIGNED;
    public static final int NOT_CERTIFIED = 0;
    public static final int CERTIFIED_NO_CHANGES_ALLOWED = 1;
    public static final int CERTIFIED_FORM_FILLING = 2;
    public static final int CERTIFIED_FORM_FILLING_AND_ANNOTATIONS = 3;
    private static final float TOP_SECTION = 0.3F;
    private static final float MARGIN = 2F;
    private Rectangle rect;
    private Rectangle pageRect;
    private PdfTemplate app[];
    private PdfTemplate frm;
    private PdfStamperImp writer;
    private String layer2Text;
    private String reason;
    private String location;
    private Calendar signDate;
    private String provider;
    private int page;
    private String fieldName;
    private PrivateKey privKey;
    private Certificate certChain[];
    private CRL crlList[];
    private PdfName filter;
    private boolean newField;
    private ByteBuffer sigout;
    private OutputStream originalout;
    private File tempFile;
    private PdfDictionary cryptoDictionary;
    private PdfStamper stamper;
    private boolean preClosed;
    private PdfSigGenericPKCS sigStandard;
    private int range[];
    private RandomAccessFile raf;
    private byte bout[];
    private int boutLen;
    private byte externalDigest[];
    private byte externalRSAdata[];
    private String digestEncryptionAlgorithm;
    private HashMap exclusionLocations;
    private int render;
    private Image signatureGraphic;
    public static final String questionMark = "% DSUnknown\nq\n1 G\n1 g\n0.1 0 0 0.1 9 0 cm\n0 J 0 j 4 M []0 d\n1 i \n0 g\n313 292 m\n313 404 325 453 432 529 c\n478 561 504 597 504 645 c\n504 736 440 760 391 760 c\n286 760 271 681 265 626 c\n265 625 l\n100 625 l\n100 828 253 898 381 898 c\n451 898 679 878 679 650 c\n679 555 628 499 538 435 c\n488 399 467 376 467 292 c\n313 292 l\nh\n308 214 170 -164 re\nf\n0.44 G\n1.2 w\n1 1 0.4 rg\n287 318 m\n287 430 299 479 406 555 c\n451 587 478 623 478 671 c\n478 762 414 786 365 786 c\n260 786 245 707 239 652 c\n239 651 l\n74 651 l\n74 854 227 924 355 924 c\n425 924 653 904 653 676 c\n653 581 602 525 512 461 c\n462 425 441 402 441 318 c\n287 318 l\nh\n282 240 170 -164 re\nB\nQ\n";
    private String contact;
    private Font layer2Font;
    private String layer4Text;
    private boolean acro6Layers;
    private int runDirection;
    private SignatureEvent signatureEvent;
    private Image image;
    private float imageScale;
    private int certificationLevel;

    static 
    {
        SELF_SIGNED = PdfName.ADOBE_PPKLITE;
        VERISIGN_SIGNED = PdfName.VERISIGN_PPKVS;
        WINCER_SIGNED = PdfName.ADOBE_PPKMS;
    }
}
