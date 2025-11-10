// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedDexFile.java

package org.jf.dexlib2.dexbacked;

import com.google.common.io.ByteStreams;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.raw.CallSiteIdItem;
import org.jf.dexlib2.dexbacked.raw.ClassDefItem;
import org.jf.dexlib2.dexbacked.raw.FieldIdItem;
import org.jf.dexlib2.dexbacked.raw.HeaderItem;
import org.jf.dexlib2.dexbacked.raw.HiddenApiClassDataItem;
import org.jf.dexlib2.dexbacked.raw.ItemType;
import org.jf.dexlib2.dexbacked.raw.MapItem;
import org.jf.dexlib2.dexbacked.raw.MethodHandleItem;
import org.jf.dexlib2.dexbacked.raw.MethodIdItem;
import org.jf.dexlib2.dexbacked.raw.ProtoIdItem;
import org.jf.dexlib2.dexbacked.raw.StringIdItem;
import org.jf.dexlib2.dexbacked.raw.TypeIdItem;
import org.jf.dexlib2.dexbacked.reference.DexBackedCallSiteReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedFieldReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodHandleReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodProtoReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedStringReference;
import org.jf.dexlib2.dexbacked.reference.DexBackedTypeReference;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.dexbacked.util.FixedSizeSet;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.util.DexUtil;
import org.jf.dexlib2.writer.DexWriter;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBuffer, DexBackedMethodImplementation, DexBackedMethod, DexBackedClassDef, 
//            DexReader

