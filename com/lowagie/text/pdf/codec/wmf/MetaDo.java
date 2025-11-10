// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec.wmf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.codec.BmpImage;
import java.awt.Point;
import java.io.*;
import java.net.URL;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf.codec.wmf:
//            MetaState, InputMeta, MetaObject, MetaPen, 
//            MetaBrush, MetaFont

public class MetaDo
{

    public MetaDo(InputStream inputstream, PdfContentByte pdfcontentbyte)
    {
        state = new MetaState();
        cb = pdfcontentbyte;
        in = new InputMeta(inputstream);
    }

    public void readAll()
        throws IOException, DocumentException
    {
        if(in.readInt() != 0x9ac6cdd7)
            throw new DocumentException("Not a placeable windows metafile");
        in.readWord();
        left = in.readShort();
        top = in.readShort();
        right = in.readShort();
        bottom = in.readShort();
        inch = in.readWord();
        state.setScalingX(((float)(right - left) / (float)inch) * 72F);
        state.setScalingY(((float)(bottom - top) / (float)inch) * 72F);
        state.setOffsetWx(left);
        state.setOffsetWy(top);
        state.setExtentWx(right - left);
        state.setExtentWy(bottom - top);
        in.readInt();
        in.readWord();
        in.skip(18);
        cb.setLineCap(1);
        cb.setLineJoin(1);
        do
        {
            int k = in.getLength();
            int i = in.readInt();
            if(i >= 3)
            {
                int j = in.readWord();
                switch(j)
                {
                case 0: // '\0'
                default:
                    break;

                case 247: 
                case 322: 
                case 1791: 
                    state.addMetaObject(new MetaObject());
                    break;

                case 762: 
                    MetaPen metapen = new MetaPen();
                    metapen.init(in);
                    state.addMetaObject(metapen);
                    break;

                case 764: 
                    MetaBrush metabrush = new MetaBrush();
                    metabrush.init(in);
                    state.addMetaObject(metabrush);
                    break;

                case 763: 
                    MetaFont metafont = new MetaFont();
                    metafont.init(in);
                    state.addMetaObject(metafont);
                    break;

                case 301: 
                    int l = in.readWord();
                    state.selectMetaObject(l, cb);
                    break;

                case 496: 
                    int i1 = in.readWord();
                    state.deleteMetaObject(i1);
                    break;

                case 30: // '\036'
                    state.saveState(cb);
                    break;

                case 295: 
                    int j1 = in.readShort();
                    state.restoreState(j1, cb);
                    break;

                case 523: 
                    state.setOffsetWy(in.readShort());
                    state.setOffsetWx(in.readShort());
                    break;

                case 524: 
                    state.setExtentWy(in.readShort());
                    state.setExtentWx(in.readShort());
                    break;

                case 532: 
                    int k1 = in.readShort();
                    Point point = new Point(in.readShort(), k1);
                    state.setCurrentPoint(point);
                    break;

                case 531: 
                    int l1 = in.readShort();
                    int l3 = in.readShort();
                    Point point1 = state.getCurrentPoint();
                    cb.moveTo(state.transformX(point1.x), state.transformY(point1.y));
                    cb.lineTo(state.transformX(l3), state.transformY(l1));
                    cb.stroke();
                    state.setCurrentPoint(new Point(l3, l1));
                    break;

                case 805: 
                    state.setLineJoinPolygon(cb);
                    int i2 = in.readWord();
                    int i4 = in.readShort();
                    int l5 = in.readShort();
                    cb.moveTo(state.transformX(i4), state.transformY(l5));
                    for(int j8 = 1; j8 < i2; j8++)
                    {
                        int j4 = in.readShort();
                        int i6 = in.readShort();
                        cb.lineTo(state.transformX(j4), state.transformY(i6));
                    }

                    cb.stroke();
                    break;

                case 804: 
                    if(isNullStrokeFill(false))
                        break;
                    int j2 = in.readWord();
                    int k4 = in.readShort();
                    int j6 = in.readShort();
                    cb.moveTo(state.transformX(k4), state.transformY(j6));
                    for(int k8 = 1; k8 < j2; k8++)
                    {
                        int l9 = in.readShort();
                        int i11 = in.readShort();
                        cb.lineTo(state.transformX(l9), state.transformY(i11));
                    }

                    cb.lineTo(state.transformX(k4), state.transformY(j6));
                    strokeAndFill();
                    break;

                case 1336: 
                    if(isNullStrokeFill(false))
                        break;
                    int k2 = in.readWord();
                    int ai[] = new int[k2];
                    for(int k6 = 0; k6 < ai.length; k6++)
                        ai[k6] = in.readWord();

                    for(int l6 = 0; l6 < ai.length; l6++)
                    {
                        int l8 = ai[l6];
                        int i10 = in.readShort();
                        int j11 = in.readShort();
                        cb.moveTo(state.transformX(i10), state.transformY(j11));
                        for(int i12 = 1; i12 < l8; i12++)
                        {
                            int k12 = in.readShort();
                            int i13 = in.readShort();
                            cb.lineTo(state.transformX(k12), state.transformY(i13));
                        }

                        cb.lineTo(state.transformX(i10), state.transformY(j11));
                    }

                    strokeAndFill();
                    break;

                case 1048: 
                    if(!isNullStrokeFill(state.getLineNeutral()))
                    {
                        int l2 = in.readShort();
                        int l4 = in.readShort();
                        int i7 = in.readShort();
                        int i9 = in.readShort();
                        cb.arc(state.transformX(i9), state.transformY(l2), state.transformX(l4), state.transformY(i7), 0.0F, 360F);
                        strokeAndFill();
                    }
                    break;

                case 2071: 
                    if(isNullStrokeFill(state.getLineNeutral()))
                        break;
                    float f = state.transformY(in.readShort());
                    float f6 = state.transformX(in.readShort());
                    float f12 = state.transformY(in.readShort());
                    float f18 = state.transformX(in.readShort());
                    float f24 = state.transformY(in.readShort());
                    float f28 = state.transformX(in.readShort());
                    float f33 = state.transformY(in.readShort());
                    float f37 = state.transformX(in.readShort());
                    float f41 = (f28 + f37) / 2.0F;
                    float f45 = (f33 + f24) / 2.0F;
                    float f48 = getArc(f41, f45, f18, f12);
                    float f51 = getArc(f41, f45, f6, f);
                    f51 -= f48;
                    if(f51 <= 0.0F)
                        f51 += 360F;
                    cb.arc(f37, f24, f28, f33, f48, f51);
                    cb.stroke();
                    break;

                case 2074: 
                    if(isNullStrokeFill(state.getLineNeutral()))
                        break;
                    float f1 = state.transformY(in.readShort());
                    float f7 = state.transformX(in.readShort());
                    float f13 = state.transformY(in.readShort());
                    float f19 = state.transformX(in.readShort());
                    float f25 = state.transformY(in.readShort());
                    float f29 = state.transformX(in.readShort());
                    float f34 = state.transformY(in.readShort());
                    float f38 = state.transformX(in.readShort());
                    float f42 = (f29 + f38) / 2.0F;
                    float f46 = (f34 + f25) / 2.0F;
                    float f49 = getArc(f42, f46, f19, f13);
                    float f52 = getArc(f42, f46, f7, f1);
                    f52 -= f49;
                    if(f52 <= 0.0F)
                        f52 += 360F;
                    ArrayList arraylist = PdfContentByte.bezierArc(f38, f25, f29, f34, f49, f52);
                    if(arraylist.isEmpty())
                        break;
                    float af[] = (float[])arraylist.get(0);
                    cb.moveTo(f42, f46);
                    cb.lineTo(af[0], af[1]);
                    for(int l13 = 0; l13 < arraylist.size(); l13++)
                    {
                        float af1[] = (float[])arraylist.get(l13);
                        cb.curveTo(af1[2], af1[3], af1[4], af1[5], af1[6], af1[7]);
                    }

                    cb.lineTo(f42, f46);
                    strokeAndFill();
                    break;

                case 2096: 
                    if(isNullStrokeFill(state.getLineNeutral()))
                        break;
                    float f2 = state.transformY(in.readShort());
                    float f8 = state.transformX(in.readShort());
                    float f14 = state.transformY(in.readShort());
                    float f20 = state.transformX(in.readShort());
                    float f26 = state.transformY(in.readShort());
                    float f30 = state.transformX(in.readShort());
                    float f35 = state.transformY(in.readShort());
                    float f39 = state.transformX(in.readShort());
                    float f43 = (f30 + f39) / 2.0F;
                    float f47 = (f35 + f26) / 2.0F;
                    float f50 = getArc(f43, f47, f20, f14);
                    float f53 = getArc(f43, f47, f8, f2);
                    f53 -= f50;
                    if(f53 <= 0.0F)
                        f53 += 360F;
                    ArrayList arraylist1 = PdfContentByte.bezierArc(f39, f26, f30, f35, f50, f53);
                    if(arraylist1.isEmpty())
                        break;
                    float af2[] = (float[])arraylist1.get(0);
                    f43 = af2[0];
                    f47 = af2[1];
                    cb.moveTo(f43, f47);
                    for(int i14 = 0; i14 < arraylist1.size(); i14++)
                    {
                        float af3[] = (float[])arraylist1.get(i14);
                        cb.curveTo(af3[2], af3[3], af3[4], af3[5], af3[6], af3[7]);
                    }

                    cb.lineTo(f43, f47);
                    strokeAndFill();
                    break;

                case 1051: 
                    if(!isNullStrokeFill(true))
                    {
                        float f3 = state.transformY(in.readShort());
                        float f9 = state.transformX(in.readShort());
                        float f15 = state.transformY(in.readShort());
                        float f21 = state.transformX(in.readShort());
                        cb.rectangle(f21, f3, f9 - f21, f15 - f3);
                        strokeAndFill();
                    }
                    break;

                case 1564: 
                    if(!isNullStrokeFill(true))
                    {
                        float f4 = state.transformY(0) - state.transformY(in.readShort());
                        float f10 = state.transformX(in.readShort()) - state.transformX(0);
                        float f16 = state.transformY(in.readShort());
                        float f22 = state.transformX(in.readShort());
                        float f27 = state.transformY(in.readShort());
                        float f31 = state.transformX(in.readShort());
                        cb.roundRectangle(f31, f16, f22 - f31, f27 - f16, (f4 + f10) / 4F);
                        strokeAndFill();
                    }
                    break;

                case 1046: 
                    float f5 = state.transformY(in.readShort());
                    float f11 = state.transformX(in.readShort());
                    float f17 = state.transformY(in.readShort());
                    float f23 = state.transformX(in.readShort());
                    cb.rectangle(f23, f5, f11 - f23, f17 - f5);
                    cb.eoClip();
                    cb.newPath();
                    break;

                case 2610: 
                    int i3 = in.readShort();
                    int i5 = in.readShort();
                    int j7 = in.readWord();
                    int j9 = in.readWord();
                    int j10 = 0;
                    int k11 = 0;
                    int j12 = 0;
                    int l12 = 0;
                    if((j9 & 6) != 0)
                    {
                        j10 = in.readShort();
                        k11 = in.readShort();
                        j12 = in.readShort();
                        l12 = in.readShort();
                    }
                    byte abyte1[] = new byte[j7];
                    int j13 = 0;
                    do
                    {
                        if(j13 >= j7)
                            break;
                        byte byte1 = (byte)in.readByte();
                        if(byte1 == 0)
                            break;
                        abyte1[j13] = byte1;
                        j13++;
                    } while(true);
                    String s1;
                    try
                    {
                        s1 = new String(abyte1, 0, j13, "Cp1252");
                    }
                    catch(UnsupportedEncodingException unsupportedencodingexception1)
                    {
                        s1 = new String(abyte1, 0, j13);
                    }
                    outputText(i5, i3, j9, j10, k11, j12, l12, s1);
                    break;

                case 1313: 
                    int j3 = in.readWord();
                    byte abyte0[] = new byte[j3];
                    int k7 = 0;
                    do
                    {
                        if(k7 >= j3)
                            break;
                        byte byte0 = (byte)in.readByte();
                        if(byte0 == 0)
                            break;
                        abyte0[k7] = byte0;
                        k7++;
                    } while(true);
                    String s;
                    try
                    {
                        s = new String(abyte0, 0, k7, "Cp1252");
                    }
                    catch(UnsupportedEncodingException unsupportedencodingexception)
                    {
                        s = new String(abyte0, 0, k7);
                    }
                    j3 = j3 + 1 & 0xfffe;
                    in.skip(j3 - k7);
                    int k10 = in.readShort();
                    int l11 = in.readShort();
                    outputText(l11, k10, 0, 0, 0, 0, 0, s);
                    break;

                case 513: 
                    state.setCurrentBackgroundColor(in.readColor());
                    break;

                case 521: 
                    state.setCurrentTextColor(in.readColor());
                    break;

                case 302: 
                    state.setTextAlign(in.readWord());
                    break;

                case 258: 
                    state.setBackgroundMode(in.readWord());
                    break;

                case 262: 
                    state.setPolyFillMode(in.readWord());
                    break;

                case 1055: 
                    java.awt.Color color = in.readColor();
                    int j5 = in.readShort();
                    int l7 = in.readShort();
                    cb.saveState();
                    cb.setColorFill(color);
                    cb.rectangle(state.transformX(l7), state.transformY(j5), 0.2F, 0.2F);
                    cb.fill();
                    cb.restoreState();
                    break;

                case 2881: 
                case 3907: 
                    int k3 = in.readInt();
                    if(j == 3907)
                        in.readWord();
                    int k5 = in.readShort();
                    int i8 = in.readShort();
                    int k9 = in.readShort();
                    int l10 = in.readShort();
                    float f32 = state.transformY(in.readShort()) - state.transformY(0);
                    float f36 = state.transformX(in.readShort()) - state.transformX(0);
                    float f40 = state.transformY(in.readShort());
                    float f44 = state.transformX(in.readShort());
                    byte abyte2[] = new byte[i * 2 - (in.getLength() - k)];
                    for(int k13 = 0; k13 < abyte2.length; k13++)
                        abyte2[k13] = (byte)in.readByte();

                    try
                    {
                        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte2);
                        Image image = BmpImage.getImage(bytearrayinputstream, true, abyte2.length);
                        cb.saveState();
                        cb.rectangle(f44, f40, f36, f32);
                        cb.clip();
                        cb.newPath();
                        image.scaleAbsolute((f36 * image.getWidth()) / (float)i8, (-f32 * image.getHeight()) / (float)k5);
                        image.setAbsolutePosition(f44 - (f36 * (float)l10) / (float)i8, (f40 + (f32 * (float)k9) / (float)k5) - image.getScaledHeight());
                        cb.addImage(image);
                        cb.restoreState();
                    }
                    catch(Exception exception) { }
                    break;
                }
                in.skip(i * 2 - (in.getLength() - k));
            } else
            {
                state.cleanup(cb);
                return;
            }
        } while(true);
    }

    public void outputText(int i, int j, int k, int l, int i1, int j1, int k1, 
            String s)
    {
        MetaFont metafont = state.getCurrentFont();
        float f = state.transformX(i);
        float f1 = state.transformY(j);
        float f2 = state.transformAngle(metafont.getAngle());
        float f3 = (float)Math.sin(f2);
        float f4 = (float)Math.cos(f2);
        float f5 = metafont.getFontSize(state);
        BaseFont basefont = metafont.getFont();
        int l1 = state.getTextAlign();
        float f6 = basefont.getWidthPoint(s, f5);
        float f7 = 0.0F;
        float f8 = 0.0F;
        float f9 = basefont.getFontDescriptor(3, f5);
        float f10 = basefont.getFontDescriptor(8, f5);
        cb.saveState();
        cb.concatCTM(f4, f3, -f3, f4, f, f1);
        if((l1 & 6) == 6)
            f7 = -f6 / 2.0F;
        else
        if((l1 & 2) == 2)
            f7 = -f6;
        if((l1 & 0x18) == 24)
            f8 = 0.0F;
        else
        if((l1 & 8) == 8)
            f8 = -f9;
        else
            f8 = -f10;
        if(state.getBackgroundMode() == 2)
        {
            java.awt.Color color = state.getCurrentBackgroundColor();
            cb.setColorFill(color);
            cb.rectangle(f7, f8 + f9, f6, f10 - f9);
            cb.fill();
        }
        java.awt.Color color1 = state.getCurrentTextColor();
        cb.setColorFill(color1);
        cb.beginText();
        cb.setFontAndSize(basefont, f5);
        cb.setTextMatrix(f7, f8);
        cb.showText(s);
        cb.endText();
        if(metafont.isUnderline())
        {
            cb.rectangle(f7, f8 - f5 / 4F, f6, f5 / 15F);
            cb.fill();
        }
        if(metafont.isStrikeout())
        {
            cb.rectangle(f7, f8 + f5 / 3F, f6, f5 / 15F);
            cb.fill();
        }
        cb.restoreState();
    }

    public boolean isNullStrokeFill(boolean flag)
    {
        MetaPen metapen = state.getCurrentPen();
        MetaBrush metabrush = state.getCurrentBrush();
        boolean flag1 = metapen.getStyle() == 5;
        int i = metabrush.getStyle();
        boolean flag2 = i == 0 || i == 2 && state.getBackgroundMode() == 2;
        boolean flag3 = flag1 && !flag2;
        if(!flag1)
            if(flag)
                state.setLineJoinRectangle(cb);
            else
                state.setLineJoinPolygon(cb);
        return flag3;
    }

    public void strokeAndFill()
    {
        MetaPen metapen = state.getCurrentPen();
        MetaBrush metabrush = state.getCurrentBrush();
        int i = metapen.getStyle();
        int j = metabrush.getStyle();
        if(i == 5)
        {
            cb.closePath();
            if(state.getPolyFillMode() == 1)
                cb.eoFill();
            else
                cb.fill();
        } else
        {
            boolean flag = j == 0 || j == 2 && state.getBackgroundMode() == 2;
            if(flag)
            {
                if(state.getPolyFillMode() == 1)
                    cb.closePathEoFillStroke();
                else
                    cb.closePathFillStroke();
            } else
            {
                cb.closePathStroke();
            }
        }
    }

    static float getArc(float f, float f1, float f2, float f3)
    {
        double d = Math.atan2(f3 - f1, f2 - f);
        if(d < 0.0D)
            d += 6.2831853071795862D;
        return (float)((d / 3.1415926535897931D) * 180D);
    }

    public static byte[] wrapBMP(Image image)
        throws IOException
    {
        if(image.getOriginalType() != 4)
            throw new IOException("Only BMP can be wrapped in WMF.");
        byte abyte0[] = null;
        if(image.getOriginalData() == null)
        {
            InputStream inputstream = image.getUrl().openStream();
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            for(int j = 0; (j = inputstream.read()) != -1;)
                bytearrayoutputstream.write(j);

            inputstream.close();
            abyte0 = bytearrayoutputstream.toByteArray();
        } else
        {
            abyte0 = image.getOriginalData();
        }
        int i = (abyte0.length - 14) + 1 >>> 1;
        ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
        writeWord(bytearrayoutputstream1, 1);
        writeWord(bytearrayoutputstream1, 9);
        writeWord(bytearrayoutputstream1, 768);
        writeDWord(bytearrayoutputstream1, 23 + (13 + i) + 3);
        writeWord(bytearrayoutputstream1, 1);
        writeDWord(bytearrayoutputstream1, 14 + i);
        writeWord(bytearrayoutputstream1, 0);
        writeDWord(bytearrayoutputstream1, 4);
        writeWord(bytearrayoutputstream1, 259);
        writeWord(bytearrayoutputstream1, 8);
        writeDWord(bytearrayoutputstream1, 5);
        writeWord(bytearrayoutputstream1, 523);
        writeWord(bytearrayoutputstream1, 0);
        writeWord(bytearrayoutputstream1, 0);
        writeDWord(bytearrayoutputstream1, 5);
        writeWord(bytearrayoutputstream1, 524);
        writeWord(bytearrayoutputstream1, (int)image.getHeight());
        writeWord(bytearrayoutputstream1, (int)image.getWidth());
        writeDWord(bytearrayoutputstream1, 13 + i);
        writeWord(bytearrayoutputstream1, 2881);
        writeDWord(bytearrayoutputstream1, 0xcc0020);
        writeWord(bytearrayoutputstream1, (int)image.getHeight());
        writeWord(bytearrayoutputstream1, (int)image.getWidth());
        writeWord(bytearrayoutputstream1, 0);
        writeWord(bytearrayoutputstream1, 0);
        writeWord(bytearrayoutputstream1, (int)image.getHeight());
        writeWord(bytearrayoutputstream1, (int)image.getWidth());
        writeWord(bytearrayoutputstream1, 0);
        writeWord(bytearrayoutputstream1, 0);
        bytearrayoutputstream1.write(abyte0, 14, abyte0.length - 14);
        if((abyte0.length & 1) == 1)
            bytearrayoutputstream1.write(0);
        writeDWord(bytearrayoutputstream1, 3);
        writeWord(bytearrayoutputstream1, 0);
        bytearrayoutputstream1.close();
        return bytearrayoutputstream1.toByteArray();
    }

    public static void writeWord(OutputStream outputstream, int i)
        throws IOException
    {
        outputstream.write(i & 0xff);
        outputstream.write(i >>> 8 & 0xff);
    }

    public static void writeDWord(OutputStream outputstream, int i)
        throws IOException
    {
        writeWord(outputstream, i & 0xffff);
        writeWord(outputstream, i >>> 16 & 0xffff);
    }

    public static final int META_SETBKCOLOR = 513;
    public static final int META_SETBKMODE = 258;
    public static final int META_SETMAPMODE = 259;
    public static final int META_SETROP2 = 260;
    public static final int META_SETRELABS = 261;
    public static final int META_SETPOLYFILLMODE = 262;
    public static final int META_SETSTRETCHBLTMODE = 263;
    public static final int META_SETTEXTCHAREXTRA = 264;
    public static final int META_SETTEXTCOLOR = 521;
    public static final int META_SETTEXTJUSTIFICATION = 522;
    public static final int META_SETWINDOWORG = 523;
    public static final int META_SETWINDOWEXT = 524;
    public static final int META_SETVIEWPORTORG = 525;
    public static final int META_SETVIEWPORTEXT = 526;
    public static final int META_OFFSETWINDOWORG = 527;
    public static final int META_SCALEWINDOWEXT = 1040;
    public static final int META_OFFSETVIEWPORTORG = 529;
    public static final int META_SCALEVIEWPORTEXT = 1042;
    public static final int META_LINETO = 531;
    public static final int META_MOVETO = 532;
    public static final int META_EXCLUDECLIPRECT = 1045;
    public static final int META_INTERSECTCLIPRECT = 1046;
    public static final int META_ARC = 2071;
    public static final int META_ELLIPSE = 1048;
    public static final int META_FLOODFILL = 1049;
    public static final int META_PIE = 2074;
    public static final int META_RECTANGLE = 1051;
    public static final int META_ROUNDRECT = 1564;
    public static final int META_PATBLT = 1565;
    public static final int META_SAVEDC = 30;
    public static final int META_SETPIXEL = 1055;
    public static final int META_OFFSETCLIPRGN = 544;
    public static final int META_TEXTOUT = 1313;
    public static final int META_BITBLT = 2338;
    public static final int META_STRETCHBLT = 2851;
    public static final int META_POLYGON = 804;
    public static final int META_POLYLINE = 805;
    public static final int META_ESCAPE = 1574;
    public static final int META_RESTOREDC = 295;
    public static final int META_FILLREGION = 552;
    public static final int META_FRAMEREGION = 1065;
    public static final int META_INVERTREGION = 298;
    public static final int META_PAINTREGION = 299;
    public static final int META_SELECTCLIPREGION = 300;
    public static final int META_SELECTOBJECT = 301;
    public static final int META_SETTEXTALIGN = 302;
    public static final int META_CHORD = 2096;
    public static final int META_SETMAPPERFLAGS = 561;
    public static final int META_EXTTEXTOUT = 2610;
    public static final int META_SETDIBTODEV = 3379;
    public static final int META_SELECTPALETTE = 564;
    public static final int META_REALIZEPALETTE = 53;
    public static final int META_ANIMATEPALETTE = 1078;
    public static final int META_SETPALENTRIES = 55;
    public static final int META_POLYPOLYGON = 1336;
    public static final int META_RESIZEPALETTE = 313;
    public static final int META_DIBBITBLT = 2368;
    public static final int META_DIBSTRETCHBLT = 2881;
    public static final int META_DIBCREATEPATTERNBRUSH = 322;
    public static final int META_STRETCHDIB = 3907;
    public static final int META_EXTFLOODFILL = 1352;
    public static final int META_DELETEOBJECT = 496;
    public static final int META_CREATEPALETTE = 247;
    public static final int META_CREATEPATTERNBRUSH = 505;
    public static final int META_CREATEPENINDIRECT = 762;
    public static final int META_CREATEFONTINDIRECT = 763;
    public static final int META_CREATEBRUSHINDIRECT = 764;
    public static final int META_CREATEREGION = 1791;
    public PdfContentByte cb;
    public InputMeta in;
    int left;
    int top;
    int right;
    int bottom;
    int inch;
    MetaState state;
}
