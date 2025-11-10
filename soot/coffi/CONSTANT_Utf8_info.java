// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Utf8_info.java

package soot.coffi;

import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.G;
import soot.Value;
import soot.jimple.StringConstant;

// Referenced classes of package soot.coffi:
//            cp_info, Utf8_Enumeration

public class CONSTANT_Utf8_info extends cp_info
{

    public CONSTANT_Utf8_info(DataInputStream d)
        throws IOException
    {
        int len = d.readUnsignedShort();
        bytes = new byte[len + 2];
        bytes[0] = (byte)(len >> 8);
        bytes[1] = (byte)(len & 0xff);
        if(len > 0)
        {
            for(int j = 0; j < len; j++)
                bytes[j + 2] = (byte)d.readUnsignedByte();

        }
    }

    public void writeBytes(DataOutputStream dd)
        throws IOException
    {
        int len = bytes.length;
        dd.writeShort(len - 2);
        dd.write(bytes, 2, len - 2);
    }

    public int length()
    {
        return ((bytes[0] & 0xff) << 8) + (bytes[1] & 0xff);
    }

    public int size()
    {
        return length() + 3;
    }

    public String convert()
    {
        if(s == null)
            try
            {
                ByteArrayInputStream bs = new ByteArrayInputStream(bytes);
                DataInputStream d = new DataInputStream(bs);
                String buf = d.readUTF();
                sHashCode = buf.hashCode();
                return buf;
            }
            catch(IOException e)
            {
                return "!!IOException!!";
            }
        else
            return s;
    }

    public void fixConversion(String rep)
    {
        if(sHashCode != rep.hashCode())
            throw new RuntimeException("bad use of fixConversion!");
        if(s == null)
            s = rep;
    }

    public boolean equals(CONSTANT_Utf8_info cu)
    {
        int j = bytes.length;
        if(j != cu.bytes.length)
            return false;
        for(int i = 0; i < j; i++)
            if(bytes[i] != cu.bytes[i])
                return false;

        return true;
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        return compareTo(cp);
    }

    public int compareTo(cp_info cp)
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_Utf8_info cu = (CONSTANT_Utf8_info)cp;
        G.v().coffi_CONSTANT_Utf8_info_e1.reset(bytes);
        G.v().coffi_CONSTANT_Utf8_info_e2.reset(cu.bytes);
        while(G.v().coffi_CONSTANT_Utf8_info_e1.hasMoreElements() && G.v().coffi_CONSTANT_Utf8_info_e2.hasMoreElements()) 
        {
            G.v().coffi_CONSTANT_Utf8_info_e1.nextElement();
            G.v().coffi_CONSTANT_Utf8_info_e2.nextElement();
            if(G.v().coffi_CONSTANT_Utf8_info_e1.c < G.v().coffi_CONSTANT_Utf8_info_e2.c)
                return -1;
            if(G.v().coffi_CONSTANT_Utf8_info_e2.c < G.v().coffi_CONSTANT_Utf8_info_e1.c)
                return 1;
        }
        if(G.v().coffi_CONSTANT_Utf8_info_e1.hasMoreElements())
            return -1;
        return !G.v().coffi_CONSTANT_Utf8_info_e2.hasMoreElements() ? 0 : 1;
    }

    public static byte[] toUtf8(String s)
    {
        try
        {
            ByteArrayOutputStream bs = new ByteArrayOutputStream(s.length());
            DataOutputStream d = new DataOutputStream(bs);
            d.writeUTF(s);
            return bs.toByteArray();
        }
        catch(IOException e)
        {
            logger.debug((new StringBuilder()).append("Some sort of IO exception in toUtf8 with ").append(s).toString());
        }
        return null;
    }

    public String toString(cp_info constant_pool[])
    {
        return convert();
    }

    public String typeName()
    {
        return "utf8";
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return StringConstant.v(convert());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/CONSTANT_Utf8_info);
    private int sHashCode;
    private String s;
    private final byte bytes[];

}
