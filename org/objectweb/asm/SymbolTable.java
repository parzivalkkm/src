// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymbolTable.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            ByteVector, ClassReader, Symbol, Type, 
//            Handle, ConstantDynamic, ClassWriter

final class SymbolTable
{
    private static class Entry extends Symbol
    {

        final int hashCode;
        Entry next;

        Entry(int index, int tag, String owner, String name, String value, long data, 
                int hashCode)
        {
            super(index, tag, owner, name, value, data);
            this.hashCode = hashCode;
        }

        Entry(int index, int tag, String value, int hashCode)
        {
            super(index, tag, null, null, value, 0L);
            this.hashCode = hashCode;
        }

        Entry(int index, int tag, String value, long data, int hashCode)
        {
            super(index, tag, null, null, value, data);
            this.hashCode = hashCode;
        }

        Entry(int index, int tag, String name, String value, int hashCode)
        {
            super(index, tag, null, name, value, 0L);
            this.hashCode = hashCode;
        }

        Entry(int index, int tag, long data, int hashCode)
        {
            super(index, tag, null, null, null, data);
            this.hashCode = hashCode;
        }
    }


    SymbolTable(ClassWriter classWriter)
    {
        this.classWriter = classWriter;
        sourceClassReader = null;
        entries = new Entry[256];
        constantPoolCount = 1;
        constantPool = new ByteVector();
    }

    SymbolTable(ClassWriter classWriter, ClassReader classReader)
    {
        this.classWriter = classWriter;
        sourceClassReader = classReader;
        byte inputBytes[] = classReader.classFileBuffer;
        int constantPoolOffset = classReader.getItem(1) - 1;
        int constantPoolLength = classReader.header - constantPoolOffset;
        constantPoolCount = classReader.getItemCount();
        constantPool = new ByteVector(constantPoolLength);
        constantPool.putByteArray(inputBytes, constantPoolOffset, constantPoolLength);
        entries = new Entry[constantPoolCount * 2];
        char charBuffer[] = new char[classReader.getMaxStringLength()];
        boolean hasBootstrapMethods = false;
        int itemTag;
        for(int itemIndex = 1; itemIndex < constantPoolCount; itemIndex += itemTag != 5 && itemTag != 6 ? 1 : 2)
        {
            int itemOffset = classReader.getItem(itemIndex);
            itemTag = inputBytes[itemOffset - 1];
            switch(itemTag)
            {
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            {
                int nameAndTypeItemOffset = classReader.getItem(classReader.readUnsignedShort(itemOffset + 2));
                addConstantMemberReference(itemIndex, itemTag, classReader.readClass(itemOffset, charBuffer), classReader.readUTF8(nameAndTypeItemOffset, charBuffer), classReader.readUTF8(nameAndTypeItemOffset + 2, charBuffer));
                break;
            }

            case 3: // '\003'
            case 4: // '\004'
            {
                addConstantIntegerOrFloat(itemIndex, itemTag, classReader.readInt(itemOffset));
                break;
            }

            case 12: // '\f'
            {
                addConstantNameAndType(itemIndex, classReader.readUTF8(itemOffset, charBuffer), classReader.readUTF8(itemOffset + 2, charBuffer));
                break;
            }

            case 5: // '\005'
            case 6: // '\006'
            {
                addConstantLongOrDouble(itemIndex, itemTag, classReader.readLong(itemOffset));
                break;
            }

            case 1: // '\001'
            {
                addConstantUtf8(itemIndex, classReader.readUtf(itemIndex, charBuffer));
                break;
            }

            case 15: // '\017'
            {
                int memberRefItemOffset = classReader.getItem(classReader.readUnsignedShort(itemOffset + 1));
                int nameAndTypeItemOffset = classReader.getItem(classReader.readUnsignedShort(memberRefItemOffset + 2));
                addConstantMethodHandle(itemIndex, classReader.readByte(itemOffset), classReader.readClass(memberRefItemOffset, charBuffer), classReader.readUTF8(nameAndTypeItemOffset, charBuffer), classReader.readUTF8(nameAndTypeItemOffset + 2, charBuffer));
                break;
            }

            case 17: // '\021'
            case 18: // '\022'
            {
                hasBootstrapMethods = true;
                int nameAndTypeItemOffset = classReader.getItem(classReader.readUnsignedShort(itemOffset + 2));
                addConstantDynamicOrInvokeDynamicReference(itemTag, itemIndex, classReader.readUTF8(nameAndTypeItemOffset, charBuffer), classReader.readUTF8(nameAndTypeItemOffset + 2, charBuffer), classReader.readUnsignedShort(itemOffset));
                break;
            }

            case 7: // '\007'
            case 8: // '\b'
            case 16: // '\020'
            case 19: // '\023'
            case 20: // '\024'
            {
                addConstantUtf8Reference(itemIndex, itemTag, classReader.readUTF8(itemOffset, charBuffer));
                break;
            }

            case 2: // '\002'
            case 13: // '\r'
            case 14: // '\016'
            default:
            {
                throw new IllegalArgumentException();
            }
            }
        }

        if(hasBootstrapMethods)
            copyBootstrapMethods(classReader, charBuffer);
    }