public class DexBackedDexFile
    implements DexFile
{
    public static abstract class IndexedSection extends AbstractList
    {

        public abstract int getOffset(int i);

        public IndexedSection()
        {
        }
    }

    public static abstract class OptionalIndexedSection extends IndexedSection
    {

        public abstract Object getOptional(int i);

        public OptionalIndexedSection()
        {
        }
    }

    public static class NotADexFile extends RuntimeException
    {

        public NotADexFile()
        {
        }

        public NotADexFile(Throwable cause)
        {
            super(cause);
        }

        public NotADexFile(String message)
        {
            super(message);
        }

        public NotADexFile(String message, Throwable cause)
        {
            super(message, cause);
        }
    }


    protected DexBackedDexFile(Opcodes opcodes, byte buf[], int offset, boolean verifyMagic)
    {
        dexBuffer = new DexBuffer(buf, offset);
        dataBuffer = new DexBuffer(buf, offset + getBaseDataOffset());
        int dexVersion = getVersion(buf, offset, verifyMagic);
        if(opcodes == null)
            this.opcodes = getDefaultOpcodes(dexVersion);
        else
            this.opcodes = opcodes;
        stringCount = dexBuffer.readSmallUint(56);
        stringStartOffset = dexBuffer.readSmallUint(60);
        typeCount = dexBuffer.readSmallUint(64);
        typeStartOffset = dexBuffer.readSmallUint(68);
        protoCount = dexBuffer.readSmallUint(72);
        protoStartOffset = dexBuffer.readSmallUint(76);
        fieldCount = dexBuffer.readSmallUint(80);
        fieldStartOffset = dexBuffer.readSmallUint(84);
        methodCount = dexBuffer.readSmallUint(88);
        methodStartOffset = dexBuffer.readSmallUint(92);
        classCount = dexBuffer.readSmallUint(96);
        classStartOffset = dexBuffer.readSmallUint(100);
        mapOffset = dexBuffer.readSmallUint(52);
        MapItem mapItem = getMapItemForSection(61440);
        if(mapItem != null)
            hiddenApiRestrictionsOffset = mapItem.getOffset();
        else
            hiddenApiRestrictionsOffset = 0;
    }

    protected DexBackedDexFile(Opcodes opcodes, DexBuffer dexBuffer, DexBuffer dataBuffer, int offset, boolean verifyMagic)
    {
        this.dexBuffer = dexBuffer;
        this.dataBuffer = dataBuffer;
        byte headerBuf[] = dexBuffer.readByteRange(offset, 112);
        int dexVersion = getVersion(headerBuf, offset, verifyMagic);
        if(opcodes == null)
            this.opcodes = getDefaultOpcodes(dexVersion);
        else
            this.opcodes = opcodes;
        stringCount = dexBuffer.readSmallUint(56);
        stringStartOffset = dexBuffer.readSmallUint(60);
        typeCount = dexBuffer.readSmallUint(64);
        typeStartOffset = dexBuffer.readSmallUint(68);
        protoCount = dexBuffer.readSmallUint(72);
        protoStartOffset = dexBuffer.readSmallUint(76);
        fieldCount = dexBuffer.readSmallUint(80);
        fieldStartOffset = dexBuffer.readSmallUint(84);
        methodCount = dexBuffer.readSmallUint(88);
        methodStartOffset = dexBuffer.readSmallUint(92);
        classCount = dexBuffer.readSmallUint(96);
        classStartOffset = dexBuffer.readSmallUint(100);
        mapOffset = dexBuffer.readSmallUint(52);
        MapItem mapItem = getMapItemForSection(61440);
        if(mapItem != null)
            hiddenApiRestrictionsOffset = mapItem.getOffset();
        else
            hiddenApiRestrictionsOffset = 0;
    }

    public int getBaseDataOffset()
    {
        return 0;
    }

    protected int getVersion(byte buf[], int offset, boolean verifyMagic)
    {
        if(verifyMagic)
            return DexUtil.verifyDexHeader(buf, offset);
        else
            return HeaderItem.getVersion(buf, offset);
    }

    protected Opcodes getDefaultOpcodes(int version)
    {
        return Opcodes.forDexVersion(version);
    }

    public DexBuffer getBuffer()
    {
        return dexBuffer;
    }

    public DexBuffer getDataBuffer()
    {
        return dataBuffer;
    }

    public DexBackedDexFile(Opcodes opcodes, DexBuffer buf)
    {
        this(opcodes, buf.buf, buf.baseOffset);
    }

    public DexBackedDexFile(Opcodes opcodes, byte buf[], int offset)
    {
        this(opcodes, buf, offset, false);
    }

    public DexBackedDexFile(Opcodes opcodes, byte buf[])
    {
        this(opcodes, buf, 0, true);
    }

    public static DexBackedDexFile fromInputStream(Opcodes opcodes, InputStream is)
        throws IOException
    {
        DexUtil.verifyDexHeader(is);
        byte buf[] = ByteStreams.toByteArray(is);
        return new DexBackedDexFile(opcodes, buf, 0, false);
    }

    public Opcodes getOpcodes()
    {
        return opcodes;
    }

    public boolean supportsOptimizedOpcodes()
    {
        return false;
    }

    public Set getClasses()
    {
        return new FixedSizeSet() {

            public DexBackedClassDef readItem(int index)
            {
                return (DexBackedClassDef)getClassSection().get(index);
            }

            public int size()
            {
                return classCount;
            }

            public volatile Object readItem(int i)
            {
                return readItem(i);
            }

            final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
        }
;
    }

    public List getStringReferences()
    {
        return new AbstractList() {

            public DexBackedStringReference get(int index)
            {
                if(index < 0 || index >= getStringSection().size())
                    throw new IndexOutOfBoundsException();
                else
                    return new DexBackedStringReference(DexBackedDexFile.this, index);
            }

            public int size()
            {
                return getStringSection().size();
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
        }
;
    }

    public List getTypeReferences()
    {
        return new AbstractList() {

            public DexBackedTypeReference get(int index)
            {
                if(index < 0 || index >= getTypeSection().size())
                    throw new IndexOutOfBoundsException();
                else
                    return new DexBackedTypeReference(DexBackedDexFile.this, index);
            }

            public int size()
            {
                return getTypeSection().size();
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
        }
;
    }

    public List getReferences(int referenceType)
    {
        switch(referenceType)
        {
        case 0: // '\0'
            return getStringReferences();

        case 1: // '\001'
            return getTypeReferences();

        case 3: // '\003'
            return getMethodSection();

        case 2: // '\002'
            return getFieldSection();
        }
        throw new IllegalArgumentException(String.format("Invalid reference type: %d", new Object[] {
            Integer.valueOf(referenceType)
        }));
    }

    public List getMapItems()
    {
        final int mapSize = dataBuffer.readSmallUint(mapOffset);
        return new FixedSizeList() {

            public MapItem readItem(int index)
            {
                int mapItemOffset = mapOffset + 4 + index * 12;
                return new MapItem(DexBackedDexFile.this, mapItemOffset);
            }

            public int size()
            {
                return mapSize;
            }

            public volatile Object readItem(int i)
            {
                return readItem(i);
            }

            final int val$mapSize;
            final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                mapSize = i;
                super();
            }
        }
;
    }

    public MapItem getMapItemForSection(int itemType)
    {
        for(Iterator iterator = getMapItems().iterator(); iterator.hasNext();)
        {
            MapItem mapItem = (MapItem)iterator.next();
            if(mapItem.getType() == itemType)
                return mapItem;
        }

        return null;
    }

    public OptionalIndexedSection getStringSection()
    {
        return stringSection;
    }

    public OptionalIndexedSection getTypeSection()
    {
        return typeSection;
    }

    public IndexedSection getFieldSection()
    {
        return fieldSection;
    }

    public IndexedSection getMethodSection()
    {
        return methodSection;
    }

    public IndexedSection getProtoSection()
    {
        return protoSection;
    }

    public IndexedSection getClassSection()
    {
        return classSection;
    }

    public IndexedSection getCallSiteSection()
    {
        return callSiteSection;
    }

    public IndexedSection getMethodHandleSection()
    {
        return methodHandleSection;
    }

    protected DexBackedMethodImplementation createMethodImplementation(DexBackedDexFile dexFile, DexBackedMethod method, int codeOffset)
    {
        return new DexBackedMethodImplementation(dexFile, method, codeOffset);
    }

    private int readHiddenApiRestrictionsOffset(int classIndex)
    {
        if(hiddenApiRestrictionsOffset == 0)
            return 0;
        int offset = dexBuffer.readInt(hiddenApiRestrictionsOffset + 4 + classIndex * 4);
        if(offset == 0)
            return 0;
        else
            return hiddenApiRestrictionsOffset + offset;
    }

    private final DexBuffer dexBuffer;
    private final DexBuffer dataBuffer;
    private final Opcodes opcodes;
    private final int stringCount;
    private final int stringStartOffset;
    private final int typeCount;
    private final int typeStartOffset;
    private final int protoCount;
    private final int protoStartOffset;
    private final int fieldCount;
    private final int fieldStartOffset;
    private final int methodCount;
    private final int methodStartOffset;
    private final int classCount;
    private final int classStartOffset;
    private final int mapOffset;
    private final int hiddenApiRestrictionsOffset;
    private OptionalIndexedSection stringSection = new OptionalIndexedSection() {

        public String get(int index)
        {
            int stringOffset = getOffset(index);
            int stringDataOffset = dexBuffer.readSmallUint(stringOffset);
            DexReader reader = dataBuffer.readerAt(stringDataOffset);
            int utf16Length = reader.readSmallUleb128();
            return reader.readString(utf16Length);
        }

        public int size()
        {
            return stringCount;
        }

        public String getOptional(int index)
        {
            if(index == -1)
                return null;
            else
                return get(index);
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid string index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return stringStartOffset + index * 4;
        }

        public volatile Object getOptional(int i)
        {
            return getOptional(i);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private OptionalIndexedSection typeSection = new OptionalIndexedSection() {

        public String get(int index)
        {
            int typeOffset = getOffset(index);
            int stringIndex = dexBuffer.readSmallUint(typeOffset);
            return (String)getStringSection().get(stringIndex);
        }

        public int size()
        {
            return typeCount;
        }

        public String getOptional(int index)
        {
            if(index == -1)
                return null;
            else
                return get(index);
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid type index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return typeStartOffset + index * 4;
        }

        public volatile Object getOptional(int i)
        {
            return getOptional(i);
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection fieldSection = new IndexedSection() {

        public DexBackedFieldReference get(int index)
        {
            return new DexBackedFieldReference(DexBackedDexFile.this, index);
        }

        public int size()
        {
            return fieldCount;
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid field index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return fieldStartOffset + index * 8;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection methodSection = new IndexedSection() {

        public DexBackedMethodReference get(int index)
        {
            return new DexBackedMethodReference(DexBackedDexFile.this, index);
        }

        public int size()
        {
            return methodCount;
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid method index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return methodStartOffset + index * 8;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection protoSection = new IndexedSection() {

        public DexBackedMethodProtoReference get(int index)
        {
            return new DexBackedMethodProtoReference(DexBackedDexFile.this, index);
        }

        public int size()
        {
            return protoCount;
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid proto index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return protoStartOffset + index * 12;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection classSection = new IndexedSection() {

        public DexBackedClassDef get(int index)
        {
            return new DexBackedClassDef(DexBackedDexFile.this, getOffset(index), readHiddenApiRestrictionsOffset(index));
        }

        public int size()
        {
            return classCount;
        }

        public int getOffset(int index)
        {
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid class index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return classStartOffset + index * 32;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection callSiteSection = new IndexedSection() {

        public DexBackedCallSiteReference get(int index)
        {
            return new DexBackedCallSiteReference(DexBackedDexFile.this, index);
        }

        public int size()
        {
            MapItem mapItem = getMapItemForSection(7);
            if(mapItem == null)
                return 0;
            else
                return mapItem.getItemCount();
        }

        public int getOffset(int index)
        {
            MapItem mapItem = getMapItemForSection(7);
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid callsite index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return mapItem.getOffset() + index * 4;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
    private IndexedSection methodHandleSection = new IndexedSection() {

        public DexBackedMethodHandleReference get(int index)
        {
            return new DexBackedMethodHandleReference(DexBackedDexFile.this, index);
        }

        public int size()
        {
            MapItem mapItem = getMapItemForSection(8);
            if(mapItem == null)
                return 0;
            else
                return mapItem.getItemCount();
        }

        public int getOffset(int index)
        {
            MapItem mapItem = getMapItemForSection(8);
            if(index < 0 || index >= size())
                throw new IndexOutOfBoundsException(String.format("Invalid method handle index %d, not in [0, %d)", new Object[] {
                    Integer.valueOf(index), Integer.valueOf(size())
                }));
            else
                return mapItem.getOffset() + index * 8;
        }

        public volatile Object get(int i)
        {
            return get(i);
        }

        final DexBackedDexFile this$0;

            
            {
                this.this$0 = DexBackedDexFile.this;
                super();
            }
    }
;
















}
