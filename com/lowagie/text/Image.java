// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PRIndirectReference;
import com.lowagie.text.pdf.PdfArray;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfDictionary;
import com.lowagie.text.pdf.PdfIndirectReference;
import com.lowagie.text.pdf.PdfName;
import com.lowagie.text.pdf.PdfNumber;
import com.lowagie.text.pdf.PdfOCG;
import com.lowagie.text.pdf.PdfObject;
import com.lowagie.text.pdf.PdfReader;
import com.lowagie.text.pdf.PdfTemplate;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.RandomAccessFileOrArray;
import com.lowagie.text.pdf.codec.BmpImage;
import com.lowagie.text.pdf.codec.CCITTG4Encoder;
import com.lowagie.text.pdf.codec.GifImage;
import com.lowagie.text.pdf.codec.JBIG2Image;
import com.lowagie.text.pdf.codec.PngImage;
import com.lowagie.text.pdf.codec.TiffImage;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.color.ICC_Profile;
import java.awt.image.BufferedImage;
import java.awt.image.PixelGrabber;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.URL;

// Referenced classes of package com.lowagie.text:
//            Rectangle, Jpeg, Jpeg2000, ImgWMF, 
//            ImgJBIG2, BadElementException, ImgCCITT, ImgRaw, 
//            ImgTemplate, DocumentException, ExceptionConverter, Utilities, 
//            Annotation

public abstract class Image extends Rectangle
{

    public Image(URL url1)
    {
        super(0.0F, 0.0F);
        bpc = 1;
        template = new PdfTemplate[1];
        absoluteX = (0.0F / 0.0F);
        absoluteY = (0.0F / 0.0F);
        compressionLevel = -1;
        mySerialId = getSerialId();
        indentationLeft = 0.0F;
        indentationRight = 0.0F;
        widthPercentage = 100F;
        annotation = null;
        originalType = 0;
        deflated = false;
        dpiX = 0;
        dpiY = 0;
        XYRatio = 0.0F;
        colorspace = -1;
        invert = false;
        profile = null;
        additional = null;
        mask = false;
        url = url1;
        alignment = 0;
        rotationRadians = 0.0F;
    }

