// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.pdf.RandomAccessFileOrArray;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;

public class JBIG2SegmentReader
{
    public static class JBIG2Page
    {

        public byte[] getData(boolean flag)
            throws IOException
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            Iterator iterator = segs.keySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Integer integer = (Integer)iterator.next();
                JBIG2Segment jbig2segment = (JBIG2Segment)segs.get(integer);
                if(!flag || jbig2segment.type != 51 && jbig2segment.type != 49)
                {
                    if(flag)
                    {
                        byte abyte0[] = JBIG2SegmentReader.copyByteArray(jbig2segment.headerData);
                        if(jbig2segment.page_association_size)
                        {
                            abyte0[jbig2segment.page_association_offset] = 0;
                            abyte0[jbig2segment.page_association_offset + 1] = 0;
                            abyte0[jbig2segment.page_association_offset + 2] = 0;
                            abyte0[jbig2segment.page_association_offset + 3] = 1;
                        } else
                        {
                            abyte0[jbig2segment.page_association_offset] = 1;
                        }
                        bytearrayoutputstream.write(abyte0);
                    } else
                    {
                        bytearrayoutputstream.write(jbig2segment.headerData);
                    }
                    bytearrayoutputstream.write(jbig2segment.data);
                }
            } while(true);
            bytearrayoutputstream.close();
            return bytearrayoutputstream.toByteArray();
        }

        public void addSegment(JBIG2Segment jbig2segment)
        {
            segs.put(new Integer(jbig2segment.segmentNumber), jbig2segment);
        }

        public final int page;
        private final JBIG2SegmentReader sr;
        private final SortedMap segs = new TreeMap();
        public int pageBitmapWidth;
        public int pageBitmapHeight;

        public JBIG2Page(int i, JBIG2SegmentReader jbig2segmentreader)
        {
            pageBitmapWidth = -1;
            pageBitmapHeight = -1;
            page = i;
            sr = jbig2segmentreader;
        }
    }

    public static class JBIG2Segment
        implements Comparable
    {

        public int compareTo(Object obj)
        {
            return compareTo((JBIG2Segment)obj);
        }

        public int compareTo(JBIG2Segment jbig2segment)
        {
            return segmentNumber - jbig2segment.segmentNumber;
        }

        public final int segmentNumber;
        public long dataLength;
        public int page;
        public int referredToSegmentNumbers[];
        public boolean segmentRetentionFlags[];
        public int type;
        public boolean deferredNonRetain;
        public int countOfReferredToSegments;
        public byte data[];
        public byte headerData[];
        public boolean page_association_size;
        public int page_association_offset;

        public JBIG2Segment(int i)
        {
            dataLength = -1L;
            page = -1;
            referredToSegmentNumbers = null;
            segmentRetentionFlags = null;
            type = -1;
            deferredNonRetain = false;
            countOfReferredToSegments = -1;
            data = null;
            headerData = null;
            page_association_size = false;
            page_association_offset = -1;
            segmentNumber = i;
        }
    }


    public JBIG2SegmentReader(RandomAccessFileOrArray randomaccessfileorarray)
        throws IOException
    {
        number_of_pages = -1;
        read = false;
        ra = randomaccessfileorarray;
    }

    public static byte[] copyByteArray(byte abyte0[])
    {
        byte abyte1[] = new byte[abyte0.length];
        System.arraycopy(abyte0, 0, abyte1, 0, abyte0.length);
        return abyte1;
    }

    public void read()
        throws IOException
    {
        if(read)
            throw new IllegalStateException("already attempted a read() on this Jbig2 File");
        read = true;
        readFileHeader();
        if(sequential)
        {
            do
            {
                JBIG2Segment jbig2segment = readHeader();
                readSegment(jbig2segment);
                segments.put(new Integer(jbig2segment.segmentNumber), jbig2segment);
            } while(ra.getFilePointer() < ra.length());
        } else
        {
            JBIG2Segment jbig2segment1;
            do
            {
                jbig2segment1 = readHeader();
                segments.put(new Integer(jbig2segment1.segmentNumber), jbig2segment1);
            } while(jbig2segment1.type != 51);
            for(Iterator iterator = segments.keySet().iterator(); iterator.hasNext(); readSegment((JBIG2Segment)segments.get(iterator.next())));
        }
    }

    void readSegment(JBIG2Segment jbig2segment)
        throws IOException
    {
        int i = ra.getFilePointer();
        if(jbig2segment.dataLength == 0xffffffffL)
            return;
        byte abyte0[] = new byte[(int)jbig2segment.dataLength];
        ra.read(abyte0);
        jbig2segment.data = abyte0;
        if(jbig2segment.type == 48)
        {
            int j = ra.getFilePointer();
            ra.seek(i);
            int k = ra.readInt();
            int l = ra.readInt();
            ra.seek(j);
            JBIG2Page jbig2page = (JBIG2Page)pages.get(new Integer(jbig2segment.page));
            if(jbig2page == null)
                throw new IllegalStateException("referring to widht/height of page we havent seen yet? " + jbig2segment.page);
            jbig2page.pageBitmapWidth = k;
            jbig2page.pageBitmapHeight = l;
        }
    }

    JBIG2Segment readHeader()
        throws IOException
    {
        int i = ra.getFilePointer();
        int j = ra.readInt();
        JBIG2Segment jbig2segment = new JBIG2Segment(j);
        int k = ra.read();
        boolean flag = (k & 0x80) == 128;
        jbig2segment.deferredNonRetain = flag;
        boolean flag1 = (k & 0x40) == 64;
        int l = k & 0x3f;
        jbig2segment.type = l;
        int i1 = ra.read();
        int j1 = (i1 & 0xe0) >> 5;
        int ai[] = null;
        boolean aflag[] = null;
        if(j1 == 7)
        {
            ra.seek(ra.getFilePointer() - 1);
            j1 = ra.readInt() & 0x1fffffff;
            aflag = new boolean[j1 + 1];
            int k1 = 0;
            int k2 = 0;
            do
            {
                int i3 = k1 % 8;
                if(i3 == 0)
                    k2 = ra.read();
                aflag[k1] = (1 << i3 & k2) >> i3 == 1;
            } while(++k1 <= j1);
        } else
        if(j1 <= 4)
        {
            aflag = new boolean[j1 + 1];
            i1 &= 0x1f;
            for(int l1 = 0; l1 <= j1; l1++)
                aflag[l1] = (1 << l1 & i1) >> l1 == 1;

        } else
        if(j1 == 5 || j1 == 6)
            throw new IllegalStateException("count of referred-to segments had bad value in header for segment " + j + " starting at " + i);
        jbig2segment.segmentRetentionFlags = aflag;
        jbig2segment.countOfReferredToSegments = j1;
        ai = new int[j1 + 1];
        for(int i2 = 1; i2 <= j1; i2++)
        {
            if(j <= 256)
            {
                ai[i2] = ra.read();
                continue;
            }
            if(j <= 0x10000)
                ai[i2] = ra.readUnsignedShort();
            else
                ai[i2] = (int)ra.readUnsignedInt();
        }

        jbig2segment.referredToSegmentNumbers = ai;
        int l2 = ra.getFilePointer() - i;
        int j2;
        if(flag1)
            j2 = ra.readInt();
        else
            j2 = ra.read();
        if(j2 < 0)
            throw new IllegalStateException("page " + j2 + " invalid for segment " + j + " starting at " + i);
        jbig2segment.page = j2;
        jbig2segment.page_association_size = flag1;
        jbig2segment.page_association_offset = l2;
        if(j2 > 0 && !pages.containsKey(new Integer(j2)))
            pages.put(new Integer(j2), new JBIG2Page(j2, this));
        if(j2 > 0)
            ((JBIG2Page)pages.get(new Integer(j2))).addSegment(jbig2segment);
        else
            globals.add(jbig2segment);
        long l3 = ra.readUnsignedInt();
        jbig2segment.dataLength = l3;
        int j3 = ra.getFilePointer();
        ra.seek(i);
        byte abyte0[] = new byte[j3 - i];
        ra.read(abyte0);
        jbig2segment.headerData = abyte0;
        return jbig2segment;
    }

    void readFileHeader()
        throws IOException
    {
        ra.seek(0);
        byte abyte0[] = new byte[8];
        ra.read(abyte0);
        byte abyte1[] = {
            -105, 74, 66, 50, 13, 10, 26, 10
        };
        for(int i = 0; i < abyte0.length; i++)
            if(abyte0[i] != abyte1[i])
                throw new IllegalStateException("file header idstring not good at byte " + i);

        int j = ra.read();
        sequential = (j & 1) == 1;
        number_of_pages_known = (j & 2) == 0;
        if((j & 0xfc) != 0)
            throw new IllegalStateException("file header flags bits 2-7 not 0");
        if(number_of_pages_known)
            number_of_pages = ra.readInt();
    }

    public int numberOfPages()
    {
        return pages.size();
    }

    public int getPageHeight(int i)
    {
        return ((JBIG2Page)pages.get(new Integer(i))).pageBitmapHeight;
    }

    public int getPageWidth(int i)
    {
        return ((JBIG2Page)pages.get(new Integer(i))).pageBitmapWidth;
    }

    public JBIG2Page getPage(int i)
    {
        return (JBIG2Page)pages.get(new Integer(i));
    }

    public byte[] getGlobal(boolean flag)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        try
        {
            Iterator iterator = globals.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                JBIG2Segment jbig2segment = (JBIG2Segment)iterator.next();
                if(!flag || jbig2segment.type != 51 && jbig2segment.type != 49)
                {
                    bytearrayoutputstream.write(jbig2segment.headerData);
                    bytearrayoutputstream.write(jbig2segment.data);
                }
            } while(true);
            bytearrayoutputstream.close();
        }
        catch(IOException ioexception)
        {
            ioexception.printStackTrace();
        }
        if(bytearrayoutputstream.size() <= 0)
            return null;
        else
            return bytearrayoutputstream.toByteArray();
    }

    public String toString()
    {
        if(read)
            return "Jbig2SegmentReader: number of pages: " + numberOfPages();
        else
            return "Jbig2SegmentReader in indeterminate state.";
    }

    public static final int SYMBOL_DICTIONARY = 0;
    public static final int INTERMEDIATE_TEXT_REGION = 4;
    public static final int IMMEDIATE_TEXT_REGION = 6;
    public static final int IMMEDIATE_LOSSLESS_TEXT_REGION = 7;
    public static final int PATTERN_DICTIONARY = 16;
    public static final int INTERMEDIATE_HALFTONE_REGION = 20;
    public static final int IMMEDIATE_HALFTONE_REGION = 22;
    public static final int IMMEDIATE_LOSSLESS_HALFTONE_REGION = 23;
    public static final int INTERMEDIATE_GENERIC_REGION = 36;
    public static final int IMMEDIATE_GENERIC_REGION = 38;
    public static final int IMMEDIATE_LOSSLESS_GENERIC_REGION = 39;
    public static final int INTERMEDIATE_GENERIC_REFINEMENT_REGION = 40;
    public static final int IMMEDIATE_GENERIC_REFINEMENT_REGION = 42;
    public static final int IMMEDIATE_LOSSLESS_GENERIC_REFINEMENT_REGION = 43;
    public static final int PAGE_INFORMATION = 48;
    public static final int END_OF_PAGE = 49;
    public static final int END_OF_STRIPE = 50;
    public static final int END_OF_FILE = 51;
    public static final int PROFILES = 52;
    public static final int TABLES = 53;
    public static final int EXTENSION = 62;
    private final SortedMap segments = new TreeMap();
    private final SortedMap pages = new TreeMap();
    private final SortedSet globals = new TreeSet();
    private RandomAccessFileOrArray ra;
    private boolean sequential;
    private boolean number_of_pages_known;
    private int number_of_pages;
    private boolean read;
}
