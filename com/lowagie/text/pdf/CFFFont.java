// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.util.Iterator;
import java.util.LinkedList;

// Referenced classes of package com.lowagie.text.pdf:
//            RandomAccessFileOrArray

public class CFFFont
{
    protected final class Font
    {

        public String name;
        public String fullName;
        public boolean isCID;
        public int privateOffset;
        public int privateLength;
        public int privateSubrs;
        public int charstringsOffset;
        public int encodingOffset;
        public int charsetOffset;
        public int fdarrayOffset;
        public int fdselectOffset;
        public int fdprivateOffsets[];
        public int fdprivateLengths[];
        public int fdprivateSubrs[];
        public int nglyphs;
        public int nstrings;
        public int CharsetLength;
        public int charstringsOffsets[];
        public int charset[];
        public int FDSelect[];
        public int FDSelectLength;
        public int FDSelectFormat;
        public int CharstringType;
        public int FDArrayCount;
        public int FDArrayOffsize;
        public int FDArrayOffsets[];
        public int PrivateSubrsOffset[];
        public int PrivateSubrsOffsetsArray[][];
        public int SubrsOffsets[];

        protected Font()
        {
            super();
            isCID = false;
            privateOffset = -1;
            privateLength = -1;
            privateSubrs = -1;
            charstringsOffset = -1;
            encodingOffset = -1;
            charsetOffset = -1;
            fdarrayOffset = -1;
            fdselectOffset = -1;
            CharstringType = 2;
        }
    }

    protected static final class MarkerItem extends Item
    {

        public void xref()
        {
            p.set(myOffset);
        }

        OffsetItem p;

        public MarkerItem(OffsetItem offsetitem)
        {
            p = offsetitem;
        }
    }

