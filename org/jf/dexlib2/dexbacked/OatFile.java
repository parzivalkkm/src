// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OatFile.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.ImmutableList;
import com.google.common.io.ByteStreams;
import java.io.*;
import java.nio.charset.Charset;
import java.util.*;
import org.jf.dexlib2.DexFileFactory;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.dexbacked.raw.HeaderItem;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.MultiDexContainer;
import org.jf.dexlib2.util.DexUtil;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBuffer, CDexBackedDexFile, DexBackedDexFile

public class OatFile extends DexBuffer
    implements MultiDexContainer
{
    public static interface VdexProvider
    {

        public abstract byte[] getVdex();
    }

    public static class NotAnOatFileException extends RuntimeException
    {

        public NotAnOatFileException()
        {
        }
    }

    public static class InvalidOatFileException extends RuntimeException
    {

        public InvalidOatFileException(String message)
        {
            super(message);
        }
    }

    private class DexEntryIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return index < oatHeader.getDexFileCount();
        }

        public OatDexEntry next()
        {
            while(hasNext()) 
            {
                int filenameLength = readSmallUint(offset);
                offset += 4;
                String filename = new String(OatFile.this.buf, offset, filenameLength, Charset.forName("US-ASCII"));
                offset += filenameLength;
                offset += 4;
                int dexOffset = readSmallUint(offset);
                offset += 4;
                byte buf[];
                if(getOatVersion() >= 87 && vdexProvider != null && vdexProvider.getVdex() != null)
                {
                    buf = vdexProvider.getVdex();
                } else
                {
                    buf = OatFile.this.buf;
                    dexOffset += oatHeader.headerOffset;
                }
                if(getOatVersion() >= 75)
                    offset += 4;
                if(getOatVersion() >= 73)
                    offset += 4;
                if(getOatVersion() >= 131)
                    offset += 4;
                if(getOatVersion() >= 127)
                    offset += 4;
                if(getOatVersion() >= 135)
                    offset += 8;
                if(getOatVersion() < 75)
                {
                    int classCount = readSmallUint(dexOffset + 96);
                    offset += 4 * classCount;
                }
                index++;
                if(getOatVersion() < 138 || dexOffset != 0)
                    return new OatDexEntry(filename, buf, dexOffset);
            }
            return null;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        int index;
        int offset;
        final OatFile this$0;

        private DexEntryIterator()
        {
            this$0 = OatFile.this;
            super();
            index = 0;
            offset = oatHeader.getDexListStart();
        }

        DexEntryIterator(_cls1 x1)
        {
            this();
        }
    }

    private class OatDexEntry
        implements org.jf.dexlib2.iface.MultiDexContainer.DexEntry
    {

        public DexBackedDexFile getDexFile()
        {
            if(CDexBackedDexFile.isCdex(buf, dexOffset))
                return new OatCDexFile(buf, dexOffset);
            try
            {
                DexUtil.verifyDexHeader(buf, dexOffset);
            }
            catch(DexBackedDexFile.NotADexFile ex)
            {
                if(getOatVersion() >= 87)
                    throw new org.jf.dexlib2.DexFileFactory.DexFileNotFoundException(ex, "Could not locate the embedded dex file %s. Is the vdex file missing?", new Object[] {
                        entryName
                    });
                else
                    throw new org.jf.dexlib2.DexFileFactory.DexFileNotFoundException(ex, "The embedded dex file %s does not appear to be a valid dex file.", new Object[] {
                        entryName
                    });
            }
            return new OatDexFile(buf, dexOffset);
        }

        public String getEntryName()
        {
            return entryName;
        }

        public MultiDexContainer getContainer()
        {
            return OatFile.this;
        }

        public volatile DexFile getDexFile()
        {
            return getDexFile();
        }

        public final String entryName;
        public final byte buf[];
        public final int dexOffset;
        final OatFile this$0;

        public OatDexEntry(String entryName, byte buf[], int dexOffset)
        {
            this$0 = OatFile.this;
            super();
            this.entryName = entryName;
            this.buf = buf;
            this.dexOffset = dexOffset;
        }
    }

    private class StringTable
    {

        public String getString(int index)
        {
            if(index >= size)
                throw new InvalidOatFileException("String index is out of bounds");
            int start = offset + index;
            int end;
            for(end = start; buf[end] != 0;)
                if(++end >= offset + size)
                    throw new InvalidOatFileException("String extends past end of string table");

            return new String(buf, start, end - start, Charset.forName("US-ASCII"));
        }

        private final int offset;
        private final int size;
        final OatFile this$0;

        public StringTable(SectionHeader header)
        {
            this$0 = OatFile.this;
            super();
            offset = header.getOffset();
            size = header.getSize();
            if(offset + size > buf.length)
                throw new InvalidOatFileException("String table extends past end of file");
            else
                return;
        }
    }

    class SymbolTable
    {
        public class Symbol64 extends Symbol
        {

            public String getName()
            {
                return stringTable.getString(readSmallUint(offset));
            }

            public long getValue()
            {
                return readLong(offset + 8);
            }

            public int getSize()
            {
                return readLongAsSmallUint(offset + 16);
            }

            public int getSectionIndex()
            {
                return readUshort(offset + 6);
            }

            final SymbolTable this$1;

            public Symbol64(int offset)
            {
                this.this$1 = SymbolTable.this;
                super(offset);
            }
        }

        public class Symbol32 extends Symbol
        {

            public String getName()
            {
                return stringTable.getString(readSmallUint(offset));
            }

            public long getValue()
            {
                return (long)readSmallUint(offset + 4);
            }

            public int getSize()
            {
                return readSmallUint(offset + 8);
            }

            public int getSectionIndex()
            {
                return readUshort(offset + 14);
            }

            final SymbolTable this$1;

            public Symbol32(int offset)
            {
                this.this$1 = SymbolTable.this;
                super(offset);
            }
        }


        public List getSymbols()
        {
            return new AbstractList() {

                public Symbol get(int index)
                {
                    if(index < 0 || index >= entryCount)
                        throw new IndexOutOfBoundsException();
                    if(is64bit)
                        return new Symbol64(offset + index * entrySize);
                    else
                        return new Symbol32(offset + index * entrySize);
                }

                public int size()
                {
                    return entryCount;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final SymbolTable this$1;

                
                {
                    this.this$1 = SymbolTable.this;
                    super();
                }
            }
;
        }

        private final StringTable stringTable;
        private final int offset;
        private final int entryCount;
        private final int entrySize;
        final OatFile this$0;





        public SymbolTable(SectionHeader header)
        {
            this.this$0 = OatFile.this;
            super();
            try
            {
                stringTable = new StringTable((SectionHeader)getSections().get(header.getLink()));
            }
            catch(IndexOutOfBoundsException ex)
            {
                throw new InvalidOatFileException("String table section index is invalid");
            }
            offset = header.getOffset();
            entrySize = header.getEntrySize();
            entryCount = header.getSize() / entrySize;
            if(offset + entryCount * entrySize > buf.length)
                throw new InvalidOatFileException("Symbol table extends past end of file");
            else
                return;
        }
    }

    private class SectionHeader64Bit extends SectionHeader
    {

        public long getAddress()
        {
            return readLong(offset + 16);
        }

        public int getOffset()
        {
            return readLongAsSmallUint(offset + 24);
        }

        public int getSize()
        {
            return readLongAsSmallUint(offset + 32);
        }

        public int getLink()
        {
            return readSmallUint(offset + 40);
        }

        public int getEntrySize()
        {
            return readLongAsSmallUint(offset + 56);
        }

        final OatFile this$0;

        public SectionHeader64Bit(int offset)
        {
            this$0 = OatFile.this;
            super(offset);
        }
    }

    private class SectionHeader32Bit extends SectionHeader
    {

        public long getAddress()
        {
            return (long)readInt(offset + 12) & 0xffffffffL;
        }

        public int getOffset()
        {
            return readSmallUint(offset + 16);
        }

        public int getSize()
        {
            return readSmallUint(offset + 20);
        }

        public int getLink()
        {
            return readSmallUint(offset + 24);
        }

        public int getEntrySize()
        {
            return readSmallUint(offset + 36);
        }

        final OatFile this$0;

        public SectionHeader32Bit(int offset)
        {
            this$0 = OatFile.this;
            super(offset);
        }
    }

    private abstract class SectionHeader
    {

        public String getName()
        {
            return getSectionNameStringTable().getString(readSmallUint(offset));
        }

        public int getType()
        {
            return readInt(offset + 4);
        }

        public abstract long getAddress();

        public abstract int getOffset();

        public abstract int getSize();

        public abstract int getLink();

        public abstract int getEntrySize();

        protected final int offset;
        public static final int TYPE_DYNAMIC_SYMBOL_TABLE = 11;
        final OatFile this$0;

        public SectionHeader(int offset)
        {
            this$0 = OatFile.this;
            super();
            this.offset = offset;
        }
    }

    private class OatHeader
    {

        public boolean isValid()
        {
            for(int i = 0; i < OatFile.OAT_MAGIC.length; i++)
                if(buf[headerOffset + i] != OatFile.OAT_MAGIC[i])
                    return false;

            for(int i = 4; i < 7; i++)
                if(buf[headerOffset + i] < 48 || buf[headerOffset + i] > 57)
                    return false;

            return buf[headerOffset + 7] == 0;
        }

        public int getVersion()
        {
            return Integer.valueOf(new String(buf, headerOffset + 4, 3)).intValue();
        }

        public int getDexFileCount()
        {
            return readSmallUint(headerOffset + 20);
        }

        public int getKeyValueStoreSize()
        {
            if(getVersion() < 56)
            {
                throw new IllegalStateException("Unsupported oat version");
            } else
            {
                int fieldOffset = keyValueStoreOffset - 4;
                return readSmallUint(headerOffset + fieldOffset);
            }
        }

        public int getHeaderSize()
        {
            if(getVersion() < 56)
                throw new IllegalStateException("Unsupported oat version");
            else
                return keyValueStoreOffset + getKeyValueStoreSize();
        }

        public String getKeyValue(String key)
        {
            int size = getKeyValueStoreSize();
            int offset = headerOffset + keyValueStoreOffset;
            for(int endOffset = offset + size; offset < endOffset; offset++)
            {
                int keyStartOffset = offset;
                for(; offset < endOffset && buf[offset] != 0; offset++);
                if(offset >= endOffset)
                    throw new InvalidOatFileException("Oat file contains truncated key value store");
                int keyEndOffset = offset;
                String k = new String(buf, keyStartOffset, keyEndOffset - keyStartOffset);
                if(k.equals(key))
                {
                    int valueStartOffset = ++offset;
                    for(; offset < endOffset && buf[offset] != 0; offset++);
                    if(offset >= endOffset)
                    {
                        throw new InvalidOatFileException("Oat file contains truncated key value store");
                    } else
                    {
                        int valueEndOffset = offset;
                        return new String(buf, valueStartOffset, valueEndOffset - valueStartOffset);
                    }
                }
            }

            return null;
        }

        public int getDexListStart()
        {
            if(getVersion() >= 127)
                return headerOffset + readSmallUint(headerOffset + 24);
            else
                return headerOffset + getHeaderSize();
        }

        private final int headerOffset;
        private final int keyValueStoreOffset;
        final OatFile this$0;


        public OatHeader(int offset)
        {
            this$0 = OatFile.this;
            super();
            headerOffset = offset;
            if(getVersion() >= 170)
                keyValueStoreOffset = 56;
            else
            if(getVersion() >= 166)
                keyValueStoreOffset = 64;
            else
            if(getVersion() >= 162)
                keyValueStoreOffset = 68;
            else
            if(getVersion() >= 127)
                keyValueStoreOffset = 76;
            else
                keyValueStoreOffset = 72;
        }
    }

    public class OatCDexFile extends CDexBackedDexFile
    {

        public boolean supportsOptimizedOpcodes()
        {
            return true;
        }

        final OatFile this$0;

        public OatCDexFile(byte buf[], int offset)
        {
            this.this$0 = OatFile.this;
            super(opcodes, buf, offset);
        }
    }

    public class OatDexFile extends DexBackedDexFile
    {

        public boolean supportsOptimizedOpcodes()
        {
            return true;
        }

        final OatFile this$0;

        public OatDexFile(byte buf[], int offset)
        {
            this.this$0 = OatFile.this;
            super(opcodes, buf, offset);
        }
    }


    public OatFile(byte buf[])
    {
        this(buf, null);
    }

    public OatFile(byte buf[], VdexProvider vdexProvider)
    {
        super(buf);
        if(buf.length < 52)
            throw new NotAnOatFileException();
        verifyMagic(buf);
        if(buf[4] == 1)
            is64bit = false;
        else
        if(buf[4] == 2)
            is64bit = true;
        else
            throw new InvalidOatFileException(String.format("Invalid word-size value: %x", new Object[] {
                Byte.valueOf(buf[5])
            }));
        OatHeader oatHeader = null;
        SymbolTable symbolTable = getSymbolTable();
        Iterator iterator = symbolTable.getSymbols().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SymbolTable.Symbol symbol = (SymbolTable.Symbol)iterator.next();
            if(!symbol.getName().equals("oatdata"))
                continue;
            oatHeader = new OatHeader(symbol.getFileOffset());
            break;
        } while(true);
        if(oatHeader == null)
            throw new InvalidOatFileException("Oat file has no oatdata symbol");
        this.oatHeader = oatHeader;
        if(!oatHeader.isValid())
        {
            throw new InvalidOatFileException("Invalid oat magic value");
        } else
        {
            opcodes = Opcodes.forArtVersion(oatHeader.getVersion());
            this.vdexProvider = vdexProvider;
            return;
        }
    }

    private static void verifyMagic(byte buf[])
    {
        for(int i = 0; i < ELF_MAGIC.length; i++)
            if(buf[i] != ELF_MAGIC[i])
                throw new NotAnOatFileException();

    }

    public static OatFile fromInputStream(InputStream is)
        throws IOException
    {
        return fromInputStream(is, null);
    }

    public static OatFile fromInputStream(InputStream is, VdexProvider vdexProvider)
        throws IOException
    {
        byte partialHeader[];
        if(!is.markSupported())
            throw new IllegalArgumentException("InputStream must support mark");
        is.mark(4);
        partialHeader = new byte[4];
        try
        {
            ByteStreams.readFully(is, partialHeader);
        }
        catch(EOFException ex)
        {
            throw new NotAnOatFileException();
        }
        is.reset();
        break MISSING_BLOCK_LABEL_56;
        Exception exception;
        exception;
        is.reset();
        throw exception;
        verifyMagic(partialHeader);
        is.reset();
        byte buf[] = ByteStreams.toByteArray(is);
        return new OatFile(buf, vdexProvider);
    }

    public int getOatVersion()
    {
        return oatHeader.getVersion();
    }

    public int isSupportedVersion()
    {
        int version = getOatVersion();
        if(version < 56)
            return 0;
        return version > 178 ? 2 : 1;
    }

    public List getBootClassPath()
    {
        if(getOatVersion() < 75)
            return ImmutableList.of();
        String bcp = oatHeader.getKeyValue("bootclasspath");
        if(bcp == null)
            return ImmutableList.of();
        else
            return Arrays.asList(bcp.split(":"));
    }

    public List getDexFiles()
    {
        return new  Object()     /* anonymous class not found */
    class _anm1 {}

;
    }

    public List getDexEntryNames()
        throws IOException
    {
        return new  Object()     /* anonymous class not found */
    class _anm2 {}

;
    }

    public OatDexEntry getEntry(String entryName)
        throws IOException
    {
        for(DexEntryIterator iterator = new DexEntryIterator(null); iterator.hasNext();)
        {
            OatDexEntry entry = iterator.next();
            if(entry != null && entry.getEntryName().equals(entryName))
                return entry;
        }

        return null;
    }

    private List getSections()
    {
        final int offset;
        final int entrySize;
        final int entryCount;
        if(is64bit)
        {
            offset = readLongAsSmallUint(40);
            entrySize = readUshort(58);
            entryCount = readUshort(60);
        } else
        {
            offset = readSmallUint(32);
            entrySize = readUshort(46);
            entryCount = readUshort(48);
        }
        if(offset + entrySize * entryCount > buf.length)
            throw new InvalidOatFileException("The ELF section headers extend past the end of the file");
        else
            return new AbstractList() {

                public SectionHeader get(int index)
                {
                    if(index < 0 || index >= entryCount)
                        throw new IndexOutOfBoundsException();
                    if(is64bit)
                        return new SectionHeader64Bit(offset + index * entrySize);
                    else
                        return new SectionHeader32Bit(offset + index * entrySize);
                }

                public int size()
                {
                    return entryCount;
                }

                public volatile Object get(int i)
                {
                    return get(i);
                }

                final int val$entryCount;
                final int val$offset;
                final int val$entrySize;
                final OatFile this$0;

            
            {
                this.this$0 = OatFile.this;
                entryCount = i;
                offset = j;
                entrySize = k;
                super();
            }
            }
;
    }

    private SymbolTable getSymbolTable()
    {
        for(Iterator iterator = getSections().iterator(); iterator.hasNext();)
        {
            SectionHeader header = (SectionHeader)iterator.next();
            if(header.getType() == 11)
                return new SymbolTable(header);
        }

        throw new InvalidOatFileException("Oat file has no symbol table");
    }

    private StringTable getSectionNameStringTable()
    {
        int index = readUshort(50);
        if(index == 0)
            throw new InvalidOatFileException("There is no section name string table");
        try
        {
            return new StringTable((SectionHeader)getSections().get(index));
        }
        catch(IndexOutOfBoundsException ex)
        {
            throw new InvalidOatFileException("The section index for the section name string table is invalid");
        }
    }

    public volatile org.jf.dexlib2.iface.MultiDexContainer.DexEntry getEntry(String s)
        throws IOException
    {
        return getEntry(s);
    }

    private static final byte ELF_MAGIC[] = {
        127, 69, 76, 70
    };
    private static final byte OAT_MAGIC[] = {
        111, 97, 116, 10
    };
    private static final int MIN_ELF_HEADER_SIZE = 52;
    private static final int MIN_OAT_VERSION = 56;
    private static final int MAX_OAT_VERSION = 178;
    public static final int UNSUPPORTED = 0;
    public static final int SUPPORTED = 1;
    public static final int UNKNOWN = 2;
    private final boolean is64bit;
    private final OatHeader oatHeader;
    private final Opcodes opcodes;
    private final VdexProvider vdexProvider;








}