    private void copyBootstrapMethods(ClassReader classReader, char charBuffer[])
    {
        byte inputBytes[] = classReader.classFileBuffer;
        int currentAttributeOffset = classReader.getFirstAttributeOffset();
        int i = classReader.readUnsignedShort(currentAttributeOffset - 2);
        do
        {
            if(i <= 0)
                break;
            String attributeName = classReader.readUTF8(currentAttributeOffset, charBuffer);
            if("BootstrapMethods".equals(attributeName))
            {
                bootstrapMethodCount = classReader.readUnsignedShort(currentAttributeOffset + 6);
                break;
            }
            currentAttributeOffset += 6 + classReader.readInt(currentAttributeOffset + 2);
            i--;
        } while(true);
        if(bootstrapMethodCount > 0)
        {
            int bootstrapMethodsOffset = currentAttributeOffset + 8;
            int bootstrapMethodsLength = classReader.readInt(currentAttributeOffset + 2) - 2;
            bootstrapMethods = new ByteVector(bootstrapMethodsLength);
            bootstrapMethods.putByteArray(inputBytes, bootstrapMethodsOffset, bootstrapMethodsLength);
            int currentOffset = bootstrapMethodsOffset;
            for(int i = 0; i < bootstrapMethodCount; i++)
            {
                int offset = currentOffset - bootstrapMethodsOffset;
                int bootstrapMethodRef = classReader.readUnsignedShort(currentOffset);
                currentOffset += 2;
                int numBootstrapArguments = classReader.readUnsignedShort(currentOffset);
                currentOffset += 2;
                int hashCode;
                int bootstrapArgument;
                for(hashCode = classReader.readConst(bootstrapMethodRef, charBuffer).hashCode(); numBootstrapArguments-- > 0; hashCode ^= classReader.readConst(bootstrapArgument, charBuffer).hashCode())
                {
                    bootstrapArgument = classReader.readUnsignedShort(currentOffset);
                    currentOffset += 2;
                }

                add(new Entry(i, 64, offset, hashCode & 0x7fffffff));
            }

        }
    }

    ClassReader getSource()
    {
        return sourceClassReader;
    }

    int getMajorVersion()
    {
        return majorVersion;
    }

    String getClassName()
    {
        return className;
    }

    int setMajorVersionAndClassName(int majorVersion, String className)
    {
        this.majorVersion = majorVersion;
        this.className = className;
        return addConstantClass(className).index;
    }

    int getConstantPoolCount()
    {
        return constantPoolCount;
    }

    int getConstantPoolLength()
    {
        return constantPool.length;
    }

    void putConstantPool(ByteVector output)
    {
        output.putShort(constantPoolCount).putByteArray(constantPool.data, 0, constantPool.length);
    }

    int computeBootstrapMethodsSize()
    {
        if(bootstrapMethods != null)
        {
            addConstantUtf8("BootstrapMethods");
            return 8 + bootstrapMethods.length;
        } else
        {
            return 0;
        }
    }