    protected static final class DictNumberItem extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += size;
        }

        public void emit(byte abyte0[])
        {
            if(size == 5)
            {
                abyte0[myOffset] = 29;
                abyte0[myOffset + 1] = (byte)(value >>> 24 & 0xff);
                abyte0[myOffset + 2] = (byte)(value >>> 16 & 0xff);
                abyte0[myOffset + 3] = (byte)(value >>> 8 & 0xff);
                abyte0[myOffset + 4] = (byte)(value >>> 0 & 0xff);
            }
        }

        public final int value;
        public int size;

        public DictNumberItem(int i)
        {
            size = 5;
            value = i;
        }
    }

    protected static final class StringItem extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += s.length();
        }

        public void emit(byte abyte0[])
        {
            for(int i = 0; i < s.length(); i++)
                abyte0[myOffset + i] = (byte)(s.charAt(i) & 0xff);

        }

        public String s;

        public StringItem(String s1)
        {
            s = s1;
        }
    }

    protected static final class UInt8Item extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0]++;
        }

        public void emit(byte abyte0[])
        {
            abyte0[myOffset + 0] = (byte)(value >>> 0 & 0xff);
        }

        public char value;

        public UInt8Item(char c)
        {
            value = c;
        }
    }

    protected static final class UInt16Item extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += 2;
        }

        public void emit(byte abyte0[])
        {
            abyte0[myOffset + 0] = (byte)(value >>> 8 & 0xff);
            abyte0[myOffset + 1] = (byte)(value >>> 0 & 0xff);
        }

        public char value;

        public UInt16Item(char c)
        {
            value = c;
        }
    }

    protected static final class UInt32Item extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += 4;
        }

        public void emit(byte abyte0[])
        {
            abyte0[myOffset + 0] = (byte)(value >>> 24 & 0xff);
            abyte0[myOffset + 1] = (byte)(value >>> 16 & 0xff);
            abyte0[myOffset + 2] = (byte)(value >>> 8 & 0xff);
            abyte0[myOffset + 3] = (byte)(value >>> 0 & 0xff);
        }

        public int value;

        public UInt32Item(int i)
        {
            value = i;
        }
    }

    protected static final class UInt24Item extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += 3;
        }

        public void emit(byte abyte0[])
        {
            abyte0[myOffset + 0] = (byte)(value >>> 16 & 0xff);
            abyte0[myOffset + 1] = (byte)(value >>> 8 & 0xff);
            abyte0[myOffset + 2] = (byte)(value >>> 0 & 0xff);
        }

        public int value;

        public UInt24Item(int i)
        {
            value = i;
        }
    }

    protected static final class DictOffsetItem extends OffsetItem
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += size;
        }

        public void emit(byte abyte0[])
        {
            if(size == 5)
            {
                abyte0[myOffset] = 29;
                abyte0[myOffset + 1] = (byte)(value >>> 24 & 0xff);
                abyte0[myOffset + 2] = (byte)(value >>> 16 & 0xff);
                abyte0[myOffset + 3] = (byte)(value >>> 8 & 0xff);
                abyte0[myOffset + 4] = (byte)(value >>> 0 & 0xff);
            }
        }

        public final int size = 5;

        public DictOffsetItem()
        {
        }
    }

    protected static final class SubrMarkerItem extends Item
    {

        public void xref()
        {
            offItem.set(myOffset - indexBase.myOffset);
        }

        private OffsetItem offItem;
        private IndexBaseItem indexBase;

        public SubrMarkerItem(OffsetItem offsetitem, IndexBaseItem indexbaseitem)
        {
            offItem = offsetitem;
            indexBase = indexbaseitem;
        }
    }

    protected static final class IndexMarkerItem extends Item
    {

        public void xref()
        {
            offItem.set((myOffset - indexBase.myOffset) + 1);
        }

        private OffsetItem offItem;
        private IndexBaseItem indexBase;

        public IndexMarkerItem(OffsetItem offsetitem, IndexBaseItem indexbaseitem)
        {
            offItem = offsetitem;
            indexBase = indexbaseitem;
        }
    }

    protected static final class IndexBaseItem extends Item
    {

        public IndexBaseItem()
        {
        }
    }

    protected static final class IndexOffsetItem extends OffsetItem
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += size;
        }

        public void emit(byte abyte0[])
        {
            int i = 0;
            switch(size)
            {
            case 4: // '\004'
                abyte0[myOffset + i] = (byte)(value >>> 24 & 0xff);
                i++;
                // fall through

            case 3: // '\003'
                abyte0[myOffset + i] = (byte)(value >>> 16 & 0xff);
                i++;
                // fall through

            case 2: // '\002'
                abyte0[myOffset + i] = (byte)(value >>> 8 & 0xff);
                i++;
                // fall through

            case 1: // '\001'
                abyte0[myOffset + i] = (byte)(value >>> 0 & 0xff);
                i++;
                // fall through

            default:
                return;
            }
        }

        public final int size;

        public IndexOffsetItem(int i, int j)
        {
            size = i;
            value = j;
        }

        public IndexOffsetItem(int i)
        {
            size = i;
        }
    }

    protected static final class RangeItem extends Item
    {

        public void increment(int ai[])
        {
            super.increment(ai);
            ai[0] += length;
        }

        public void emit(byte abyte0[])
        {
            try
            {
                buf.seek(offset);
                for(int i = myOffset; i < myOffset + length; i++)
                    abyte0[i] = buf.readByte();

            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        }

        public int offset;
        public int length;
        private RandomAccessFileOrArray buf;

        public RangeItem(RandomAccessFileOrArray randomaccessfileorarray, int i, int j)
        {
            offset = i;
            length = j;
            buf = randomaccessfileorarray;
        }
    }

    protected static abstract class OffsetItem extends Item
    {

        public void set(int i)
        {
            value = i;
        }

        public int value;

        protected OffsetItem()
        {
        }
    }

    protected static abstract class Item
    {

        public void increment(int ai[])
        {
            myOffset = ai[0];
        }

        public void emit(byte abyte0[])
        {
        }

        public void xref()
        {
        }

        protected int myOffset;

        protected Item()
        {
            myOffset = -1;
        }
    }


    public String getString(char c)
    {
        if(c < standardStrings.length)
            return standardStrings[c];
        if(c >= standardStrings.length + (stringOffsets.length - 1))
            return null;
        int i = c - standardStrings.length;
        int j = getPosition();
        seek(stringOffsets[i]);
        StringBuffer stringbuffer = new StringBuffer();
        for(int k = stringOffsets[i]; k < stringOffsets[i + 1]; k++)
            stringbuffer.append(getCard8());

        seek(j);
        return stringbuffer.toString();
    }

    char getCard8()
    {
        try
        {
            byte byte0 = buf.readByte();
            return (char)(byte0 & 0xff);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    char getCard16()
    {
        try
        {
            return buf.readChar();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    int getOffset(int i)
    {
        int j = 0;
        for(int k = 0; k < i; k++)
        {
            j *= 256;
            j += getCard8();
        }

        return j;
    }

    void seek(int i)
    {
        try
        {
            buf.seek(i);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    short getShort()
    {
        try
        {
            return buf.readShort();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    int getInt()
    {
        try
        {
            return buf.readInt();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    int getPosition()
    {
        try
        {
            return buf.getFilePointer();
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    int[] getIndex(int i)
    {
        seek(i);
        char c = getCard16();
        int ai[] = new int[c + 1];
        if(c == 0)
        {
            ai[0] = -1;
            i += 2;
            return ai;
        }
        char c1 = getCard8();
        for(int j = 0; j <= c; j++)
            ai[j] = ((i + 2 + 1 + (c + 1) * c1) - 1) + getOffset(c1);

        return ai;
    }

    protected void getDictItem()
    {
        for(int i = 0; i < arg_count; i++)
            args[i] = null;

        arg_count = 0;
        key = null;
        boolean flag = false;
        do
        {
            if(flag)
                break;
            char c = getCard8();
            if(c == '\035')
            {
                int j = getInt();
                args[arg_count] = new Integer(j);
                arg_count++;
            } else
            if(c == '\034')
            {
                short word0 = getShort();
                args[arg_count] = new Integer(word0);
                arg_count++;
            } else
            if(c >= ' ' && c <= '\366')
            {
                byte byte0 = (byte)(c - 139);
                args[arg_count] = new Integer(byte0);
                arg_count++;
            } else
            if(c >= '\367' && c <= '\372')
            {
                char c1 = getCard8();
                short word1 = (short)((c - 247) * 256 + c1 + 108);
                args[arg_count] = new Integer(word1);
                arg_count++;
            } else
            if(c >= '\373' && c <= '\376')
            {
                char c2 = getCard8();
                short word2 = (short)(-(c - 251) * 256 - c2 - 108);
                args[arg_count] = new Integer(word2);
                arg_count++;
            } else
            if(c == '\036')
            {
                String s = "";
                boolean flag1 = false;
                char c3 = '\0';
                byte byte1 = 0;
                int k = 0;
                do
                {
                    if(flag1)
                        break;
                    if(byte1 == 0)
                    {
                        c3 = getCard8();
                        byte1 = 2;
                    }
                    if(byte1 == 1)
                    {
                        k = c3 / 16;
                        byte1--;
                    }
                    if(byte1 == 2)
                    {
                        k = c3 % 16;
                        byte1--;
                    }
                    switch(k)
                    {
                    case 10: // '\n'
                        s = s + ".";
                        break;

                    case 11: // '\013'
                        s = s + "E";
                        break;

                    case 12: // '\f'
                        s = s + "E-";
                        break;

                    case 14: // '\016'
                        s = s + "-";
                        break;

                    case 15: // '\017'
                        flag1 = true;
                        break;

                    case 13: // '\r'
                    default:
                        if(k >= 0 && k <= 9)
                        {
                            s = s + String.valueOf(k);
                        } else
                        {
                            s = s + "<NIBBLE ERROR: " + k + '>';
                            flag1 = true;
                        }
                        break;
                    }
                } while(true);
                args[arg_count] = s;
                arg_count++;
            } else
            if(c <= '\025')
            {
                flag = true;
                if(c != '\f')
                    key = operatorNames[c];
                else
                    key = operatorNames[32 + getCard8()];
            }
        } while(true);
    }

    protected RangeItem getEntireIndexRange(int i)
    {
        seek(i);
        char c = getCard16();
        if(c == 0)
        {
            return new RangeItem(buf, i, 2);
        } else
        {
            char c1 = getCard8();
            seek(i + 2 + 1 + c * c1);
            int j = getOffset(c1) - 1;
            return new RangeItem(buf, i, 3 + (c + 1) * c1 + j);
        }
    }

    public byte[] getCID(String s)
    {
        int i;
        for(i = 0; i < fonts.length && !s.equals(fonts[i].name); i++);
        if(i == fonts.length)
            return null;
        LinkedList linkedlist = new LinkedList();
        seek(0);
        char c = getCard8();
        char c1 = getCard8();
        int j = getCard8();
        char c2 = getCard8();
        nextIndexOffset = j;
        linkedlist.addLast(new RangeItem(buf, 0, j));
        int k = -1;
        int l = -1;
        if(!fonts[i].isCID)
        {
            seek(fonts[i].charstringsOffset);
            k = getCard16();
            seek(stringIndexOffset);
            l = getCard16() + standardStrings.length;
        }
        linkedlist.addLast(new UInt16Item('\001'));
        linkedlist.addLast(new UInt8Item('\001'));
        linkedlist.addLast(new UInt8Item('\001'));
        linkedlist.addLast(new UInt8Item((char)(1 + fonts[i].name.length())));
        linkedlist.addLast(new StringItem(fonts[i].name));
        linkedlist.addLast(new UInt16Item('\001'));
        linkedlist.addLast(new UInt8Item('\002'));
        linkedlist.addLast(new UInt16Item('\001'));
        IndexOffsetItem indexoffsetitem = new IndexOffsetItem(2);
        linkedlist.addLast(indexoffsetitem);
        IndexBaseItem indexbaseitem = new IndexBaseItem();
        linkedlist.addLast(indexbaseitem);
        DictOffsetItem dictoffsetitem = new DictOffsetItem();
        DictOffsetItem dictoffsetitem1 = new DictOffsetItem();
        DictOffsetItem dictoffsetitem2 = new DictOffsetItem();
        DictOffsetItem dictoffsetitem3 = new DictOffsetItem();
        if(!fonts[i].isCID)
        {
            linkedlist.addLast(new DictNumberItem(l));
            linkedlist.addLast(new DictNumberItem(l + 1));
            linkedlist.addLast(new DictNumberItem(0));
            linkedlist.addLast(new UInt8Item('\f'));
            linkedlist.addLast(new UInt8Item('\036'));
            linkedlist.addLast(new DictNumberItem(k));
            linkedlist.addLast(new UInt8Item('\f'));
            linkedlist.addLast(new UInt8Item('"'));
        }
        linkedlist.addLast(dictoffsetitem2);
        linkedlist.addLast(new UInt8Item('\f'));
        linkedlist.addLast(new UInt8Item('$'));
        linkedlist.addLast(dictoffsetitem3);
        linkedlist.addLast(new UInt8Item('\f'));
        linkedlist.addLast(new UInt8Item('%'));
        linkedlist.addLast(dictoffsetitem);
        linkedlist.addLast(new UInt8Item('\017'));
        linkedlist.addLast(dictoffsetitem1);
        linkedlist.addLast(new UInt8Item('\021'));
        seek(topdictOffsets[i]);
        do
        {
            if(getPosition() >= topdictOffsets[i + 1])
                break;
            int i1 = getPosition();
            getDictItem();
            int j1 = getPosition();
            if(key != "Encoding" && key != "Private" && key != "FDSelect" && key != "FDArray" && key != "charset" && key != "CharStrings")
                linkedlist.add(new RangeItem(buf, i1, j1 - i1));
        } while(true);
        linkedlist.addLast(new IndexMarkerItem(indexoffsetitem, indexbaseitem));
        if(fonts[i].isCID)
        {
            linkedlist.addLast(getEntireIndexRange(stringIndexOffset));
        } else
        {
            String s1 = fonts[i].name + "-OneRange";
            if(s1.length() > 127)
                s1 = s1.substring(0, 127);
            String s2 = "AdobeIdentity" + s1;
            int k1 = stringOffsets[stringOffsets.length - 1] - stringOffsets[0];
            int i2 = stringOffsets[0] - 1;
            byte byte0;
            if(k1 + s2.length() <= 255)
                byte0 = 1;
            else
            if(k1 + s2.length() <= 65535)
                byte0 = 2;
            else
            if(k1 + s2.length() <= 0xffffff)
                byte0 = 3;
            else
                byte0 = 4;
            linkedlist.addLast(new UInt16Item((char)((stringOffsets.length - 1) + 3)));
            linkedlist.addLast(new UInt8Item((char)byte0));
            for(int j2 = 0; j2 < stringOffsets.length; j2++)
                linkedlist.addLast(new IndexOffsetItem(byte0, stringOffsets[j2] - i2));

            int k2 = stringOffsets[stringOffsets.length - 1] - i2;
            k2 += "Adobe".length();
            linkedlist.addLast(new IndexOffsetItem(byte0, k2));
            k2 += "Identity".length();
            linkedlist.addLast(new IndexOffsetItem(byte0, k2));
            k2 += s1.length();
            linkedlist.addLast(new IndexOffsetItem(byte0, k2));
            linkedlist.addLast(new RangeItem(buf, stringOffsets[0], k1));
            linkedlist.addLast(new StringItem(s2));
        }
        linkedlist.addLast(getEntireIndexRange(gsubrIndexOffset));
        if(!fonts[i].isCID)
        {
            linkedlist.addLast(new MarkerItem(dictoffsetitem3));
            linkedlist.addLast(new UInt8Item('\003'));
            linkedlist.addLast(new UInt16Item('\001'));
            linkedlist.addLast(new UInt16Item('\0'));
            linkedlist.addLast(new UInt8Item('\0'));
            linkedlist.addLast(new UInt16Item((char)k));
            linkedlist.addLast(new MarkerItem(dictoffsetitem));
            linkedlist.addLast(new UInt8Item('\002'));
            linkedlist.addLast(new UInt16Item('\001'));
            linkedlist.addLast(new UInt16Item((char)(k - 1)));
            linkedlist.addLast(new MarkerItem(dictoffsetitem2));
            linkedlist.addLast(new UInt16Item('\001'));
            linkedlist.addLast(new UInt8Item('\001'));
            linkedlist.addLast(new UInt8Item('\001'));
            IndexOffsetItem indexoffsetitem1 = new IndexOffsetItem(1);
            linkedlist.addLast(indexoffsetitem1);
            IndexBaseItem indexbaseitem1 = new IndexBaseItem();
            linkedlist.addLast(indexbaseitem1);
            linkedlist.addLast(new DictNumberItem(fonts[i].privateLength));
            DictOffsetItem dictoffsetitem4 = new DictOffsetItem();
            linkedlist.addLast(dictoffsetitem4);
            linkedlist.addLast(new UInt8Item('\022'));
            linkedlist.addLast(new IndexMarkerItem(indexoffsetitem1, indexbaseitem1));
            linkedlist.addLast(new MarkerItem(dictoffsetitem4));
            linkedlist.addLast(new RangeItem(buf, fonts[i].privateOffset, fonts[i].privateLength));
            if(fonts[i].privateSubrs >= 0)
                linkedlist.addLast(getEntireIndexRange(fonts[i].privateSubrs));
        }
        linkedlist.addLast(new MarkerItem(dictoffsetitem1));
        linkedlist.addLast(getEntireIndexRange(fonts[i].charstringsOffset));
        int ai[] = new int[1];
        ai[0] = 0;
        Item item;
        for(Iterator iterator = linkedlist.iterator(); iterator.hasNext(); item.increment(ai))
            item = (Item)iterator.next();

        Item item1;
        for(Iterator iterator1 = linkedlist.iterator(); iterator1.hasNext(); item1.xref())
            item1 = (Item)iterator1.next();

        int l1 = ai[0];
        byte abyte0[] = new byte[l1];
        Item item2;
        for(Iterator iterator2 = linkedlist.iterator(); iterator2.hasNext(); item2.emit(abyte0))
            item2 = (Item)iterator2.next();

        return abyte0;
    }

    public boolean isCID(String s)
    {
        for(int i = 0; i < fonts.length; i++)
            if(s.equals(fonts[i].name))
                return fonts[i].isCID;

        return false;
    }

    public boolean exists(String s)
    {
        for(int i = 0; i < fonts.length; i++)
            if(s.equals(fonts[i].name))
                return true;

        return false;
    }

    public String[] getNames()
    {
        String as[] = new String[fonts.length];
        for(int i = 0; i < fonts.length; i++)
            as[i] = fonts[i].name;

        return as;
    }

    public CFFFont(RandomAccessFileOrArray randomaccessfileorarray)
    {
        args = new Object[48];
        arg_count = 0;
        buf = randomaccessfileorarray;
        seek(0);
        char c = getCard8();
        char c1 = getCard8();
        int i = getCard8();
        offSize = getCard8();
        nameIndexOffset = i;
        nameOffsets = getIndex(nameIndexOffset);
        topdictIndexOffset = nameOffsets[nameOffsets.length - 1];
        topdictOffsets = getIndex(topdictIndexOffset);
        stringIndexOffset = topdictOffsets[topdictOffsets.length - 1];
        stringOffsets = getIndex(stringIndexOffset);
        gsubrIndexOffset = stringOffsets[stringOffsets.length - 1];
        gsubrOffsets = getIndex(gsubrIndexOffset);
        fonts = new Font[nameOffsets.length - 1];
        for(int j = 0; j < nameOffsets.length - 1; j++)
        {
            fonts[j] = new Font();
            seek(nameOffsets[j]);
            fonts[j].name = "";
            for(int l = nameOffsets[j]; l < nameOffsets[j + 1]; l++)
                fonts[j].name += getCard8();

        }

        for(int k = 0; k < topdictOffsets.length - 1; k++)
        {
            seek(topdictOffsets[k]);
            do
            {
                if(getPosition() >= topdictOffsets[k + 1])
                    break;
                getDictItem();
                if(key == "FullName")
                    fonts[k].fullName = getString((char)((Integer)args[0]).intValue());
                else
                if(key == "ROS")
                    fonts[k].isCID = true;
                else
                if(key == "Private")
                {
                    fonts[k].privateLength = ((Integer)args[0]).intValue();
                    fonts[k].privateOffset = ((Integer)args[1]).intValue();
                } else
                if(key == "charset")
                    fonts[k].charsetOffset = ((Integer)args[0]).intValue();
                else
                if(key == "Encoding")
                {
                    fonts[k].encodingOffset = ((Integer)args[0]).intValue();
                    ReadEncoding(fonts[k].encodingOffset);
                } else
                if(key == "CharStrings")
                {
                    fonts[k].charstringsOffset = ((Integer)args[0]).intValue();
                    int i1 = getPosition();
                    fonts[k].charstringsOffsets = getIndex(fonts[k].charstringsOffset);
                    seek(i1);
                } else
                if(key == "FDArray")
                    fonts[k].fdarrayOffset = ((Integer)args[0]).intValue();
                else
                if(key == "FDSelect")
                    fonts[k].fdselectOffset = ((Integer)args[0]).intValue();
                else
                if(key == "CharstringType")
                    fonts[k].CharstringType = ((Integer)args[0]).intValue();
            } while(true);
            if(fonts[k].privateOffset >= 0)
            {
                seek(fonts[k].privateOffset);
                do
                {
                    if(getPosition() >= fonts[k].privateOffset + fonts[k].privateLength)
                        break;
                    getDictItem();
                    if(key == "Subrs")
                        fonts[k].privateSubrs = ((Integer)args[0]).intValue() + fonts[k].privateOffset;
                } while(true);
            }
            if(fonts[k].fdarrayOffset < 0)
                continue;
            int ai[] = getIndex(fonts[k].fdarrayOffset);
            fonts[k].fdprivateOffsets = new int[ai.length - 1];
            fonts[k].fdprivateLengths = new int[ai.length - 1];
            for(int j1 = 0; j1 < ai.length - 1; j1++)
            {
                seek(ai[j1]);
                for(; getPosition() < ai[j1 + 1]; getDictItem());
                if(key == "Private")
                {
                    fonts[k].fdprivateLengths[j1] = ((Integer)args[0]).intValue();
                    fonts[k].fdprivateOffsets[j1] = ((Integer)args[1]).intValue();
                }
            }

        }

    }

    void ReadEncoding(int i)
    {
        seek(i);
        char c = getCard8();
    }

    static final String operatorNames[] = {
        "version", "Notice", "FullName", "FamilyName", "Weight", "FontBBox", "BlueValues", "OtherBlues", "FamilyBlues", "FamilyOtherBlues", 
        "StdHW", "StdVW", "UNKNOWN_12", "UniqueID", "XUID", "charset", "Encoding", "CharStrings", "Private", "Subrs", 
        "defaultWidthX", "nominalWidthX", "UNKNOWN_22", "UNKNOWN_23", "UNKNOWN_24", "UNKNOWN_25", "UNKNOWN_26", "UNKNOWN_27", "UNKNOWN_28", "UNKNOWN_29", 
        "UNKNOWN_30", "UNKNOWN_31", "Copyright", "isFixedPitch", "ItalicAngle", "UnderlinePosition", "UnderlineThickness", "PaintType", "CharstringType", "FontMatrix", 
        "StrokeWidth", "BlueScale", "BlueShift", "BlueFuzz", "StemSnapH", "StemSnapV", "ForceBold", "UNKNOWN_12_15", "UNKNOWN_12_16", "LanguageGroup", 
        "ExpansionFactor", "initialRandomSeed", "SyntheticBase", "PostScript", "BaseFontName", "BaseFontBlend", "UNKNOWN_12_24", "UNKNOWN_12_25", "UNKNOWN_12_26", "UNKNOWN_12_27", 
        "UNKNOWN_12_28", "UNKNOWN_12_29", "ROS", "CIDFontVersion", "CIDFontRevision", "CIDFontType", "CIDCount", "UIDBase", "FDArray", "FDSelect", 
        "FontName"
    };
    static final String standardStrings[] = {
        ".notdef", "space", "exclam", "quotedbl", "numbersign", "dollar", "percent", "ampersand", "quoteright", "parenleft", 
        "parenright", "asterisk", "plus", "comma", "hyphen", "period", "slash", "zero", "one", "two", 
        "three", "four", "five", "six", "seven", "eight", "nine", "colon", "semicolon", "less", 
        "equal", "greater", "question", "at", "A", "B", "C", "D", "E", "F", 
        "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", 
        "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", 
        "bracketleft", "backslash", "bracketright", "asciicircum", "underscore", "quoteleft", "a", "b", "c", "d", 
        "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", 
        "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", 
        "y", "z", "braceleft", "bar", "braceright", "asciitilde", "exclamdown", "cent", "sterling", "fraction", 
        "yen", "florin", "section", "currency", "quotesingle", "quotedblleft", "guillemotleft", "guilsinglleft", "guilsinglright", "fi", 
        "fl", "endash", "dagger", "daggerdbl", "periodcentered", "paragraph", "bullet", "quotesinglbase", "quotedblbase", "quotedblright", 
        "guillemotright", "ellipsis", "perthousand", "questiondown", "grave", "acute", "circumflex", "tilde", "macron", "breve", 
        "dotaccent", "dieresis", "ring", "cedilla", "hungarumlaut", "ogonek", "caron", "emdash", "AE", "ordfeminine", 
        "Lslash", "Oslash", "OE", "ordmasculine", "ae", "dotlessi", "lslash", "oslash", "oe", "germandbls", 
        "onesuperior", "logicalnot", "mu", "trademark", "Eth", "onehalf", "plusminus", "Thorn", "onequarter", "divide", 
        "brokenbar", "degree", "thorn", "threequarters", "twosuperior", "registered", "minus", "eth", "multiply", "threesuperior", 
        "copyright", "Aacute", "Acircumflex", "Adieresis", "Agrave", "Aring", "Atilde", "Ccedilla", "Eacute", "Ecircumflex", 
        "Edieresis", "Egrave", "Iacute", "Icircumflex", "Idieresis", "Igrave", "Ntilde", "Oacute", "Ocircumflex", "Odieresis", 
        "Ograve", "Otilde", "Scaron", "Uacute", "Ucircumflex", "Udieresis", "Ugrave", "Yacute", "Ydieresis", "Zcaron", 
        "aacute", "acircumflex", "adieresis", "agrave", "aring", "atilde", "ccedilla", "eacute", "ecircumflex", "edieresis", 
        "egrave", "iacute", "icircumflex", "idieresis", "igrave", "ntilde", "oacute", "ocircumflex", "odieresis", "ograve", 
        "otilde", "scaron", "uacute", "ucircumflex", "udieresis", "ugrave", "yacute", "ydieresis", "zcaron", "exclamsmall", 
        "Hungarumlautsmall", "dollaroldstyle", "dollarsuperior", "ampersandsmall", "Acutesmall", "parenleftsuperior", "parenrightsuperior", "twodotenleader", "onedotenleader", "zerooldstyle", 
        "oneoldstyle", "twooldstyle", "threeoldstyle", "fouroldstyle", "fiveoldstyle", "sixoldstyle", "sevenoldstyle", "eightoldstyle", "nineoldstyle", "commasuperior", 
        "threequartersemdash", "periodsuperior", "questionsmall", "asuperior", "bsuperior", "centsuperior", "dsuperior", "esuperior", "isuperior", "lsuperior", 
        "msuperior", "nsuperior", "osuperior", "rsuperior", "ssuperior", "tsuperior", "ff", "ffi", "ffl", "parenleftinferior", 
        "parenrightinferior", "Circumflexsmall", "hyphensuperior", "Gravesmall", "Asmall", "Bsmall", "Csmall", "Dsmall", "Esmall", "Fsmall", 
        "Gsmall", "Hsmall", "Ismall", "Jsmall", "Ksmall", "Lsmall", "Msmall", "Nsmall", "Osmall", "Psmall", 
        "Qsmall", "Rsmall", "Ssmall", "Tsmall", "Usmall", "Vsmall", "Wsmall", "Xsmall", "Ysmall", "Zsmall", 
        "colonmonetary", "onefitted", "rupiah", "Tildesmall", "exclamdownsmall", "centoldstyle", "Lslashsmall", "Scaronsmall", "Zcaronsmall", "Dieresissmall", 
        "Brevesmall", "Caronsmall", "Dotaccentsmall", "Macronsmall", "figuredash", "hypheninferior", "Ogoneksmall", "Ringsmall", "Cedillasmall", "questiondownsmall", 
        "oneeighth", "threeeighths", "fiveeighths", "seveneighths", "onethird", "twothirds", "zerosuperior", "foursuperior", "fivesuperior", "sixsuperior", 
        "sevensuperior", "eightsuperior", "ninesuperior", "zeroinferior", "oneinferior", "twoinferior", "threeinferior", "fourinferior", "fiveinferior", "sixinferior", 
        "seveninferior", "eightinferior", "nineinferior", "centinferior", "dollarinferior", "periodinferior", "commainferior", "Agravesmall", "Aacutesmall", "Acircumflexsmall", 
        "Atildesmall", "Adieresissmall", "Aringsmall", "AEsmall", "Ccedillasmall", "Egravesmall", "Eacutesmall", "Ecircumflexsmall", "Edieresissmall", "Igravesmall", 
        "Iacutesmall", "Icircumflexsmall", "Idieresissmall", "Ethsmall", "Ntildesmall", "Ogravesmall", "Oacutesmall", "Ocircumflexsmall", "Otildesmall", "Odieresissmall", 
        "OEsmall", "Oslashsmall", "Ugravesmall", "Uacutesmall", "Ucircumflexsmall", "Udieresissmall", "Yacutesmall", "Thornsmall", "Ydieresissmall", "001.000", 
        "001.001", "001.002", "001.003", "Black", "Bold", "Book", "Light", "Medium", "Regular", "Roman", 
        "Semibold"
    };
    int nextIndexOffset;
    protected String key;
    protected Object args[];
    protected int arg_count;
    protected RandomAccessFileOrArray buf;
    private int offSize;
    protected int nameIndexOffset;
    protected int topdictIndexOffset;
    protected int stringIndexOffset;
    protected int gsubrIndexOffset;
    protected int nameOffsets[];
    protected int topdictOffsets[];
    protected int stringOffsets[];
    protected int gsubrOffsets[];
    protected Font fonts[];

}
