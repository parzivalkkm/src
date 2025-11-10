// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.*;
import java.net.URL;
import java.util.ArrayList;

public class GifImage
{
    static class GifFrame
    {

        Image image;
        int ix;
        int iy;

        GifFrame()
        {
        }
    }


    public GifImage(URL url)
        throws IOException
    {
        InputStream inputstream;
        block = new byte[256];
        blockSize = 0;
        dispose = 0;
        transparency = false;
        delay = 0;
        frames = new ArrayList();
        fromUrl = url;
        inputstream = null;
        inputstream = url.openStream();
        process(inputstream);
        if(inputstream != null)
            inputstream.close();
        break MISSING_BLOCK_LABEL_83;
        Exception exception;
        exception;
        if(inputstream != null)
            inputstream.close();
        throw exception;
    }

    public GifImage(String s)
        throws IOException
    {
        this(Utilities.toURL(s));
    }

    public GifImage(byte abyte0[])
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream;
        block = new byte[256];
        blockSize = 0;
        dispose = 0;
        transparency = false;
        delay = 0;
        frames = new ArrayList();
        fromData = abyte0;
        bytearrayinputstream = null;
        bytearrayinputstream = new ByteArrayInputStream(abyte0);
        process(bytearrayinputstream);
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        break MISSING_BLOCK_LABEL_87;
        Exception exception;
        exception;
        if(bytearrayinputstream != null)
            bytearrayinputstream.close();
        throw exception;
    }

    public GifImage(InputStream inputstream)
        throws IOException
    {
        block = new byte[256];
        blockSize = 0;
        dispose = 0;
        transparency = false;
        delay = 0;
        frames = new ArrayList();
        process(inputstream);
    }

    public int getFrameCount()
    {
        return frames.size();
    }

    public Image getImage(int i)
    {
        GifFrame gifframe = (GifFrame)frames.get(i - 1);
        return gifframe.image;
    }

    public int[] getFramePosition(int i)
    {
        GifFrame gifframe = (GifFrame)frames.get(i - 1);
        return (new int[] {
            gifframe.ix, gifframe.iy
        });
    }

    public int[] getLogicalScreen()
    {
        return (new int[] {
            width, height
        });
    }

    void process(InputStream inputstream)
        throws IOException
    {
        in = new DataInputStream(new BufferedInputStream(inputstream));
        readHeader();
        readContents();
        if(frames.isEmpty())
            throw new IOException("The file does not contain any valid image.");
        else
            return;
    }

    protected void readHeader()
        throws IOException
    {
        String s = "";
        for(int i = 0; i < 6; i++)
            s = s + (char)in.read();

        if(!s.startsWith("GIF8"))
            throw new IOException("Gif signature nor found.");
        readLSD();
        if(gctFlag)
            m_global_table = readColorTable(m_gbpc);
    }

    protected void readLSD()
        throws IOException
    {
        width = readShort();
        height = readShort();
        int i = in.read();
        gctFlag = (i & 0x80) != 0;
        m_gbpc = (i & 7) + 1;
        bgIndex = in.read();
        pixelAspect = in.read();
    }

    protected int readShort()
        throws IOException
    {
        return in.read() | in.read() << 8;
    }

    protected int readBlock()
        throws IOException
    {
        blockSize = in.read();
        if(blockSize <= 0)
            return blockSize = 0;
        for(int i = 0; i < blockSize; i++)
        {
            int j = in.read();
            if(j < 0)
                return blockSize = i;
            block[i] = (byte)j;
        }

        return blockSize;
    }

    protected byte[] readColorTable(int i)
        throws IOException
    {
        int j = 1 << i;
        int k = 3 * j;
        i = newBpc(i);
        byte abyte0[] = new byte[(1 << i) * 3];
        in.readFully(abyte0, 0, k);
        return abyte0;
    }

    protected static int newBpc(int i)
    {
        switch(i)
        {
        case 3: // '\003'
            return 4;

        default:
            return 8;

        case 1: // '\001'
        case 2: // '\002'
        case 4: // '\004'
            return i;
        }
    }

    protected void readContents()
        throws IOException
    {
        boolean flag = false;
        do
        {
            if(flag)
                break;
            int i = in.read();
            switch(i)
            {
            case 44: // ','
                readImage();
                continue;

            case 33: // '!'
                int j = in.read();
                switch(j)
                {
                case 249: 
                    readGraphicControlExt();
                    break;

                case 255: 
                    readBlock();
                    skip();
                    break;

                default:
                    skip();
                    break;
                }
                break;

            default:
                flag = true;
                break;
            }
        } while(true);
    }

    protected void readImage()
        throws IOException
    {
        ix = readShort();
        iy = readShort();
        iw = readShort();
        ih = readShort();
        int i = in.read();
        lctFlag = (i & 0x80) != 0;
        interlace = (i & 0x40) != 0;
        lctSize = 2 << (i & 7);
        m_bpc = newBpc(m_gbpc);
        if(lctFlag)
        {
            m_curr_table = readColorTable((i & 7) + 1);
            m_bpc = newBpc((i & 7) + 1);
        } else
        {
            m_curr_table = m_global_table;
        }
        if(transparency && transIndex >= m_curr_table.length / 3)
            transparency = false;
        if(transparency && m_bpc == 1)
        {
            byte abyte0[] = new byte[12];
            System.arraycopy(m_curr_table, 0, abyte0, 0, 6);
            m_curr_table = abyte0;
            m_bpc = 2;
        }
        boolean flag = decodeImageData();
        if(!flag)
            skip();
        ImgRaw imgraw = null;
        try
        {
            imgraw = new ImgRaw(iw, ih, 1, m_bpc, m_out);
            PdfArray pdfarray = new PdfArray();
            pdfarray.add(PdfName.INDEXED);
            pdfarray.add(PdfName.DEVICERGB);
            int j = m_curr_table.length;
            pdfarray.add(new PdfNumber(j / 3 - 1));
            pdfarray.add(new PdfString(m_curr_table));
            PdfDictionary pdfdictionary = new PdfDictionary();
            pdfdictionary.put(PdfName.COLORSPACE, pdfarray);
            imgraw.setAdditional(pdfdictionary);
            if(transparency)
                imgraw.setTransparency(new int[] {
                    transIndex, transIndex
                });
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        imgraw.setOriginalType(3);
        imgraw.setOriginalData(fromData);
        imgraw.setUrl(fromUrl);
        GifFrame gifframe = new GifFrame();
        gifframe.image = imgraw;
        gifframe.ix = ix;
        gifframe.iy = iy;
        frames.add(gifframe);
    }

    protected boolean decodeImageData()
        throws IOException
    {
        byte byte0 = -1;
        int i = iw * ih;
        boolean flag = false;
        if(prefix == null)
            prefix = new short[4096];
        if(suffix == null)
            suffix = new byte[4096];
        if(pixelStack == null)
            pixelStack = new byte[4097];
        m_line_stride = (iw * m_bpc + 7) / 8;
        m_out = new byte[m_line_stride * ih];
        int k4 = 1;
        byte byte1 = ((byte)(interlace ? 8 : 1));
        int l4 = 0;
        int i5 = 0;
        int k3 = in.read();
        int k = 1 << k3;
        int j1 = k + 1;
        int j = k + 2;
        int l1 = byte0;
        int i1 = k3 + 1;
        int l = (1 << i1) - 1;
        for(int j2 = 0; j2 < k; j2++)
        {
            prefix[j2] = 0;
            suffix[j2] = (byte)j2;
        }

        int i2;
        int l2;
        int l3;
        int i4;
        int j4;
        int j3 = i2 = l2 = l3 = i4 = j4 = 0;
        int i3 = 0;
        do
        {
            if(i3 >= i)
                break;
            if(i4 == 0)
            {
                if(i2 < i1)
                {
                    if(l2 == 0)
                    {
                        l2 = readBlock();
                        if(l2 <= 0)
                        {
                            flag = true;
                            break;
                        }
                        j4 = 0;
                    }
                    j3 += (block[j4] & 0xff) << i2;
                    i2 += 8;
                    j4++;
                    l2--;
                    continue;
                }
                int k2 = j3 & l;
                j3 >>= i1;
                i2 -= i1;
                if(k2 > j || k2 == j1)
                    break;
                if(k2 == k)
                {
                    i1 = k3 + 1;
                    l = (1 << i1) - 1;
                    j = k + 2;
                    l1 = byte0;
                    continue;
                }
                if(l1 == byte0)
                {
                    pixelStack[i4++] = suffix[k2];
                    l1 = k2;
                    l3 = k2;
                    continue;
                }
                int k1 = k2;
                if(k2 == j)
                {
                    pixelStack[i4++] = (byte)l3;
                    k2 = l1;
                }
                for(; k2 > k; k2 = prefix[k2])
                    pixelStack[i4++] = suffix[k2];

                l3 = suffix[k2] & 0xff;
                if(j >= 4096)
                    break;
                pixelStack[i4++] = (byte)l3;
                prefix[j] = (short)l1;
                suffix[j] = (byte)l3;
                if((++j & l) == 0 && j < 4096)
                {
                    i1++;
                    l += j;
                }
                l1 = k1;
            }
            i4--;
            i3++;
            setPixel(i5, l4, pixelStack[i4]);
            if(++i5 >= iw)
            {
                i5 = 0;
                l4 += byte1;
                if(l4 >= ih)
                    if(interlace)
                    {
                        do
                            switch(++k4)
                            {
                            case 2: // '\002'
                                l4 = 4;
                                break;

                            case 3: // '\003'
                                l4 = 2;
                                byte1 = 4;
                                break;

                            case 4: // '\004'
                                l4 = 1;
                                byte1 = 2;
                                break;

                            default:
                                l4 = ih - 1;
                                byte1 = 0;
                                break;
                            }
                        while(l4 >= ih);
                    } else
                    {
                        l4 = ih - 1;
                        byte1 = 0;
                    }
            }
        } while(true);
        return flag;
    }

    protected void setPixel(int i, int j, int k)
    {
        if(m_bpc == 8)
        {
            int l = i + iw * j;
            m_out[l] = (byte)k;
        } else
        {
            int i1 = m_line_stride * j + i / (8 / m_bpc);
            int j1 = k << 8 - m_bpc * (i % (8 / m_bpc)) - m_bpc;
            m_out[i1] |= j1;
        }
    }

    protected void resetFrame()
    {
    }

    protected void readGraphicControlExt()
        throws IOException
    {
        in.read();
        int i = in.read();
        dispose = (i & 0x1c) >> 2;
        if(dispose == 0)
            dispose = 1;
        transparency = (i & 1) != 0;
        delay = readShort() * 10;
        transIndex = in.read();
        in.read();
    }

    protected void skip()
        throws IOException
    {
        do
            readBlock();
        while(blockSize > 0);
    }

    protected DataInputStream in;
    protected int width;
    protected int height;
    protected boolean gctFlag;
    protected int bgIndex;
    protected int bgColor;
    protected int pixelAspect;
    protected boolean lctFlag;
    protected boolean interlace;
    protected int lctSize;
    protected int ix;
    protected int iy;
    protected int iw;
    protected int ih;
    protected byte block[];
    protected int blockSize;
    protected int dispose;
    protected boolean transparency;
    protected int delay;
    protected int transIndex;
    protected static final int MaxStackSize = 4096;
    protected short prefix[];
    protected byte suffix[];
    protected byte pixelStack[];
    protected byte pixels[];
    protected byte m_out[];
    protected int m_bpc;
    protected int m_gbpc;
    protected byte m_global_table[];
    protected byte m_local_table[];
    protected byte m_curr_table[];
    protected int m_line_stride;
    protected byte fromData[];
    protected URL fromUrl;
    protected ArrayList frames;
}
