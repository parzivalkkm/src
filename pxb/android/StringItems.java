// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringItems.java

package pxb.android;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.*;

// Referenced classes of package pxb.android:
//            StringItem

public class StringItems extends ArrayList
{

    public StringItems()
    {
        useUTF8 = true;
    }

    public static String[] read(ByteBuffer in)
        throws IOException
    {
        int trunkOffset = in.position() - 8;
        int stringCount = in.getInt();
        int styleOffsetCount = in.getInt();
        int flags = in.getInt();
        int stringDataOffset = in.getInt();
        int stylesOffset = in.getInt();
        int offsets[] = new int[stringCount];
        String strings[] = new String[stringCount];
        for(int i = 0; i < stringCount; i++)
            offsets[i] = in.getInt();

        int base = trunkOffset + stringDataOffset;
        for(int i = 0; i < offsets.length; i++)
        {
            in.position(base + offsets[i]);
            String s;
            if(0 != (flags & 0x100))
            {
                u8length(in);
                int u8len = u8length(in);
                int start = in.position();
                int blength;
                for(blength = u8len; in.get(start + blength) != 0; blength++);
                s = new String(in.array(), start, blength, "UTF-8");
            } else
            {
                int length = u16length(in);
                s = new String(in.array(), in.position(), length * 2, "UTF-16LE");
            }
            strings[i] = s;
        }

        return strings;
    }

    static int u16length(ByteBuffer in)
    {
        int length = in.getShort() & 0xffff;
        if(length > 32767)
            length = (length & 0x7fff) << 8 | in.getShort() & 0xffff;
        return length;
    }

    static int u8length(ByteBuffer in)
    {
        int len = in.get() & 0xff;
        if((len & 0x80) != 0)
            len = (len & 0x7f) << 8 | in.get() & 0xff;
        return len;
    }

    public int getSize()
    {
        return 20 + size() * 4 + stringData.length + 0;
    }

    public void prepare()
        throws IOException
    {
        ByteArrayOutputStream baos = iterator();
        do
        {
            if(!baos.hasNext())
                break;
            StringItem s = (StringItem)baos.next();
            if(s.data.length() > 32767)
                useUTF8 = false;
        } while(true);
        baos = new ByteArrayOutputStream();
        int i = 0;
        int offset = 0;
        baos.reset();
        Map map = new HashMap();
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            StringItem item = (StringItem)iterator.next();
            item.index = i++;
            String stringData = item.data;
            Integer of = (Integer)map.get(stringData);
            if(of != null)
            {
                item.dataOffset = of.intValue();
            } else
            {
                item.dataOffset = offset;
                map.put(stringData, Integer.valueOf(offset));
                if(useUTF8)
                {
                    int length = stringData.length();
                    byte data[] = stringData.getBytes("UTF-8");
                    int u8lenght = data.length;
                    if(length > 127)
                    {
                        offset++;
                        baos.write(length >> 8 | 0x80);
                    }
                    baos.write(length);
                    if(u8lenght > 127)
                    {
                        offset++;
                        baos.write(u8lenght >> 8 | 0x80);
                    }
                    baos.write(u8lenght);
                    baos.write(data);
                    baos.write(0);
                    offset += 3 + u8lenght;
                } else
                {
                    int length = stringData.length();
                    byte data[] = stringData.getBytes("UTF-16LE");
                    if(length > 32767)
                    {
                        int x = length >> 16 | 0x8000;
                        baos.write(x);
                        baos.write(x >> 8);
                        offset += 2;
                    }
                    baos.write(length);
                    baos.write(length >> 8);
                    baos.write(data);
                    baos.write(0);
                    baos.write(0);
                    offset += 4 + data.length;
                }
            }
        }

        this.stringData = baos.toByteArray();
    }

    public void write(ByteBuffer out)
        throws IOException
    {
        out.putInt(size());
        out.putInt(0);
        out.putInt(useUTF8 ? 256 : 0);
        out.putInt(28 + size() * 4);
        out.putInt(0);
        StringItem item;
        for(Iterator iterator = iterator(); iterator.hasNext(); out.putInt(item.dataOffset))
            item = (StringItem)iterator.next();

        out.put(stringData);
    }

    private static final int UTF8_FLAG = 256;
    byte stringData[];
    private boolean useUTF8;
}
