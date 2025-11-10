// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleHashesAttribute.java

package org.objectweb.asm.commons;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.*;

public final class ModuleHashesAttribute extends Attribute
{

    public ModuleHashesAttribute(String algorithm, List modules, List hashes)
    {
        super("ModuleHashes");
        this.algorithm = algorithm;
        this.modules = modules;
        this.hashes = hashes;
    }

    public ModuleHashesAttribute()
    {
        this(null, null, null);
    }

    protected Attribute read(ClassReader classReader, int offset, int length, char charBuffer[], int codeAttributeOffset, Label labels[])
    {
        int currentOffset = offset;
        String hashAlgorithm = classReader.readUTF8(currentOffset, charBuffer);
        currentOffset += 2;
        int numModules = classReader.readUnsignedShort(currentOffset);
        currentOffset += 2;
        ArrayList moduleList = new ArrayList(numModules);
        ArrayList hashList = new ArrayList(numModules);
        for(int i = 0; i < numModules; i++)
        {
            String module = classReader.readModule(currentOffset, charBuffer);
            currentOffset += 2;
            moduleList.add(module);
            int hashLength = classReader.readUnsignedShort(currentOffset);
            currentOffset += 2;
            byte hash[] = new byte[hashLength];
            for(int j = 0; j < hashLength; j++)
            {
                hash[j] = (byte)classReader.readByte(currentOffset);
                currentOffset++;
            }

            hashList.add(hash);
        }

        return new ModuleHashesAttribute(hashAlgorithm, moduleList, hashList);
    }

    protected ByteVector write(ClassWriter classWriter, byte code[], int codeLength, int maxStack, int maxLocals)
    {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(classWriter.newUTF8(algorithm));
        if(modules == null)
        {
            byteVector.putShort(0);
        } else
        {
            int numModules = modules.size();
            byteVector.putShort(numModules);
            for(int i = 0; i < numModules; i++)
            {
                String module = (String)modules.get(i);
                byte hash[] = (byte[])hashes.get(i);
                byteVector.putShort(classWriter.newModule(module)).putShort(hash.length).putByteArray(hash, 0, hash.length);
            }

        }
        return byteVector;
    }

    public String algorithm;
    public List modules;
    public List hashes;
}