    public static Image getInstance(URL url1)
        throws BadElementException, MalformedURLException, IOException
    {
        InputStream inputstream = null;
        int i;
        int j;
        int k;
        int l;
        int i1;
        int j1;
        int k1;
        int l1;
        Image image3;
        inputstream = url1.openStream();
        i = inputstream.read();
        j = inputstream.read();
        k = inputstream.read();
        l = inputstream.read();
        i1 = inputstream.read();
        j1 = inputstream.read();
        k1 = inputstream.read();
        l1 = inputstream.read();
        inputstream.close();
        inputstream = null;
        if(i != 71 || j != 73 || k != 70)
            break MISSING_BLOCK_LABEL_111;
        GifImage gifimage = new GifImage(url1);
        Image image = gifimage.getImage(1);
        image3 = image;
        if(inputstream != null)
            inputstream.close();
        return image3;
        Object obj;
        if(i != 255 || j != 216)
            break MISSING_BLOCK_LABEL_146;
        obj = new Jpeg(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if(i != 0 || j != 0 || k != 0 || l != 12)
            break MISSING_BLOCK_LABEL_187;
        obj = new Jpeg2000(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if(i != 255 || j != 79 || k != 255 || l != 81)
            break MISSING_BLOCK_LABEL_236;
        obj = new Jpeg2000(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if(i != PngImage.PNGID[0] || j != PngImage.PNGID[1] || k != PngImage.PNGID[2] || l != PngImage.PNGID[3])
            break MISSING_BLOCK_LABEL_291;
        obj = PngImage.getImage(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if(i != 215 || j != 205)
            break MISSING_BLOCK_LABEL_326;
        obj = new ImgWMF(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if(i != 66 || j != 77)
            break MISSING_BLOCK_LABEL_355;
        obj = BmpImage.getImage(url1);
        if(inputstream != null)
            inputstream.close();
        return ((Image) (obj));
        if((i != 77 || j != 77 || k != 0 || l != 42) && (i != 73 || j != 73 || k != 42 || l != 0))
            break MISSING_BLOCK_LABEL_509;
        obj = null;
        if(url1.getProtocol().equals("file"))
        {
            String s = url1.getFile();
            s = Utilities.unEscapeURL(s);
            obj = new RandomAccessFileOrArray(s);
        } else
        {
            obj = new RandomAccessFileOrArray(url1);
        }
        Image image1 = TiffImage.getTiffImage(((RandomAccessFileOrArray) (obj)), 1);
        image1.url = url1;
        image3 = image1;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        if(inputstream != null)
            inputstream.close();
        return image3;
        Exception exception;
        exception;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        throw exception;
        if(i != 151 || j != 74 || k != 66 || l != 50 || i1 != 13 || j1 != 10 || k1 != 26 || l1 != 10)
            break MISSING_BLOCK_LABEL_670;
        obj = null;
        if(url1.getProtocol().equals("file"))
        {
            String s1 = url1.getFile();
            s1 = Utilities.unEscapeURL(s1);
            obj = new RandomAccessFileOrArray(s1);
        } else
        {
            obj = new RandomAccessFileOrArray(url1);
        }
        Image image2 = JBIG2Image.getJbig2Image(((RandomAccessFileOrArray) (obj)), 1);
        image2.url = url1;
        image3 = image2;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        if(inputstream != null)
            inputstream.close();
        return image3;
        Exception exception1;
        exception1;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        throw exception1;
        throw new IOException(url1.toString() + " is not a recognized imageformat.");
        Exception exception2;
        exception2;
        if(inputstream != null)
            inputstream.close();
        throw exception2;
    }

    public static Image getInstance(String s)
        throws BadElementException, MalformedURLException, IOException
    {
        return getInstance(Utilities.toURL(s));
    }

    public static Image getInstance(byte abyte0[])
        throws BadElementException, MalformedURLException, IOException
    {
        ByteArrayInputStream bytearrayinputstream = null;
        int i;
        int j;
        int k;
        int l;
        Image image;
        bytearrayinputstream = new ByteArrayInputStream(abyte0);
        i = bytearrayinputstream.read();
        j = bytearrayinputstream.read();
        k = bytearrayinputstream.read();
        l = bytearrayinputstream.read();
        bytearrayinputstream.close();
        bytearrayinputstream = null;
        if(i != 71 || j != 73 || k != 70)
            break MISSING_BLOCK_LABEL_87;
        GifImage gifimage = new GifImage(abyte0);
        image = gifimage.getImage(1);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return image;
        Object obj;
        if(i != 255 || j != 216)
            break MISSING_BLOCK_LABEL_122;
        obj = new Jpeg(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if(i != 0 || j != 0 || k != 0 || l != 12)
            break MISSING_BLOCK_LABEL_163;
        obj = new Jpeg2000(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if(i != 255 || j != 79 || k != 255 || l != 81)
            break MISSING_BLOCK_LABEL_212;
        obj = new Jpeg2000(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if(i != PngImage.PNGID[0] || j != PngImage.PNGID[1] || k != PngImage.PNGID[2] || l != PngImage.PNGID[3])
            break MISSING_BLOCK_LABEL_267;
        obj = PngImage.getImage(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if(i != 215 || j != 205)
            break MISSING_BLOCK_LABEL_302;
        obj = new ImgWMF(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if(i != 66 || j != 77)
            break MISSING_BLOCK_LABEL_331;
        obj = BmpImage.getImage(abyte0);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return ((Image) (obj));
        if((i != 77 || j != 77 || k != 0 || l != 42) && (i != 73 || j != 73 || k != 42 || l != 0))
            break MISSING_BLOCK_LABEL_454;
        obj = null;
        Image image2;
        obj = new RandomAccessFileOrArray(abyte0);
        Image image1 = TiffImage.getTiffImage(((RandomAccessFileOrArray) (obj)), 1);
        if(image1.getOriginalData() == null)
            image1.setOriginalData(abyte0);
        image2 = image1;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return image2;
        Exception exception;
        exception;
        if(obj != null)
            ((RandomAccessFileOrArray) (obj)).close();
        throw exception;
        RandomAccessFileOrArray randomaccessfileorarray;
        if(i != 151 || j != 74 || k != 66 || l != 50)
            break MISSING_BLOCK_LABEL_676;
        bytearrayinputstream = new ByteArrayInputStream(abyte0);
        bytearrayinputstream.skip(4L);
        int i1 = bytearrayinputstream.read();
        int j1 = bytearrayinputstream.read();
        int k1 = bytearrayinputstream.read();
        int l1 = bytearrayinputstream.read();
        if(i1 != 13 || j1 != 10 || k1 != 26 || l1 != 10)
            break MISSING_BLOCK_LABEL_676;
        int i2 = bytearrayinputstream.read();
        int j2 = -1;
        if((i2 & 2) == 2)
            j2 = bytearrayinputstream.read() << 24 | bytearrayinputstream.read() << 16 | bytearrayinputstream.read() << 8 | bytearrayinputstream.read();
        bytearrayinputstream.close();
        randomaccessfileorarray = null;
        Image image4;
        randomaccessfileorarray = new RandomAccessFileOrArray(abyte0);
        Image image3 = JBIG2Image.getJbig2Image(randomaccessfileorarray, 1);
        if(image3.getOriginalData() == null)
            image3.setOriginalData(abyte0);
        image4 = image3;
        if(randomaccessfileorarray != null)
            randomaccessfileorarray.close();
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        return image4;
        Exception exception1;
        exception1;
        if(randomaccessfileorarray != null)
            randomaccessfileorarray.close();
        throw exception1;
        throw new IOException("The byte array is not a recognized imageformat.");
        Exception exception2;
        exception2;
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        throw exception2;
    }

    public static Image getInstance(int i, int j, int k, int l, byte abyte0[])
        throws BadElementException
    {
        return getInstance(i, j, k, l, abyte0, ((int []) (null)));
    }

    public static Image getInstance(int i, int j, byte abyte0[], byte abyte1[])
    {
        ImgJBIG2 imgjbig2 = new ImgJBIG2(i, j, abyte0, abyte1);
        return imgjbig2;
    }

    public static Image getInstance(int i, int j, boolean flag, int k, int l, byte abyte0[])
        throws BadElementException
    {
        return getInstance(i, j, flag, k, l, abyte0, null);
    }

    public static Image getInstance(int i, int j, boolean flag, int k, int l, byte abyte0[], int ai[])
        throws BadElementException
    {
        if(ai != null && ai.length != 2)
        {
            throw new BadElementException("Transparency length must be equal to 2 with CCITT images");
        } else
        {
            ImgCCITT imgccitt = new ImgCCITT(i, j, flag, k, l, abyte0);
            imgccitt.transparency = ai;
            return imgccitt;
        }
    }

    public static Image getInstance(int i, int j, int k, int l, byte abyte0[], int ai[])
        throws BadElementException
    {
        if(ai != null && ai.length != k * 2)
            throw new BadElementException("Transparency length must be equal to (componentes * 2)");
        if(k == 1 && l == 1)
        {
            byte abyte1[] = CCITTG4Encoder.compress(abyte0, i, j);
            return getInstance(i, j, false, 256, 1, abyte1, ai);
        } else
        {
            ImgRaw imgraw = new ImgRaw(i, j, k, l, abyte0);
            imgraw.transparency = ai;
            return imgraw;
        }
    }

    public static Image getInstance(PdfTemplate pdftemplate)
        throws BadElementException
    {
        return new ImgTemplate(pdftemplate);
    }

    public static Image getInstance(java.awt.Image image, Color color, boolean flag)
        throws BadElementException, IOException
    {
        if(image instanceof BufferedImage)
        {
            BufferedImage bufferedimage = (BufferedImage)image;
            if(bufferedimage.getType() == 12)
                flag = true;
        }
        PixelGrabber pixelgrabber = new PixelGrabber(image, 0, 0, -1, -1, true);
        try
        {
            pixelgrabber.grabPixels();
        }
        catch(InterruptedException interruptedexception)
        {
            throw new IOException("java.awt.Image Interrupted waiting for pixels!");
        }
        if((pixelgrabber.getStatus() & 0x80) != 0)
            throw new IOException("java.awt.Image fetch aborted or errored");
        int i = pixelgrabber.getWidth();
        int j = pixelgrabber.getHeight();
        int ai[] = (int[])pixelgrabber.getPixels();
        if(flag)
        {
            int k = i / 8 + ((i & 7) == 0 ? 0 : 1);
            byte abyte1[] = new byte[k * j];
            int l = 0;
            int j1 = j * i;
            boolean flag1 = true;
            if(color != null)
                flag1 = color.getRed() + color.getGreen() + color.getBlue() >= 384;
            int ai1[] = null;
            int j2 = 128;
            int l2 = 0;
            int i3 = 0;
            if(color != null)
            {
                for(int l3 = 0; l3 < j1; l3++)
                {
                    int k4 = ai[l3] >> 24 & 0xff;
                    if(k4 < 250)
                    {
                        if(flag1)
                            i3 |= j2;
                    } else
                    if((ai[l3] & 0x888) != 0)
                        i3 |= j2;
                    j2 >>= 1;
                    if(j2 == 0 || l2 + 1 >= i)
                    {
                        abyte1[l++] = (byte)i3;
                        j2 = 128;
                        i3 = 0;
                    }
                    if(++l2 >= i)
                        l2 = 0;
                }

            } else
            {
                for(int i4 = 0; i4 < j1; i4++)
                {
                    if(ai1 == null)
                    {
                        int l4 = ai[i4] >> 24 & 0xff;
                        if(l4 == 0)
                        {
                            ai1 = new int[2];
                            ai1[0] = ai1[1] = (ai[i4] & 0x888) == 0 ? 0 : 1;
                        }
                    }
                    if((ai[i4] & 0x888) != 0)
                        i3 |= j2;
                    j2 >>= 1;
                    if(j2 == 0 || l2 + 1 >= i)
                    {
                        abyte1[l++] = (byte)i3;
                        j2 = 128;
                        i3 = 0;
                    }
                    if(++l2 >= i)
                        l2 = 0;
                }

            }
            return getInstance(i, j, 1, 1, abyte1, ai1);
        }
        byte abyte0[] = new byte[i * j * 3];
        byte abyte2[] = null;
        int i1 = 0;
        int k1 = j * i;
        int l1 = 255;
        int i2 = 255;
        int k2 = 255;
        if(color != null)
        {
            l1 = color.getRed();
            i2 = color.getGreen();
            k2 = color.getBlue();
        }
        int ai2[] = null;
        if(color != null)
        {
            for(int j3 = 0; j3 < k1; j3++)
            {
                int j4 = ai[j3] >> 24 & 0xff;
                if(j4 < 250)
                {
                    abyte0[i1++] = (byte)l1;
                    abyte0[i1++] = (byte)i2;
                    abyte0[i1++] = (byte)k2;
                } else
                {
                    abyte0[i1++] = (byte)(ai[j3] >> 16 & 0xff);
                    abyte0[i1++] = (byte)(ai[j3] >> 8 & 0xff);
                    abyte0[i1++] = (byte)(ai[j3] & 0xff);
                }
            }

        } else
        {
            int k3 = 0;
            abyte2 = new byte[i * j];
            boolean flag2 = false;
            for(int i5 = 0; i5 < k1; i5++)
            {
                byte byte0 = abyte2[i5] = (byte)(ai[i5] >> 24 & 0xff);
                if(!flag2)
                    if(byte0 != 0 && byte0 != -1)
                        flag2 = true;
                    else
                    if(ai2 == null)
                    {
                        if(byte0 == 0)
                        {
                            k3 = ai[i5] & 0xffffff;
                            ai2 = new int[6];
                            ai2[0] = ai2[1] = k3 >> 16 & 0xff;
                            ai2[2] = ai2[3] = k3 >> 8 & 0xff;
                            ai2[4] = ai2[5] = k3 & 0xff;
                        }
                    } else
                    if((ai[i5] & 0xffffff) != k3)
                        flag2 = true;
                abyte0[i1++] = (byte)(ai[i5] >> 16 & 0xff);
                abyte0[i1++] = (byte)(ai[i5] >> 8 & 0xff);
                abyte0[i1++] = (byte)(ai[i5] & 0xff);
            }

            if(flag2)
                ai2 = null;
            else
                abyte2 = null;
        }
        Image image1 = getInstance(i, j, 3, 8, abyte0, ai2);
        if(abyte2 != null)
        {
            Image image2 = getInstance(i, j, 1, 8, abyte2);
            try
            {
                image2.makeMask();
                image1.setImageMask(image2);
            }
            catch(DocumentException documentexception)
            {
                throw new ExceptionConverter(documentexception);
            }
        }
        return image1;
    }

    public static Image getInstance(java.awt.Image image, Color color)
        throws BadElementException, IOException
    {
        return getInstance(image, color, false);
    }

    public static Image getInstance(PdfWriter pdfwriter, java.awt.Image image, float f)
        throws BadElementException, IOException
    {
        return getInstance(new PdfContentByte(pdfwriter), image, f);
    }

    public static Image getInstance(PdfContentByte pdfcontentbyte, java.awt.Image image, float f)
        throws BadElementException, IOException
    {
        PixelGrabber pixelgrabber = new PixelGrabber(image, 0, 0, -1, -1, true);
        try
        {
            pixelgrabber.grabPixels();
        }
        catch(InterruptedException interruptedexception)
        {
            throw new IOException("java.awt.Image Interrupted waiting for pixels!");
        }
        if((pixelgrabber.getStatus() & 0x80) != 0)
        {
            throw new IOException("java.awt.Image fetch aborted or errored");
        } else
        {
            int i = pixelgrabber.getWidth();
            int j = pixelgrabber.getHeight();
            PdfTemplate pdftemplate = pdfcontentbyte.createTemplate(i, j);
            Graphics2D graphics2d = pdftemplate.createGraphics(i, j, true, f);
            graphics2d.drawImage(image, 0, 0, null);
            graphics2d.dispose();
            return getInstance(pdftemplate);
        }
    }

    public PdfIndirectReference getDirectReference()
    {
        return directReference;
    }

    public void setDirectReference(PdfIndirectReference pdfindirectreference)
    {
        directReference = pdfindirectreference;
    }

    public static Image getInstance(PRIndirectReference prindirectreference)
        throws BadElementException
    {
        PdfDictionary pdfdictionary = (PdfDictionary)PdfReader.getPdfObjectRelease(prindirectreference);
        int i = ((PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.WIDTH))).intValue();
        int j = ((PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.HEIGHT))).intValue();
        Image image = null;
        PdfObject pdfobject = pdfdictionary.get(PdfName.SMASK);
        if(pdfobject != null && pdfobject.isIndirect())
        {
            image = getInstance((PRIndirectReference)pdfobject);
        } else
        {
            PdfObject pdfobject1 = pdfdictionary.get(PdfName.MASK);
            if(pdfobject1 != null && pdfobject1.isIndirect())
            {
                PdfObject pdfobject2 = PdfReader.getPdfObjectRelease(pdfobject1);
                if(pdfobject2 instanceof PdfDictionary)
                    image = getInstance((PRIndirectReference)pdfobject1);
            }
        }
        ImgRaw imgraw = new ImgRaw(i, j, 1, 1, null);
        imgraw.imageMask = image;
        imgraw.directReference = prindirectreference;
        return imgraw;
    }

    protected Image(Image image)
    {
        super(image);
        bpc = 1;
        template = new PdfTemplate[1];
        absoluteX = (0.0F / 0.0F);
        absoluteY = (0.0F / 0.0F);
        compressionLevel = -1;
        mySerialId = getSerialId();
        indentationLeft = 0.0F;
        indentationRight = 0.0F;
        widthPercentage = 100F;
        annotation = null;
        originalType = 0;
        deflated = false;
        dpiX = 0;
        dpiY = 0;
        XYRatio = 0.0F;
        colorspace = -1;
        invert = false;
        profile = null;
        additional = null;
        mask = false;
        type = image.type;
        url = image.url;
        rawData = image.rawData;
        bpc = image.bpc;
        template = image.template;
        alignment = image.alignment;
        alt = image.alt;
        absoluteX = image.absoluteX;
        absoluteY = image.absoluteY;
        plainWidth = image.plainWidth;
        plainHeight = image.plainHeight;
        scaledWidth = image.scaledWidth;
        scaledHeight = image.scaledHeight;
        mySerialId = image.mySerialId;
        directReference = image.directReference;
        rotationRadians = image.rotationRadians;
        initialRotation = image.initialRotation;
        indentationLeft = image.indentationLeft;
        indentationRight = image.indentationRight;
        spacingBefore = image.spacingBefore;
        spacingAfter = image.spacingAfter;
        widthPercentage = image.widthPercentage;
        annotation = image.annotation;
        layer = image.layer;
        interpolation = image.interpolation;
        originalType = image.originalType;
        originalData = image.originalData;
        deflated = image.deflated;
        dpiX = image.dpiX;
        dpiY = image.dpiY;
        XYRatio = image.XYRatio;
        colorspace = image.colorspace;
        invert = image.invert;
        profile = image.profile;
        additional = image.additional;
        mask = image.mask;
        imageMask = image.imageMask;
        smask = image.smask;
        transparency = image.transparency;
    }

    public static Image getInstance(Image image)
    {
        if(image == null)
            return null;
        try
        {
            Class class1 = image.getClass();
            Constructor constructor = class1.getDeclaredConstructor(new Class[] {
                com.lowagie.text.Image.class
            });
            return (Image)constructor.newInstance(new Object[] {
                image
            });
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public int type()
    {
        return type;
    }

    public boolean isNestable()
    {
        return true;
    }

    public boolean isJpeg()
    {
        return type == 32;
    }

    public boolean isImgRaw()
    {
        return type == 34;
    }

    public boolean isImgTemplate()
    {
        return type == 35;
    }

    public URL getUrl()
    {
        return url;
    }

    public void setUrl(URL url1)
    {
        url = url1;
    }

    public byte[] getRawData()
    {
        return rawData;
    }

    public int getBpc()
    {
        return bpc;
    }

    public PdfTemplate getTemplateData()
    {
        return template[0];
    }

    public void setTemplateData(PdfTemplate pdftemplate)
    {
        template[0] = pdftemplate;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public String getAlt()
    {
        return alt;
    }

    public void setAlt(String s)
    {
        alt = s;
    }

    public void setAbsolutePosition(float f, float f1)
    {
        absoluteX = f;
        absoluteY = f1;
    }

    public boolean hasAbsoluteX()
    {
        return !Float.isNaN(absoluteX);
    }

    public float getAbsoluteX()
    {
        return absoluteX;
    }

    public boolean hasAbsoluteY()
    {
        return !Float.isNaN(absoluteY);
    }

    public float getAbsoluteY()
    {
        return absoluteY;
    }

    public float getScaledWidth()
    {
        return scaledWidth;
    }

    public float getScaledHeight()
    {
        return scaledHeight;
    }

    public float getPlainWidth()
    {
        return plainWidth;
    }

    public float getPlainHeight()
    {
        return plainHeight;
    }

    public void scaleAbsolute(float f, float f1)
    {
        plainWidth = f;
        plainHeight = f1;
        float af[] = matrix();
        scaledWidth = af[6] - af[4];
        scaledHeight = af[7] - af[5];
        setWidthPercentage(0.0F);
    }

    public void scaleAbsoluteWidth(float f)
    {
        plainWidth = f;
        float af[] = matrix();
        scaledWidth = af[6] - af[4];
        scaledHeight = af[7] - af[5];
        setWidthPercentage(0.0F);
    }

    public void scaleAbsoluteHeight(float f)
    {
        plainHeight = f;
        float af[] = matrix();
        scaledWidth = af[6] - af[4];
        scaledHeight = af[7] - af[5];
        setWidthPercentage(0.0F);
    }

    public void scalePercent(float f)
    {
        scalePercent(f, f);
    }

    public void scalePercent(float f, float f1)
    {
        plainWidth = (getWidth() * f) / 100F;
        plainHeight = (getHeight() * f1) / 100F;
        float af[] = matrix();
        scaledWidth = af[6] - af[4];
        scaledHeight = af[7] - af[5];
        setWidthPercentage(0.0F);
    }

    public void scaleToFit(float f, float f1)
    {
        scalePercent(100F);
        float f2 = (f * 100F) / getScaledWidth();
        float f3 = (f1 * 100F) / getScaledHeight();
        scalePercent(f2 >= f3 ? f3 : f2);
        setWidthPercentage(0.0F);
    }

    public float[] matrix()
    {
        float af[] = new float[8];
        float f = (float)Math.cos(rotationRadians);
        float f1 = (float)Math.sin(rotationRadians);
        af[0] = plainWidth * f;
        af[1] = plainWidth * f1;
        af[2] = -plainHeight * f1;
        af[3] = plainHeight * f;
        if((double)rotationRadians < 1.5707963267948966D)
        {
            af[4] = af[2];
            af[5] = 0.0F;
            af[6] = af[0];
            af[7] = af[1] + af[3];
        } else
        if((double)rotationRadians < 3.1415926535897931D)
        {
            af[4] = af[0] + af[2];
            af[5] = af[3];
            af[6] = 0.0F;
            af[7] = af[1];
        } else
        if((double)rotationRadians < 4.7123889803846897D)
        {
            af[4] = af[0];
            af[5] = af[1] + af[3];
            af[6] = af[2];
            af[7] = 0.0F;
        } else
        {
            af[4] = 0.0F;
            af[5] = af[1];
            af[6] = af[0] + af[2];
            af[7] = af[3];
        }
        return af;
    }

    protected static synchronized Long getSerialId()
    {
        serialId++;
        return new Long(serialId);
    }

    public Long getMySerialId()
    {
        return mySerialId;
    }

    public float getImageRotation()
    {
        double d = 6.2831853071795862D;
        float f = (float)((double)(rotationRadians - initialRotation) % d);
        if(f < 0.0F)
            f = (float)((double)f + d);
        return f;
    }

    public void setRotation(float f)
    {
        double d = 6.2831853071795862D;
        rotationRadians = (float)((double)(f + initialRotation) % d);
        if(rotationRadians < 0.0F)
            rotationRadians += d;
        float af[] = matrix();
        scaledWidth = af[6] - af[4];
        scaledHeight = af[7] - af[5];
    }

    public void setRotationDegrees(float f)
    {
        double d = 3.1415926535897931D;
        setRotation((f / 180F) * (float)d);
    }

    public float getInitialRotation()
    {
        return initialRotation;
    }

    public void setInitialRotation(float f)
    {
        float f1 = rotationRadians - initialRotation;
        initialRotation = f;
        setRotation(f1);
    }

    public float getIndentationLeft()
    {
        return indentationLeft;
    }

    public void setIndentationLeft(float f)
    {
        indentationLeft = f;
    }

    public float getIndentationRight()
    {
        return indentationRight;
    }

    public void setIndentationRight(float f)
    {
        indentationRight = f;
    }

    public float getSpacingBefore()
    {
        return spacingBefore;
    }

    public void setSpacingBefore(float f)
    {
        spacingBefore = f;
    }

    public float getSpacingAfter()
    {
        return spacingAfter;
    }

    public void setSpacingAfter(float f)
    {
        spacingAfter = f;
    }

    public float getWidthPercentage()
    {
        return widthPercentage;
    }

    public void setWidthPercentage(float f)
    {
        widthPercentage = f;
    }

    public void setAnnotation(Annotation annotation1)
    {
        annotation = annotation1;
    }

    public Annotation getAnnotation()
    {
        return annotation;
    }

    public PdfOCG getLayer()
    {
        return layer;
    }

    public void setLayer(PdfOCG pdfocg)
    {
        layer = pdfocg;
    }

    public boolean isInterpolation()
    {
        return interpolation;
    }

    public void setInterpolation(boolean flag)
    {
        interpolation = flag;
    }

    public int getOriginalType()
    {
        return originalType;
    }

    public void setOriginalType(int i)
    {
        originalType = i;
    }

    public byte[] getOriginalData()
    {
        return originalData;
    }

    public void setOriginalData(byte abyte0[])
    {
        originalData = abyte0;
    }

    public boolean isDeflated()
    {
        return deflated;
    }

    public void setDeflated(boolean flag)
    {
        deflated = flag;
    }

    public int getDpiX()
    {
        return dpiX;
    }

    public int getDpiY()
    {
        return dpiY;
    }

    public void setDpi(int i, int j)
    {
        dpiX = i;
        dpiY = j;
    }

    public float getXYRatio()
    {
        return XYRatio;
    }

    public void setXYRatio(float f)
    {
        XYRatio = f;
    }

    public int getColorspace()
    {
        return colorspace;
    }

    public boolean isInverted()
    {
        return invert;
    }

    public void setInverted(boolean flag)
    {
        invert = flag;
    }

    public void tagICC(ICC_Profile icc_profile)
    {
        profile = icc_profile;
    }

    public boolean hasICCProfile()
    {
        return profile != null;
    }

    public ICC_Profile getICCProfile()
    {
        return profile;
    }

    public PdfDictionary getAdditional()
    {
        return additional;
    }

    public void setAdditional(PdfDictionary pdfdictionary)
    {
        additional = pdfdictionary;
    }

    public void simplifyColorspace()
    {
        if(additional == null)
            return;
        PdfArray pdfarray = additional.getAsArray(PdfName.COLORSPACE);
        if(pdfarray == null)
            return;
        PdfObject pdfobject = simplifyColorspace(pdfarray);
        Object obj;
        if(pdfobject.isName())
        {
            obj = pdfobject;
        } else
        {
            obj = pdfarray;
            PdfName pdfname = pdfarray.getAsName(0);
            if(PdfName.INDEXED.equals(pdfname) && pdfarray.size() >= 2)
            {
                PdfArray pdfarray1 = pdfarray.getAsArray(1);
                if(pdfarray1 != null)
                    pdfarray.set(1, simplifyColorspace(pdfarray1));
            }
        }
        additional.put(PdfName.COLORSPACE, ((PdfObject) (obj)));
    }

    private PdfObject simplifyColorspace(PdfArray pdfarray)
    {
        if(pdfarray == null)
            return pdfarray;
        PdfName pdfname = pdfarray.getAsName(0);
        if(PdfName.CALGRAY.equals(pdfname))
            return PdfName.DEVICEGRAY;
        if(PdfName.CALRGB.equals(pdfname))
            return PdfName.DEVICERGB;
        else
            return pdfarray;
    }

    public boolean isMask()
    {
        return mask;
    }

    public void makeMask()
        throws DocumentException
    {
        if(!isMaskCandidate())
        {
            throw new DocumentException("This image can not be an image mask.");
        } else
        {
            mask = true;
            return;
        }
    }

    public boolean isMaskCandidate()
    {
        if(type == 34 && bpc > 255)
            return true;
        else
            return colorspace == 1;
    }

    public Image getImageMask()
    {
        return imageMask;
    }

    public void setImageMask(Image image)
        throws DocumentException
    {
        if(mask)
            throw new DocumentException("An image mask cannot contain another image mask.");
        if(!image.mask)
        {
            throw new DocumentException("The image mask is not a mask. Did you do makeMask()?");
        } else
        {
            imageMask = image;
            smask = image.bpc > 1 && image.bpc <= 8;
            return;
        }
    }

    public boolean isSmask()
    {
        return smask;
    }

    public void setSmask(boolean flag)
    {
        smask = flag;
    }

    public int[] getTransparency()
    {
        return transparency;
    }

    public void setTransparency(int ai[])
    {
        transparency = ai;
    }

    public int getCompressionLevel()
    {
        return compressionLevel;
    }

    public void setCompressionLevel(int i)
    {
        if(i < 0 || i > 9)
            compressionLevel = -1;
        else
            compressionLevel = i;
    }

    public static final int DEFAULT = 0;
    public static final int RIGHT = 2;
    public static final int LEFT = 0;
    public static final int MIDDLE = 1;
    public static final int TEXTWRAP = 4;
    public static final int UNDERLYING = 8;
    public static final int AX = 0;
    public static final int AY = 1;
    public static final int BX = 2;
    public static final int BY = 3;
    public static final int CX = 4;
    public static final int CY = 5;
    public static final int DX = 6;
    public static final int DY = 7;
    public static final int ORIGINAL_NONE = 0;
    public static final int ORIGINAL_JPEG = 1;
    public static final int ORIGINAL_PNG = 2;
    public static final int ORIGINAL_GIF = 3;
    public static final int ORIGINAL_BMP = 4;
    public static final int ORIGINAL_TIFF = 5;
    public static final int ORIGINAL_WMF = 6;
    public static final int ORIGINAL_PS = 7;
    public static final int ORIGINAL_JPEG2000 = 8;
    public static final int ORIGINAL_JBIG2 = 9;
    protected int type;
    protected URL url;
    protected byte rawData[];
    protected int bpc;
    protected PdfTemplate template[];
    protected int alignment;
    protected String alt;
    protected float absoluteX;
    protected float absoluteY;
    protected float plainWidth;
    protected float plainHeight;
    protected float scaledWidth;
    protected float scaledHeight;
    protected int compressionLevel;
    protected Long mySerialId;
    private PdfIndirectReference directReference;
    static long serialId = 0L;
    protected float rotationRadians;
    private float initialRotation;
    protected float indentationLeft;
    protected float indentationRight;
    protected float spacingBefore;
    protected float spacingAfter;
    private float widthPercentage;
    protected Annotation annotation;
    protected PdfOCG layer;
    protected boolean interpolation;
    protected int originalType;
    protected byte originalData[];
    protected boolean deflated;
    protected int dpiX;
    protected int dpiY;
    private float XYRatio;
    protected int colorspace;
    protected boolean invert;
    protected ICC_Profile profile;
    private PdfDictionary additional;
    protected boolean mask;
    protected Image imageMask;
    private boolean smask;
    protected int transparency[];

}
