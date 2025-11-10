// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessFlags.java

package org.jf.dexlib2;

import java.util.HashMap;

public final class AccessFlags extends Enum
{

    public static AccessFlags[] values()
    {
        return (AccessFlags[])$VALUES.clone();
    }

    public static AccessFlags valueOf(String name)
    {
        return (AccessFlags)Enum.valueOf(org/jf/dexlib2/AccessFlags, name);
    }

    private AccessFlags(String s, int i, int value, String accessFlagName, boolean validForClass, boolean validForMethod, boolean validForField)
    {
        super(s, i);
        this.value = value;
        this.accessFlagName = accessFlagName;
        this.validForClass = validForClass;
        this.validForMethod = validForMethod;
        this.validForField = validForField;
    }

    public boolean isSet(int accessFlags)
    {
        return (value & accessFlags) != 0;
    }

    public static AccessFlags[] getAccessFlagsForClass(int accessFlagValue)
    {
        int size = 0;
        AccessFlags accessFlags[] = allFlags;
        int accessFlagsPosition = accessFlags.length;
        for(int i = 0; i < accessFlagsPosition; i++)
        {
            AccessFlags accessFlag = accessFlags[i];
            if(accessFlag.validForClass && (accessFlagValue & accessFlag.value) != 0)
                size++;
        }

        accessFlags = new AccessFlags[size];
        accessFlagsPosition = 0;
        AccessFlags aaccessflags[] = allFlags;
        int j = aaccessflags.length;
        for(int k = 0; k < j; k++)
        {
            AccessFlags accessFlag = aaccessflags[k];
            if(accessFlag.validForClass && (accessFlagValue & accessFlag.value) != 0)
                accessFlags[accessFlagsPosition++] = accessFlag;
        }

        return accessFlags;
    }

    private static String formatAccessFlags(AccessFlags accessFlags[])
    {
        int size = 0;
        AccessFlags aaccessflags[] = accessFlags;
        int i = aaccessflags.length;
        for(int j = 0; j < i; j++)
        {
            AccessFlags accessFlag = aaccessflags[j];
            size += accessFlag.toString().length() + 1;
        }

        StringBuilder sb = new StringBuilder(size);
        AccessFlags aaccessflags1[] = accessFlags;
        int k = aaccessflags1.length;
        for(int l = 0; l < k; l++)
        {
            AccessFlags accessFlag = aaccessflags1[l];
            sb.append(accessFlag.toString());
            sb.append(" ");
        }

        if(accessFlags.length > 0)
            sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }

    public static String formatAccessFlagsForClass(int accessFlagValue)
    {
        return formatAccessFlags(getAccessFlagsForClass(accessFlagValue));
    }

    public static AccessFlags[] getAccessFlagsForMethod(int accessFlagValue)
    {
        int size = 0;
        AccessFlags accessFlags[] = allFlags;
        int accessFlagsPosition = accessFlags.length;
        for(int i = 0; i < accessFlagsPosition; i++)
        {
            AccessFlags accessFlag = accessFlags[i];
            if(accessFlag.validForMethod && (accessFlagValue & accessFlag.value) != 0)
                size++;
        }

        accessFlags = new AccessFlags[size];
        accessFlagsPosition = 0;
        AccessFlags aaccessflags[] = allFlags;
        int j = aaccessflags.length;
        for(int k = 0; k < j; k++)
        {
            AccessFlags accessFlag = aaccessflags[k];
            if(accessFlag.validForMethod && (accessFlagValue & accessFlag.value) != 0)
                accessFlags[accessFlagsPosition++] = accessFlag;
        }

        return accessFlags;
    }

    public static String formatAccessFlagsForMethod(int accessFlagValue)
    {
        return formatAccessFlags(getAccessFlagsForMethod(accessFlagValue));
    }

    public static AccessFlags[] getAccessFlagsForField(int accessFlagValue)
    {
        int size = 0;
        AccessFlags accessFlags[] = allFlags;
        int accessFlagsPosition = accessFlags.length;
        for(int i = 0; i < accessFlagsPosition; i++)
        {
            AccessFlags accessFlag = accessFlags[i];
            if(accessFlag.validForField && (accessFlagValue & accessFlag.value) != 0)
                size++;
        }

        accessFlags = new AccessFlags[size];
        accessFlagsPosition = 0;
        AccessFlags aaccessflags[] = allFlags;
        int j = aaccessflags.length;
        for(int k = 0; k < j; k++)
        {
            AccessFlags accessFlag = aaccessflags[k];
            if(accessFlag.validForField && (accessFlagValue & accessFlag.value) != 0)
                accessFlags[accessFlagsPosition++] = accessFlag;
        }

        return accessFlags;
    }

