// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassTailor.java

package com.sun.xml.bind.v2.bytecode;

import com.sun.xml.bind.Util;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.sun.xml.bind.v2.bytecode:
//            SecureLoader

public final class ClassTailor
{

    private ClassTailor()
    {
    }

    public static String toVMClassName(Class c)
    {
        if(!$assertionsDisabled && c.isPrimitive())
            throw new AssertionError();
        if(c.isArray())
            return toVMTypeName(c);
        else
            return c.getName().replace('.', '/');
    }

    public static String toVMTypeName(Class c)
    {
        if(c.isArray())
            return (new StringBuilder()).append('[').append(toVMTypeName(c.getComponentType())).toString();
        if(c.isPrimitive())
        {
            if(c == Boolean.TYPE)
                return "Z";
            if(c == Character.TYPE)
                return "C";
            if(c == Byte.TYPE)
                return "B";
            if(c == Double.TYPE)
                return "D";
            if(c == Float.TYPE)
                return "F";
            if(c == Integer.TYPE)
                return "I";
            if(c == Long.TYPE)
                return "J";
            if(c == Short.TYPE)
                return "S";
            else
                throw new IllegalArgumentException(c.getName());
        } else
        {
            return (new StringBuilder()).append('L').append(c.getName().replace('.', '/')).append(';').toString();
        }
    }

    public static transient byte[] tailor(Class templateClass, String newClassName, String replacements[])
    {
        String vmname = toVMClassName(templateClass);
        return tailor(SecureLoader.getClassClassLoader(templateClass).getResourceAsStream((new StringBuilder()).append(vmname).append(".class").toString()), vmname, newClassName, replacements);
    }

    public static transient byte[] tailor(InputStream image, String templateClassName, String newClassName, String replacements[])
    {
        DataInputStream in = new DataInputStream(image);
        try
        {
            ByteArrayOutputStream baos = new ByteArrayOutputStream(1024);
            DataOutputStream out = new DataOutputStream(baos);
            long l = in.readLong();
            out.writeLong(l);
            short count = in.readShort();
            out.writeShort(count);
            for(int i = 0; i < count; i++)
            {
                byte tag = in.readByte();
                out.writeByte(tag);
                switch(tag)
                {
                case 0: // '\0'
                    break;

                case 1: // '\001'
                    String value = in.readUTF();
                    if(value.equals(templateClassName))
                    {
                        value = newClassName;
                    } else
                    {
                        int j = 0;
                        do
                        {
                            if(j >= replacements.length)
                                break;
                            if(value.equals(replacements[j]))
                            {
                                value = replacements[j + 1];
                                break;
                            }
                            j += 2;
                        } while(true);
                    }
                    out.writeUTF(value);
                    break;

                case 3: // '\003'
                case 4: // '\004'
                    out.writeInt(in.readInt());
                    break;

                case 5: // '\005'
                case 6: // '\006'
                    i++;
                    out.writeLong(in.readLong());
                    break;

                case 7: // '\007'
                case 8: // '\b'
                    out.writeShort(in.readShort());
                    break;

                case 9: // '\t'
                case 10: // '\n'
                case 11: // '\013'
                case 12: // '\f'
                    out.writeInt(in.readInt());
                    break;

                case 2: // '\002'
                default:
                    throw new IllegalArgumentException((new StringBuilder()).append("Unknown constant type ").append(tag).toString());
                }
            }

            byte buf[] = new byte[512];
            int len;
            while((len = in.read(buf)) > 0) 
                out.write(buf, 0, len);
            in.close();
            out.close();
            return baos.toByteArray();
        }
        catch(IOException e)
        {
            logger.log(Level.WARNING, "failed to tailor", e);
        }
        return null;
    }

    private static final Logger logger = Util.getClassLogger();
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/bytecode/ClassTailor.desiredAssertionStatus();

}
