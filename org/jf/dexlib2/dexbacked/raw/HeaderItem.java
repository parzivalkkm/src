// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeaderItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.VersionMap;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;
import org.jf.util.StringUtils;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, CdexHeaderItem

public class HeaderItem
{

    public HeaderItem(DexBackedDexFile dexFile)
    {
        this.dexFile = dexFile;
    }

    public int getChecksum()
    {
        return dexFile.getBuffer().readSmallUint(8);
    }

    public byte[] getSignature()
    {
        return dexFile.getBuffer().readByteRange(12, 20);
    }

    public int getMapOffset()
    {
        return dexFile.getBuffer().readSmallUint(52);
    }

    public int getHeaderSize()
    {
        return dexFile.getBuffer().readSmallUint(36);
    }

    public int getStringCount()
    {
        return dexFile.getBuffer().readSmallUint(56);
    }

    public int getStringOffset()
    {
        return dexFile.getBuffer().readSmallUint(60);
    }

    public int getTypeCount()
    {
        return dexFile.getBuffer().readSmallUint(64);
    }

    public int getTypeOffset()
    {
        return dexFile.getBuffer().readSmallUint(68);
    }

    public int getProtoCount()
    {
        return dexFile.getBuffer().readSmallUint(72);
    }

    public int getProtoOffset()
    {
        return dexFile.getBuffer().readSmallUint(76);
    }

    public int getFieldCount()
    {
        return dexFile.getBuffer().readSmallUint(80);
    }

    public int getFieldOffset()
    {
        return dexFile.getBuffer().readSmallUint(84);
    }

    public int getMethodCount()
    {
        return dexFile.getBuffer().readSmallUint(88);
    }

    public int getMethodOffset()
    {
        return dexFile.getBuffer().readSmallUint(92);
    }

    public int getClassCount()
    {
        return dexFile.getBuffer().readSmallUint(96);
    }

    public int getClassOffset()
    {
        return dexFile.getBuffer().readSmallUint(100);
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "header_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int startOffset = out.getCursor();
                StringBuilder magicBuilder = new StringBuilder();
                for(int i = 0; i < 8; i++)
                    magicBuilder.append((char)dexFile.getBuffer().readUbyte(startOffset + i));

                out.annotate(8, "magic: %s", new Object[] {
                    StringUtils.escapeString(magicBuilder.toString())
                });
                out.annotate(4, "checksum", new Object[0]);
                out.annotate(20, "signature", new Object[0]);
                out.annotate(4, "file_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                int headerSize = dexFile.getBuffer().readInt(out.getCursor());
                out.annotate(4, "header_size: %d", new Object[] {
                    Integer.valueOf(headerSize)
                });
                int endianTag = dexFile.getBuffer().readInt(out.getCursor());
                out.annotate(4, "endian_tag: 0x%x (%s)", new Object[] {
                    Integer.valueOf(endianTag), HeaderItem.getEndianText(endianTag)
                });
                out.annotate(4, "link_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "link_offset: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "map_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "string_ids_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "string_ids_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "type_ids_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "type_ids_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "proto_ids_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "proto_ids_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "field_ids_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "field_ids_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "method_ids_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "method_ids_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "class_defs_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "class_defs_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "data_size: %d", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                out.annotate(4, "data_off: 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getBuffer().readInt(out.getCursor()))
                });
                if(annotator.dexFile instanceof CDexBackedDexFile)
                    CdexHeaderItem.annotateCdexHeaderFields(out, dexFile.getBuffer());
                if(headerSize > 112)
                    out.annotateTo(headerSize, "header padding", new Object[0]);
            }

        }
;
    }

    private static String getEndianText(int endianTag)
    {
        if(endianTag == 0x12345678)
            return "Little Endian";
        if(endianTag == 0x78563412)
            return "Big Endian";
        else
            return "Invalid";
    }

    public static byte[] getMagicForApi(int api)
    {
        return getMagicForDexVersion(VersionMap.mapApiToDexVersion(api));
    }

    public static byte[] getMagicForDexVersion(int dexVersion)
    {
        byte magic[] = (byte[])MAGIC_VALUE.clone();
        if(dexVersion < 0 || dexVersion > 999)
            throw new IllegalArgumentException("dexVersion must be within [0, 999]");
        for(int i = 6; i >= 4; i--)
        {
            int digit = dexVersion % 10;
            magic[i] = (byte)(48 + digit);
            dexVersion /= 10;
        }

        return magic;
    }

    public static boolean verifyMagic(byte buf[], int offset)
    {
        if(buf.length - offset < 8)
            return false;
        for(int i = 0; i < 4; i++)
            if(buf[offset + i] != MAGIC_VALUE[i])
                return false;

        for(int i = 4; i < 7; i++)
            if(buf[offset + i] < 48 || buf[offset + i] > 57)
                return false;

        return buf[offset + 7] == MAGIC_VALUE[7];
    }

    public static int getVersion(byte buf[], int offset)
    {
        if(!verifyMagic(buf, offset))
            return -1;
        else
            return getVersionUnchecked(buf, offset);
    }

    private static int getVersionUnchecked(byte buf[], int offset)
    {
        int version = (buf[offset + 4] - 48) * 100;
        version += (buf[offset + 5] - 48) * 10;
        version += buf[offset + 6] - 48;
        return version;
    }

    public static boolean isSupportedDexVersion(int version)
    {
        return VersionMap.mapDexVersionToApi(version) != -1;
    }

    public static int getEndian(byte buf[], int offset)
    {
        DexBuffer bdb = new DexBuffer(buf);
        return bdb.readInt(offset + 40);
    }

    public static final int ITEM_SIZE = 112;
    private static final byte MAGIC_VALUE[] = {
        100, 101, 120, 10, 0, 0, 0, 0
    };
    public static final int LITTLE_ENDIAN_TAG = 0x12345678;
    public static final int BIG_ENDIAN_TAG = 0x78563412;
    public static final int CHECKSUM_OFFSET = 8;
    public static final int CHECKSUM_DATA_START_OFFSET = 12;
    public static final int SIGNATURE_OFFSET = 12;
    public static final int SIGNATURE_SIZE = 20;
    public static final int SIGNATURE_DATA_START_OFFSET = 32;
    public static final int FILE_SIZE_OFFSET = 32;
    public static final int HEADER_SIZE_OFFSET = 36;
    public static final int ENDIAN_TAG_OFFSET = 40;
    public static final int MAP_OFFSET = 52;
    public static final int STRING_COUNT_OFFSET = 56;
    public static final int STRING_START_OFFSET = 60;
    public static final int TYPE_COUNT_OFFSET = 64;
    public static final int TYPE_START_OFFSET = 68;
    public static final int PROTO_COUNT_OFFSET = 72;
    public static final int PROTO_START_OFFSET = 76;
    public static final int FIELD_COUNT_OFFSET = 80;
    public static final int FIELD_START_OFFSET = 84;
    public static final int METHOD_COUNT_OFFSET = 88;
    public static final int METHOD_START_OFFSET = 92;
    public static final int CLASS_COUNT_OFFSET = 96;
    public static final int CLASS_START_OFFSET = 100;
    public static final int DATA_SIZE_OFFSET = 104;
    public static final int DATA_START_OFFSET = 108;
    private DexBackedDexFile dexFile;


}