    public static String formatAccessFlagsForField(int accessFlagValue)
    {
        return formatAccessFlags(getAccessFlagsForField(accessFlagValue));
    }

    public static AccessFlags getAccessFlag(String accessFlag)
    {
        return (AccessFlags)accessFlagsByName.get(accessFlag);
    }

    public int getValue()
    {
        return value;
    }

    public String toString()
    {
        return accessFlagName;
    }

    public static final AccessFlags PUBLIC;
    public static final AccessFlags PRIVATE;
    public static final AccessFlags PROTECTED;
    public static final AccessFlags STATIC;
    public static final AccessFlags FINAL;
    public static final AccessFlags SYNCHRONIZED;
    public static final AccessFlags VOLATILE;
    public static final AccessFlags BRIDGE;
    public static final AccessFlags TRANSIENT;
    public static final AccessFlags VARARGS;
    public static final AccessFlags NATIVE;
    public static final AccessFlags INTERFACE;
    public static final AccessFlags ABSTRACT;
    public static final AccessFlags STRICTFP;
    public static final AccessFlags SYNTHETIC;
    public static final AccessFlags ANNOTATION;
    public static final AccessFlags ENUM;
    public static final AccessFlags CONSTRUCTOR;
    public static final AccessFlags DECLARED_SYNCHRONIZED;
    private int value;
    private String accessFlagName;
    private boolean validForClass;
    private boolean validForMethod;
    private boolean validForField;
    private static final AccessFlags allFlags[];
    private static HashMap accessFlagsByName;
    private static final AccessFlags $VALUES[];

    static 
    {
        PUBLIC = new AccessFlags("PUBLIC", 0, 1, "public", true, true, true);
        PRIVATE = new AccessFlags("PRIVATE", 1, 2, "private", true, true, true);
        PROTECTED = new AccessFlags("PROTECTED", 2, 4, "protected", true, true, true);
        STATIC = new AccessFlags("STATIC", 3, 8, "static", true, true, true);
        FINAL = new AccessFlags("FINAL", 4, 16, "final", true, true, true);
        SYNCHRONIZED = new AccessFlags("SYNCHRONIZED", 5, 32, "synchronized", false, true, false);
        VOLATILE = new AccessFlags("VOLATILE", 6, 64, "volatile", false, false, true);
        BRIDGE = new AccessFlags("BRIDGE", 7, 64, "bridge", false, true, false);
        TRANSIENT = new AccessFlags("TRANSIENT", 8, 128, "transient", false, false, true);
        VARARGS = new AccessFlags("VARARGS", 9, 128, "varargs", false, true, false);
        NATIVE = new AccessFlags("NATIVE", 10, 256, "native", false, true, false);
        INTERFACE = new AccessFlags("INTERFACE", 11, 512, "interface", true, false, false);
        ABSTRACT = new AccessFlags("ABSTRACT", 12, 1024, "abstract", true, true, false);
        STRICTFP = new AccessFlags("STRICTFP", 13, 2048, "strictfp", false, true, false);
        SYNTHETIC = new AccessFlags("SYNTHETIC", 14, 4096, "synthetic", true, true, true);
        ANNOTATION = new AccessFlags("ANNOTATION", 15, 8192, "annotation", true, false, false);
        ENUM = new AccessFlags("ENUM", 16, 16384, "enum", true, false, true);
        CONSTRUCTOR = new AccessFlags("CONSTRUCTOR", 17, 0x10000, "constructor", false, true, false);
        DECLARED_SYNCHRONIZED = new AccessFlags("DECLARED_SYNCHRONIZED", 18, 0x20000, "declared-synchronized", false, true, false);
        $VALUES = (new AccessFlags[] {
            PUBLIC, PRIVATE, PROTECTED, STATIC, FINAL, SYNCHRONIZED, VOLATILE, BRIDGE, TRANSIENT, VARARGS, 
            NATIVE, INTERFACE, ABSTRACT, STRICTFP, SYNTHETIC, ANNOTATION, ENUM, CONSTRUCTOR, DECLARED_SYNCHRONIZED
        });
        allFlags = values();
        accessFlagsByName = new HashMap();
        AccessFlags aaccessflags[] = allFlags;
        int i = aaccessflags.length;
        for(int j = 0; j < i; j++)
        {
            AccessFlags accessFlag = aaccessflags[j];
            accessFlagsByName.put(accessFlag.accessFlagName, accessFlag);
        }

    }
}
