// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PublicSuffixType.java

package com.google.thirdparty.publicsuffix;


public final class PublicSuffixType extends Enum
{

    public static PublicSuffixType[] values()
    {
        return (PublicSuffixType[])$VALUES.clone();
    }

    public static PublicSuffixType valueOf(String name)
    {
        return (PublicSuffixType)Enum.valueOf(com/google/thirdparty/publicsuffix/PublicSuffixType, name);
    }

    private PublicSuffixType(String s, int i, char innerNodeCode, char leafNodeCode)
    {
        super(s, i);
        this.innerNodeCode = innerNodeCode;
        this.leafNodeCode = leafNodeCode;
    }

    char getLeafNodeCode()
    {
        return leafNodeCode;
    }

    char getInnerNodeCode()
    {
        return innerNodeCode;
    }

    static PublicSuffixType fromCode(char code)
    {
        PublicSuffixType apublicsuffixtype[] = values();
        int i = apublicsuffixtype.length;
        for(int j = 0; j < i; j++)
        {
            PublicSuffixType value = apublicsuffixtype[j];
            if(value.getInnerNodeCode() == code || value.getLeafNodeCode() == code)
                return value;
        }

        throw new IllegalArgumentException((new StringBuilder()).append("No enum corresponding to given code: ").append(code).toString());
    }

    static PublicSuffixType fromIsPrivate(boolean isPrivate)
    {
        return isPrivate ? PRIVATE : REGISTRY;
    }

    public static final PublicSuffixType PRIVATE;
    public static final PublicSuffixType REGISTRY;
    private final char innerNodeCode;
    private final char leafNodeCode;
    private static final PublicSuffixType $VALUES[];

    static 
    {
        PRIVATE = new PublicSuffixType("PRIVATE", 0, ':', ',');
        REGISTRY = new PublicSuffixType("REGISTRY", 1, '!', '?');
        $VALUES = (new PublicSuffixType[] {
            PRIVATE, REGISTRY
        });
    }
}