    void putBootstrapMethods(ByteVector output)
    {
        if(bootstrapMethods != null)
            output.putShort(addConstantUtf8("BootstrapMethods")).putInt(bootstrapMethods.length + 2).putShort(bootstrapMethodCount).putByteArray(bootstrapMethods.data, 0, bootstrapMethods.length);
    }

    private Entry get(int hashCode)
    {
        return entries[hashCode % entries.length];
    }

    private Entry put(Entry entry)
    {
        if(entryCount > (entries.length * 3) / 4)
        {
            int currentCapacity = entries.length;
            int newCapacity = currentCapacity * 2 + 1;
            Entry newEntries[] = new Entry[newCapacity];
            for(int i = currentCapacity - 1; i >= 0; i--)
            {
                Entry nextEntry;
                for(Entry currentEntry = entries[i]; currentEntry != null; currentEntry = nextEntry)
                {
                    int newCurrentEntryIndex = currentEntry.hashCode % newCapacity;
                    nextEntry = currentEntry.next;
                    currentEntry.next = newEntries[newCurrentEntryIndex];
                    newEntries[newCurrentEntryIndex] = currentEntry;
                }

            }

            entries = newEntries;
        }
        entryCount++;
        int index = entry.hashCode % entries.length;
        entry.next = entries[index];
        return entries[index] = entry;
    }

    private void add(Entry entry)
    {
        entryCount++;
        int index = entry.hashCode % entries.length;
        entry.next = entries[index];
        entries[index] = entry;
    }

