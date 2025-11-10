// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSystem.java

package org.apache.commons.io;

import java.io.PrintStream;
import java.util.*;

public final class FileSystem extends Enum
{

    public static FileSystem[] values()
    {
        return (FileSystem[])$VALUES.clone();
    }

    public static FileSystem valueOf(String name)
    {
        return (FileSystem)Enum.valueOf(org/apache/commons/io/FileSystem, name);
    }

    public static FileSystem getCurrent()
    {
        if(IS_OS_LINUX)
            return LINUX;
        if(IS_OS_MAC)
            return MAC_OSX;
        if(IS_OS_WINDOWS)
            return WINDOWS;
        else
            return GENERIC;
    }

    private static boolean getOsMatchesName(String osNamePrefix)
    {
        return isOsNameMatch(OS_NAME, osNamePrefix);
    }

    private static String getSystemProperty(String property)
    {
        try
        {
            return System.getProperty(property);
        }
        catch(SecurityException ex)
        {
            System.err.println((new StringBuilder()).append("Caught a SecurityException reading the system property '").append(property).append("'; the SystemUtils property value will default to null.").toString());
        }
        return null;
    }

    private static boolean isOsNameMatch(String osName, String osNamePrefix)
    {
        if(osName == null)
            return false;
        else
            return osName.toUpperCase(Locale.ROOT).startsWith(osNamePrefix.toUpperCase(Locale.ROOT));
    }

    private FileSystem(String s, int i, boolean caseSensitive, boolean casePreserving, int maxFileLength, int maxPathLength, char illegalFileNameChars[], 
            String reservedFileNames[])
    {
        super(s, i);
        maxFileNameLength = maxFileLength;
        this.maxPathLength = maxPathLength;
        this.illegalFileNameChars = (char[])Objects.requireNonNull(illegalFileNameChars, "illegalFileNameChars");
        this.reservedFileNames = (String[])Objects.requireNonNull(reservedFileNames, "reservedFileNames");
        this.caseSensitive = caseSensitive;
        this.casePreserving = casePreserving;
    }

    public char[] getIllegalFileNameChars()
    {
        return (char[])illegalFileNameChars.clone();
    }

    public int getMaxFileNameLength()
    {
        return maxFileNameLength;
    }

    public int getMaxPathLength()
    {
        return maxPathLength;
    }

    public String[] getReservedFileNames()
    {
        return (String[])reservedFileNames.clone();
    }

    public boolean isCasePreserving()
    {
        return casePreserving;
    }

    public boolean isCaseSensitive()
    {
        return caseSensitive;
    }

    private boolean isIllegalFileNameChar(char c)
    {
        return Arrays.binarySearch(illegalFileNameChars, c) >= 0;
    }

    public boolean isLegalFileName(CharSequence candidate)
    {
        if(candidate == null || candidate.length() == 0 || candidate.length() > maxFileNameLength)
            return false;
        if(isReservedFileName(candidate))
            return false;
        for(int i = 0; i < candidate.length(); i++)
            if(isIllegalFileNameChar(candidate.charAt(i)))
                return false;

        return true;
    }

    public boolean isReservedFileName(CharSequence candidate)
    {
        return Arrays.binarySearch(reservedFileNames, candidate) >= 0;
    }

    public String toLegalFileName(String candidate, char replacement)
    {
        if(isIllegalFileNameChar(replacement))
            throw new IllegalArgumentException(String.format("The replacement character '%s' cannot be one of the %s illegal characters: %s", new Object[] {
                replacement != 0 ? Character.valueOf(replacement) : "\\0", name(), Arrays.toString(illegalFileNameChars)
            }));
        String truncated = candidate.length() <= maxFileNameLength ? candidate : candidate.substring(0, maxFileNameLength);
        boolean changed = false;
        char charArray[] = truncated.toCharArray();
        for(int i = 0; i < charArray.length; i++)
            if(isIllegalFileNameChar(charArray[i]))
            {
                charArray[i] = replacement;
                changed = true;
            }

        return changed ? String.valueOf(charArray) : truncated;
    }

    public static final FileSystem GENERIC;
    public static final FileSystem LINUX;
    public static final FileSystem MAC_OSX;
    public static final FileSystem WINDOWS;
    private static final boolean IS_OS_LINUX = getOsMatchesName("Linux");
    private static final boolean IS_OS_MAC = getOsMatchesName("Mac");
    private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
    private static final boolean IS_OS_WINDOWS = getOsMatchesName("Windows");
    private static final String OS_NAME = getSystemProperty("os.name");
    private final boolean casePreserving;
    private final boolean caseSensitive;
    private final char illegalFileNameChars[];
    private final int maxFileNameLength;
    private final int maxPathLength;
    private final String reservedFileNames[];
    private static final FileSystem $VALUES[];

    static 
    {
        GENERIC = new FileSystem("GENERIC", 0, false, false, 0x7fffffff, 0x7fffffff, new char[] {
            '\0'
        }, new String[0]);
        LINUX = new FileSystem("LINUX", 1, true, true, 255, 4096, new char[] {
            '\0', '/'
        }, new String[0]);
        MAC_OSX = new FileSystem("MAC_OSX", 2, true, true, 255, 1024, new char[] {
            '\0', '/', ':'
        }, new String[0]);
        WINDOWS = new FileSystem("WINDOWS", 3, false, true, 255, 32000, new char[] {
            '\0', '\001', '\002', '\003', '\004', '\005', '\006', '\007', '\b', '\t', 
            '\n', '\013', '\f', '\r', '\016', '\017', '\020', '\021', '\022', '\023', 
            '\024', '\025', '\026', '\027', '\030', '\031', '\032', '\033', '\034', '\035', 
            '\036', '\037', '"', '*', '/', ':', '<', '>', '?', '\\', 
            '|'
        }, new String[] {
            "AUX", "COM1", "COM2", "COM3", "COM4", "COM5", "COM6", "COM7", "COM8", "COM9", 
            "CON", "LPT1", "LPT2", "LPT3", "LPT4", "LPT5", "LPT6", "LPT7", "LPT8", "LPT9", 
            "NUL", "PRN"
        });
        $VALUES = (new FileSystem[] {
            GENERIC, LINUX, MAC_OSX, WINDOWS
        });
    }
}
