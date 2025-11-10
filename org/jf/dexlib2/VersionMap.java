// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VersionMap.java

package org.jf.dexlib2;


public class VersionMap
{

    public VersionMap()
    {
    }

    public static int mapDexVersionToApi(int dexVersion)
    {
        switch(dexVersion)
        {
        case 35: // '#'
            return 23;

        case 37: // '%'
            return 25;

        case 38: // '&'
            return 27;

        case 39: // '\''
            return 28;

        case 36: // '$'
        default:
            return -1;
        }
    }

    public static int mapApiToDexVersion(int api)
    {
        if(api <= 23)
            return 35;
        if(api <= 25)
            return 37;
        return api > 27 ? 39 : 38;
    }

    public static int mapArtVersionToApi(int artVersion)
    {
        if(artVersion >= 170)
            return 29;
        if(artVersion >= 138)
            return 28;
        if(artVersion >= 131)
            return 27;
        if(artVersion >= 124)
            return 26;
        if(artVersion >= 79)
            return 24;
        if(artVersion >= 64)
            return 23;
        if(artVersion >= 45)
            return 22;
        return artVersion < 39 ? 19 : 21;
    }

    public static int mapApiToArtVersion(int api)
    {
        if(api < 19)
            return -1;
        switch(api)
        {
        case 19: // '\023'
        case 20: // '\024'
            return 7;

        case 21: // '\025'
            return 39;

        case 22: // '\026'
            return 45;

        case 23: // '\027'
            return 64;

        case 24: // '\030'
        case 25: // '\031'
            return 79;

        case 26: // '\032'
            return 124;

        case 27: // '\033'
            return 131;

        case 28: // '\034'
            return 138;

        case 29: // '\035'
            return 170;
        }
        return 178;
    }

    public static final int NO_VERSION = -1;
}
