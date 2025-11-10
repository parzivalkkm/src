// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AxmlParser.java

package pxb.android.axml;

import java.io.IOException;
import java.nio.*;
import pxb.android.ResConst;
import pxb.android.StringItems;

// Referenced classes of package pxb.android.axml:
//            NodeVisitor, ValueWrapper

public class AxmlParser
    implements ResConst
{

    public AxmlParser(byte data[])
    {
        this(ByteBuffer.wrap(data));
    }

    public AxmlParser(ByteBuffer in)
    {
        fileSize = -1;
        this.in = in.order(ByteOrder.LITTLE_ENDIAN);
    }

    public int getAttrCount()
    {
        return attributeCount;
    }

    public int getAttributeCount()
    {
        return attributeCount;
    }

    public String getAttrName(int i)
    {
        int idx = attrs.get(i * 5 + 1);
        return strings[idx];
    }

    public String getAttrNs(int i)
    {
        int idx = attrs.get(i * 5 + 0);
        return idx < 0 ? null : strings[idx];
    }

    String getAttrRawString(int i)
    {
        int idx = attrs.get(i * 5 + 2);
        if(idx >= 0)
            return strings[idx];
        else
            return null;
    }

    public int getAttrResId(int i)
    {
        if(resourceIds != null)
        {
            int idx = attrs.get(i * 5 + 1);
            if(idx >= 0 && idx < resourceIds.length)
                return resourceIds[idx];
        }
        return -1;
    }

    public int getAttrType(int i)
    {
        return attrs.get(i * 5 + 3) >> 24;
    }

    public Object getAttrValue(int i)
    {
        int v = attrs.get(i * 5 + 4);
        if(i == idAttribute)
            return ValueWrapper.wrapId(v, getAttrRawString(i));
        if(i == styleAttribute)
            return ValueWrapper.wrapStyle(v, getAttrRawString(i));
        if(i == classAttribute)
            return ValueWrapper.wrapClass(v, getAttrRawString(i));
        switch(getAttrType(i))
        {
        case 3: // '\003'
            return strings[v];

        case 18: // '\022'
            return Boolean.valueOf(v != 0);
        }
        return Integer.valueOf(v);
    }

    public int getLineNumber()
    {
        return lineNumber;
    }

    public String getName()
    {
        return strings[nameIdx];
    }

    public String getNamespacePrefix()
    {
        return strings[prefixIdx];
    }

    public String getNamespaceUri()
    {
        return nsIdx < 0 ? null : strings[nsIdx];
    }

    public String getText()
    {
        return strings[textIdx];
    }

    public int next()
        throws IOException
    {
        if(fileSize < 0)
        {
            int type = in.getInt() & 0xffff;
            if(type != 3)
            {
                throw new RuntimeException();
            } else
            {
                fileSize = in.getInt();
                return 1;
            }
        }
        int event = -1;
        for(int p = in.position(); p < fileSize; p = in.position())
        {
            int type = in.getInt() & 0xffff;
            int size = in.getInt();
            switch(type)
            {
            case 258: 
                lineNumber = in.getInt();
                in.getInt();
                nsIdx = in.getInt();
                nameIdx = in.getInt();
                int flag = in.getInt();
                if(flag != 0x140014)
                    throw new RuntimeException();
                attributeCount = in.getShort() & 0xffff;
                idAttribute = (in.getShort() & 0xffff) - 1;
                classAttribute = (in.getShort() & 0xffff) - 1;
                styleAttribute = (in.getShort() & 0xffff) - 1;
                attrs = in.asIntBuffer();
                event = 2;
                break;

            case 259: 
                in.position(p + size);
                event = 3;
                break;

            case 256: 
                lineNumber = in.getInt();
                in.getInt();
                prefixIdx = in.getInt();
                nsIdx = in.getInt();
                event = 4;
                break;

            case 257: 
                in.position(p + size);
                event = 5;
                break;

            case 1: // '\001'
                strings = StringItems.read(in);
                in.position(p + size);
                continue;

            case 384: 
                int count = size / 4 - 2;
                resourceIds = new int[count];
                for(int i = 0; i < count; i++)
                    resourceIds[i] = in.getInt();

                in.position(p + size);
                continue;

            case 260: 
                lineNumber = in.getInt();
                in.getInt();
                textIdx = in.getInt();
                in.getInt();
                in.getInt();
                event = 6;
                break;

            default:
                throw new RuntimeException((new StringBuilder()).append("Unsupported type: ").append(type).toString());
            }
            in.position(p + size);
            return event;
        }

        return 7;
    }

    public static final int END_FILE = 7;
    public static final int END_NS = 5;
    public static final int END_TAG = 3;
    public static final int START_FILE = 1;
    public static final int START_NS = 4;
    public static final int START_TAG = 2;
    public static final int TEXT = 6;
    private int attributeCount;
    private IntBuffer attrs;
    private int classAttribute;
    private int fileSize;
    private int idAttribute;
    private ByteBuffer in;
    private int lineNumber;
    private int nameIdx;
    private int nsIdx;
    private int prefixIdx;
    private int resourceIds[];
    private String strings[];
    private int styleAttribute;
    private int textIdx;
}
