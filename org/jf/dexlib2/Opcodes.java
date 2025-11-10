// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Opcodes.java

package org.jf.dexlib2;

import com.google.common.collect.Maps;
import com.google.common.collect.RangeMap;
import java.util.EnumMap;
import java.util.HashMap;

// Referenced classes of package org.jf.dexlib2:
//            VersionMap, Opcode, Format

public class Opcodes
{

    public static Opcodes forApi(int api)
    {
        return new Opcodes(api, -1);
    }

    public static Opcodes forArtVersion(int artVersion)
    {
        return new Opcodes(-1, artVersion);
    }

    public static Opcodes forDexVersion(int dexVersion)
    {
        int api = VersionMap.mapDexVersionToApi(dexVersion);
        if(api == -1)
            throw new RuntimeException((new StringBuilder()).append("Unsupported dex version ").append(dexVersion).toString());
        else
            return new Opcodes(api, -1);
    }

    public static Opcodes getDefault()
    {
        return forApi(20);
    }

    private Opcodes(int api, int artVersion)
    {
        if(api >= 21)
        {
            this.api = api;
            this.artVersion = VersionMap.mapApiToArtVersion(api);
        } else
        if(artVersion >= 0 && artVersion < 39)
        {
            this.api = VersionMap.mapArtVersionToApi(artVersion);
            this.artVersion = artVersion;
        } else
        {
            this.api = api;
            this.artVersion = artVersion;
        }
        int version;
        if(isArt())
            version = this.artVersion;
        else
            version = this.api;
        Opcode aopcode[] = Opcode.values();
        int i = aopcode.length;
        for(int j = 0; j < i; j++)
        {
            Opcode opcode = aopcode[j];
            RangeMap versionToValueMap;
            if(isArt())
                versionToValueMap = opcode.artVersionToValueMap;
            else
                versionToValueMap = opcode.apiToValueMap;
            Short opcodeValue = (Short)versionToValueMap.get(Integer.valueOf(version));
            if(opcodeValue == null)
                continue;
            if(!opcode.format.isPayloadFormat)
                opcodesByValue[opcodeValue.shortValue()] = opcode;
            opcodeValues.put(opcode, opcodeValue);
            opcodesByName.put(opcode.name.toLowerCase(), opcode);
        }

    }

    public Opcode getOpcodeByName(String opcodeName)
    {
        return (Opcode)opcodesByName.get(opcodeName.toLowerCase());
    }

    public Opcode getOpcodeByValue(int opcodeValue)
    {
        switch(opcodeValue)
        {
        case 256: 
            return Opcode.PACKED_SWITCH_PAYLOAD;

        case 512: 
            return Opcode.SPARSE_SWITCH_PAYLOAD;

        case 768: 
            return Opcode.ARRAY_PAYLOAD;
        }
        if(opcodeValue >= 0 && opcodeValue < opcodesByValue.length)
            return opcodesByValue[opcodeValue];
        else
            return null;
    }

    public Short getOpcodeValue(Opcode opcode)
    {
        return (Short)opcodeValues.get(opcode);
    }

    public boolean isArt()
    {
        return artVersion != -1;
    }

    public final int api;
    public final int artVersion;
    private final Opcode opcodesByValue[] = new Opcode[256];
    private final EnumMap opcodeValues = new EnumMap(org/jf/dexlib2/Opcode);
    private final HashMap opcodesByName = Maps.newHashMap();
}