    Symbol addConstant(Object value)
    {
        if(value instanceof Integer)
            return addConstantInteger(((Integer)value).intValue());
        if(value instanceof Byte)
            return addConstantInteger(((Byte)value).intValue());
        if(value instanceof Character)
            return addConstantInteger(((Character)value).charValue());
        if(value instanceof Short)
            return addConstantInteger(((Short)value).intValue());
        if(value instanceof Boolean)
            return addConstantInteger(((Boolean)value).booleanValue() ? 1 : 0);
        if(value instanceof Float)
            return addConstantFloat(((Float)value).floatValue());
        if(value instanceof Long)
            return addConstantLong(((Long)value).longValue());
        if(value instanceof Double)
            return addConstantDouble(((Double)value).doubleValue());
        if(value instanceof String)
            return addConstantString((String)value);
        if(value instanceof Type)
        {
            Type type = (Type)value;
            int typeSort = type.getSort();
            if(typeSort == 10)
                return addConstantClass(type.getInternalName());
            if(typeSort == 11)
                return addConstantMethodType(type.getDescriptor());
            else
                return addConstantClass(type.getDescriptor());
        }
        if(value instanceof Handle)
        {
            Handle handle = (Handle)value;
            return addConstantMethodHandle(handle.getTag(), handle.getOwner(), handle.getName(), handle.getDesc(), handle.isInterface());
        }
        if(value instanceof ConstantDynamic)
        {
            ConstantDynamic constantDynamic = (ConstantDynamic)value;
            return addConstantDynamic(constantDynamic.getName(), constantDynamic.getDescriptor(), constantDynamic.getBootstrapMethod(), constantDynamic.getBootstrapMethodArgumentsUnsafe());
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("value ").append(value).toString());
        }
    }

    Symbol addConstantClass(String value)
    {
        return addConstantUtf8Reference(7, value);
    }

    Symbol addConstantFieldref(String owner, String name, String descriptor)
    {
        return addConstantMemberReference(9, owner, name, descriptor);
    }

    Symbol addConstantMethodref(String owner, String name, String descriptor, boolean isInterface)
    {
        int tag = isInterface ? 11 : 10;
        return addConstantMemberReference(tag, owner, name, descriptor);
    }

    private Entry addConstantMemberReference(int tag, String owner, String name, String descriptor)
    {
        int hashCode = hash(tag, owner, name, descriptor);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == tag && entry.hashCode == hashCode && entry.owner.equals(owner) && entry.name.equals(name) && entry.value.equals(descriptor))
                return entry;

        constantPool.put122(tag, addConstantClass(owner).index, addConstantNameAndType(name, descriptor));
        return put(new Entry(constantPoolCount++, tag, owner, name, descriptor, 0L, hashCode));
    }

    private void addConstantMemberReference(int index, int tag, String owner, String name, String descriptor)
    {
        add(new Entry(index, tag, owner, name, descriptor, 0L, hash(tag, owner, name, descriptor)));
    }

    Symbol addConstantString(String value)
    {
        return addConstantUtf8Reference(8, value);
    }

    Symbol addConstantInteger(int value)
    {
        return addConstantIntegerOrFloat(3, value);
    }

    Symbol addConstantFloat(float value)
    {
        return addConstantIntegerOrFloat(4, Float.floatToRawIntBits(value));
    }

    private Symbol addConstantIntegerOrFloat(int tag, int value)
    {
        int hashCode = hash(tag, value);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == tag && entry.hashCode == hashCode && entry.data == (long)value)
                return entry;

        constantPool.putByte(tag).putInt(value);
        return put(new Entry(constantPoolCount++, tag, value, hashCode));
    }

    private void addConstantIntegerOrFloat(int index, int tag, int value)
    {
        add(new Entry(index, tag, value, hash(tag, value)));
    }

    Symbol addConstantLong(long value)
    {
        return addConstantLongOrDouble(5, value);
    }

    Symbol addConstantDouble(double value)
    {
        return addConstantLongOrDouble(6, Double.doubleToRawLongBits(value));
    }

    private Symbol addConstantLongOrDouble(int tag, long value)
    {
        int hashCode = hash(tag, value);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == tag && entry.hashCode == hashCode && entry.data == value)
                return entry;

        int index = constantPoolCount;
        constantPool.putByte(tag).putLong(value);
        constantPoolCount += 2;
        return put(new Entry(index, tag, value, hashCode));
    }

    private void addConstantLongOrDouble(int index, int tag, long value)
    {
        add(new Entry(index, tag, value, hash(tag, value)));
    }

    int addConstantNameAndType(String name, String descriptor)
    {
        int tag = 12;
        int hashCode = hash(12, name, descriptor);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 12 && entry.hashCode == hashCode && entry.name.equals(name) && entry.value.equals(descriptor))
                return entry.index;

        constantPool.put122(12, addConstantUtf8(name), addConstantUtf8(descriptor));
        return put(new Entry(constantPoolCount++, 12, name, descriptor, hashCode)).index;
    }

    private void addConstantNameAndType(int index, String name, String descriptor)
    {
        int tag = 12;
        add(new Entry(index, 12, name, descriptor, hash(12, name, descriptor)));
    }

    int addConstantUtf8(String value)
    {
        int hashCode = hash(1, value);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 1 && entry.hashCode == hashCode && entry.value.equals(value))
                return entry.index;

        constantPool.putByte(1).putUTF8(value);
        return put(new Entry(constantPoolCount++, 1, value, hashCode)).index;
    }

    private void addConstantUtf8(int index, String value)
    {
        add(new Entry(index, 1, value, hash(1, value)));
    }

    Symbol addConstantMethodHandle(int referenceKind, String owner, String name, String descriptor, boolean isInterface)
    {
        int tag = 15;
        int hashCode = hash(15, owner, name, descriptor, referenceKind);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 15 && entry.hashCode == hashCode && entry.data == (long)referenceKind && entry.owner.equals(owner) && entry.name.equals(name) && entry.value.equals(descriptor))
                return entry;

        if(referenceKind <= 4)
            constantPool.put112(15, referenceKind, addConstantFieldref(owner, name, descriptor).index);
        else
            constantPool.put112(15, referenceKind, addConstantMethodref(owner, name, descriptor, isInterface).index);
        return put(new Entry(constantPoolCount++, 15, owner, name, descriptor, referenceKind, hashCode));
    }

    private void addConstantMethodHandle(int index, int referenceKind, String owner, String name, String descriptor)
    {
        int tag = 15;
        int hashCode = hash(15, owner, name, descriptor, referenceKind);
        add(new Entry(index, 15, owner, name, descriptor, referenceKind, hashCode));
    }

    Symbol addConstantMethodType(String methodDescriptor)
    {
        return addConstantUtf8Reference(16, methodDescriptor);
    }

    transient Symbol addConstantDynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        Symbol bootstrapMethod = addBootstrapMethod(bootstrapMethodHandle, bootstrapMethodArguments);
        return addConstantDynamicOrInvokeDynamicReference(17, name, descriptor, bootstrapMethod.index);
    }

    transient Symbol addConstantInvokeDynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        Symbol bootstrapMethod = addBootstrapMethod(bootstrapMethodHandle, bootstrapMethodArguments);
        return addConstantDynamicOrInvokeDynamicReference(18, name, descriptor, bootstrapMethod.index);
    }

    private Symbol addConstantDynamicOrInvokeDynamicReference(int tag, String name, String descriptor, int bootstrapMethodIndex)
    {
        int hashCode = hash(tag, name, descriptor, bootstrapMethodIndex);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == tag && entry.hashCode == hashCode && entry.data == (long)bootstrapMethodIndex && entry.name.equals(name) && entry.value.equals(descriptor))
                return entry;

        constantPool.put122(tag, bootstrapMethodIndex, addConstantNameAndType(name, descriptor));
        return put(new Entry(constantPoolCount++, tag, null, name, descriptor, bootstrapMethodIndex, hashCode));
    }

    private void addConstantDynamicOrInvokeDynamicReference(int tag, int index, String name, String descriptor, int bootstrapMethodIndex)
    {
        int hashCode = hash(tag, name, descriptor, bootstrapMethodIndex);
        add(new Entry(index, tag, null, name, descriptor, bootstrapMethodIndex, hashCode));
    }

    Symbol addConstantModule(String moduleName)
    {
        return addConstantUtf8Reference(19, moduleName);
    }

    Symbol addConstantPackage(String packageName)
    {
        return addConstantUtf8Reference(20, packageName);
    }

    private Symbol addConstantUtf8Reference(int tag, String value)
    {
        int hashCode = hash(tag, value);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == tag && entry.hashCode == hashCode && entry.value.equals(value))
                return entry;

        constantPool.put12(tag, addConstantUtf8(value));
        return put(new Entry(constantPoolCount++, tag, value, hashCode));
    }

    private void addConstantUtf8Reference(int index, int tag, String value)
    {
        add(new Entry(index, tag, value, hash(tag, value)));
    }

    transient Symbol addBootstrapMethod(Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        ByteVector bootstrapMethodsAttribute = bootstrapMethods;
        if(bootstrapMethodsAttribute == null)
            bootstrapMethodsAttribute = bootstrapMethods = new ByteVector();
        int numBootstrapArguments = bootstrapMethodArguments.length;
        int bootstrapMethodArgumentIndexes[] = new int[numBootstrapArguments];
        for(int i = 0; i < numBootstrapArguments; i++)
            bootstrapMethodArgumentIndexes[i] = addConstant(bootstrapMethodArguments[i]).index;

        int bootstrapMethodOffset = bootstrapMethodsAttribute.length;
        bootstrapMethodsAttribute.putShort(addConstantMethodHandle(bootstrapMethodHandle.getTag(), bootstrapMethodHandle.getOwner(), bootstrapMethodHandle.getName(), bootstrapMethodHandle.getDesc(), bootstrapMethodHandle.isInterface()).index);
        bootstrapMethodsAttribute.putShort(numBootstrapArguments);
        for(int i = 0; i < numBootstrapArguments; i++)
            bootstrapMethodsAttribute.putShort(bootstrapMethodArgumentIndexes[i]);

        int bootstrapMethodlength = bootstrapMethodsAttribute.length - bootstrapMethodOffset;
        int hashCode = bootstrapMethodHandle.hashCode();
        Object aobj[] = bootstrapMethodArguments;
        int j = aobj.length;
        for(int k = 0; k < j; k++)
        {
            Object bootstrapMethodArgument = aobj[k];
            hashCode ^= bootstrapMethodArgument.hashCode();
        }

        hashCode &= 0x7fffffff;
        return addBootstrapMethod(bootstrapMethodOffset, bootstrapMethodlength, hashCode);
    }

    private Symbol addBootstrapMethod(int offset, int length, int hashCode)
    {
        byte bootstrapMethodsData[] = bootstrapMethods.data;
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
        {
            if(entry.tag != 64 || entry.hashCode != hashCode)
                continue;
            int otherOffset = (int)entry.data;
            boolean isSameBootstrapMethod = true;
            int i = 0;
            do
            {
                if(i >= length)
                    break;
                if(bootstrapMethodsData[offset + i] != bootstrapMethodsData[otherOffset + i])
                {
                    isSameBootstrapMethod = false;
                    break;
                }
                i++;
            } while(true);
            if(isSameBootstrapMethod)
            {
                bootstrapMethods.length = offset;
                return entry;
            }
        }

        return put(new Entry(bootstrapMethodCount++, 64, offset, hashCode));
    }

    Symbol getType(int typeIndex)
    {
        return typeTable[typeIndex];
    }

    int addType(String value)
    {
        int hashCode = hash(128, value);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 128 && entry.hashCode == hashCode && entry.value.equals(value))
                return entry.index;

        return addTypeInternal(new Entry(typeCount, 128, value, hashCode));
    }

    int addUninitializedType(String value, int bytecodeOffset)
    {
        int hashCode = hash(129, value, bytecodeOffset);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 129 && entry.hashCode == hashCode && entry.data == (long)bytecodeOffset && entry.value.equals(value))
                return entry.index;

        return addTypeInternal(new Entry(typeCount, 129, value, bytecodeOffset, hashCode));
    }

    int addMergedType(int typeTableIndex1, int typeTableIndex2)
    {
        long data = typeTableIndex1 >= typeTableIndex2 ? (long)typeTableIndex2 | (long)typeTableIndex1 << 32 : (long)typeTableIndex1 | (long)typeTableIndex2 << 32;
        int hashCode = hash(130, typeTableIndex1 + typeTableIndex2);
        for(Entry entry = get(hashCode); entry != null; entry = entry.next)
            if(entry.tag == 130 && entry.hashCode == hashCode && entry.data == data)
                return entry.info;

        String type1 = typeTable[typeTableIndex1].value;
        String type2 = typeTable[typeTableIndex2].value;
        int commonSuperTypeIndex = addType(classWriter.getCommonSuperClass(type1, type2));
        put(new Entry(typeCount, 130, data, hashCode)).info = commonSuperTypeIndex;
        return commonSuperTypeIndex;
    }

    private int addTypeInternal(Entry entry)
    {
        if(typeTable == null)
            typeTable = new Entry[16];
        if(typeCount == typeTable.length)
        {
            Entry newTypeTable[] = new Entry[2 * typeTable.length];
            System.arraycopy(typeTable, 0, newTypeTable, 0, typeTable.length);
            typeTable = newTypeTable;
        }
        typeTable[typeCount++] = entry;
        return put(entry).index;
    }

    private static int hash(int tag, int value)
    {
        return 0x7fffffff & tag + value;
    }

    private static int hash(int tag, long value)
    {
        return 0x7fffffff & tag + (int)value + (int)(value >>> 32);
    }

    private static int hash(int tag, String value)
    {
        return 0x7fffffff & tag + value.hashCode();
    }

    private static int hash(int tag, String value1, int value2)
    {
        return 0x7fffffff & tag + value1.hashCode() + value2;
    }

    private static int hash(int tag, String value1, String value2)
    {
        return 0x7fffffff & tag + value1.hashCode() * value2.hashCode();
    }

    private static int hash(int tag, String value1, String value2, int value3)
    {
        return 0x7fffffff & tag + value1.hashCode() * value2.hashCode() * (value3 + 1);
    }

    private static int hash(int tag, String value1, String value2, String value3)
    {
        return 0x7fffffff & tag + value1.hashCode() * value2.hashCode() * value3.hashCode();
    }

    private static int hash(int tag, String value1, String value2, String value3, int value4)
    {
        return 0x7fffffff & tag + value1.hashCode() * value2.hashCode() * value3.hashCode() * value4;
    }

    final ClassWriter classWriter;
    private final ClassReader sourceClassReader;
    private int majorVersion;
    private String className;
    private int entryCount;
    private Entry entries[];
    private int constantPoolCount;
    private ByteVector constantPool;
    private int bootstrapMethodCount;
    private ByteVector bootstrapMethods;
    private int typeCount;
    private Entry typeTable[];
}
