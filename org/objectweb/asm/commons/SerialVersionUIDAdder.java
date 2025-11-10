// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerialVersionUIDAdder.java

package org.objectweb.asm.commons;

import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import org.objectweb.asm.*;

public class SerialVersionUIDAdder extends ClassVisitor
{
    private static final class Item
        implements Comparable
    {

        public int compareTo(Item item)
        {
            int result = name.compareTo(item.name);
            if(result == 0)
                result = descriptor.compareTo(item.descriptor);
            return result;
        }

        public boolean equals(Object other)
        {
            if(other instanceof Item)
                return compareTo((Item)other) == 0;
            else
                return false;
        }

        public int hashCode()
        {
            return name.hashCode() ^ descriptor.hashCode();
        }

        public volatile int compareTo(Object obj)
        {
            return compareTo((Item)obj);
        }

        final String name;
        final int access;
        final String descriptor;

        Item(String name, int access, String descriptor)
        {
            this.name = name;
            this.access = access;
            this.descriptor = descriptor;
        }
    }


    public SerialVersionUIDAdder(ClassVisitor classVisitor)
    {
        this(0x90000, classVisitor);
        if(getClass() != org/objectweb/asm/commons/SerialVersionUIDAdder)
            throw new IllegalStateException();
        else
            return;
    }

    protected SerialVersionUIDAdder(int api, ClassVisitor classVisitor)
    {
        super(api, classVisitor);
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        computeSvuid = (access & 0x4000) == 0;
        if(computeSvuid)
        {
            this.name = name;
            this.access = access;
            this.interfaces = (String[])interfaces.clone();
            svuidFields = new ArrayList();
            svuidConstructors = new ArrayList();
            svuidMethods = new ArrayList();
        }
        super.visit(version, access, name, signature, superName, interfaces);
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        if(computeSvuid)
        {
            if("<clinit>".equals(name))
                hasStaticInitializer = true;
            int mods = access & 0xd3f;
            if((access & 2) == 0)
                if("<init>".equals(name))
                    svuidConstructors.add(new Item(name, mods, descriptor));
                else
                if(!"<clinit>".equals(name))
                    svuidMethods.add(new Item(name, mods, descriptor));
        }
        return super.visitMethod(access, name, descriptor, signature, exceptions);
    }

    public FieldVisitor visitField(int access, String name, String desc, String signature, Object value)
    {
        if(computeSvuid)
        {
            if("serialVersionUID".equals(name))
            {
                computeSvuid = false;
                hasSvuid = true;
            }
            if((access & 2) == 0 || (access & 0x88) == 0)
            {
                int mods = access & 0xdf;
                svuidFields.add(new Item(name, mods, desc));
            }
        }
        return super.visitField(access, name, desc, signature, value);
    }

    public void visitInnerClass(String innerClassName, String outerName, String innerName, int innerClassAccess)
    {
        if(name != null && name.equals(innerClassName))
            access = innerClassAccess;
        super.visitInnerClass(innerClassName, outerName, innerName, innerClassAccess);
    }

    public void visitEnd()
    {
        if(computeSvuid && !hasSvuid)
            try
            {
                addSVUID(computeSVUID());
            }
            catch(IOException e)
            {
                throw new IllegalStateException((new StringBuilder()).append("Error while computing SVUID for ").append(name).toString(), e);
            }
        super.visitEnd();
    }

    public boolean hasSVUID()
    {
        return hasSvuid;
    }

    protected void addSVUID(long svuid)
    {
        FieldVisitor fieldVisitor = super.visitField(24, "serialVersionUID", "J", null, Long.valueOf(svuid));
        if(fieldVisitor != null)
            fieldVisitor.visitEnd();
    }

    protected long computeSVUID()
        throws IOException
    {
        long svuid;
        ByteArrayOutputStream byteArrayOutputStream;
        svuid = 0L;
        byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(name.replace('/', '.'));
        int mods = access;
        if((mods & 0x200) != 0)
            mods = svuidMethods.isEmpty() ? mods & 0xfffffbff : mods | 0x400;
        dataOutputStream.writeInt(mods & 0x611);
        Arrays.sort(interfaces);
        byte hashBytes[] = interfaces;
        int j = hashBytes.length;
        for(int k = 0; k < j; k++)
        {
            String interfaceName = hashBytes[k];
            dataOutputStream.writeUTF(interfaceName.replace('/', '.'));
        }

        writeItems(svuidFields, dataOutputStream, false);
        if(hasStaticInitializer)
        {
            dataOutputStream.writeUTF("<clinit>");
            dataOutputStream.writeInt(8);
            dataOutputStream.writeUTF("()V");
        }
        writeItems(svuidConstructors, dataOutputStream, true);
        writeItems(svuidMethods, dataOutputStream, true);
        dataOutputStream.flush();
        hashBytes = computeSHAdigest(byteArrayOutputStream.toByteArray());
        for(int i = Math.min(hashBytes.length, 8) - 1; i >= 0; i--)
            svuid = svuid << 8 | (long)(hashBytes[i] & 0xff);

        dataOutputStream.close();
        break MISSING_BLOCK_LABEL_286;
        Throwable throwable1;
        throwable1;
        dataOutputStream.close();
          goto _L1
        Throwable throwable2;
        throwable2;
        throwable1;
        throwable2;
        JVM INSTR pop2 ;
_L1:
        throw throwable1;
        byteArrayOutputStream.close();
        break MISSING_BLOCK_LABEL_312;
        Throwable throwable;
        throwable;
        byteArrayOutputStream.close();
          goto _L2
        throwable1;
        throwable;
        throwable1;
        JVM INSTR pop2 ;
_L2:
        throw throwable;
        return svuid;
    }

    protected byte[] computeSHAdigest(byte value[])
    {
        try
        {
            return MessageDigest.getInstance("SHA").digest(value);
        }
        catch(NoSuchAlgorithmException e)
        {
            throw new UnsupportedOperationException(e);
        }
    }

    private static void writeItems(Collection itemCollection, DataOutput dataOutputStream, boolean dotted)
        throws IOException
    {
        Item items[] = (Item[])itemCollection.toArray(new Item[0]);
        Arrays.sort(items);
        Item aitem[] = items;
        int i = aitem.length;
        for(int j = 0; j < i; j++)
        {
            Item item = aitem[j];
            dataOutputStream.writeUTF(item.name);
            dataOutputStream.writeInt(item.access);
            dataOutputStream.writeUTF(dotted ? item.descriptor.replace('/', '.') : item.descriptor);
        }

    }

    private static final String CLINIT = "<clinit>";
    private boolean computeSvuid;
    private boolean hasSvuid;
    private int access;
    private String name;
    private String interfaces[];
    private Collection svuidFields;
    private boolean hasStaticInitializer;
    private Collection svuidConstructors;
    private Collection svuidMethods;
}
