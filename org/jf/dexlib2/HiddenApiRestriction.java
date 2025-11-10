// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HiddenApiRestriction.java

package org.jf.dexlib2;

import com.google.common.collect.ImmutableSet;
import java.util.*;

public final class HiddenApiRestriction extends Enum
{

    public static HiddenApiRestriction[] values()
    {
        return (HiddenApiRestriction[])$VALUES.clone();
    }

    public static HiddenApiRestriction valueOf(String name)
    {
        return (HiddenApiRestriction)Enum.valueOf(org/jf/dexlib2/HiddenApiRestriction, name);
    }

    private HiddenApiRestriction(String s, int i, int value, String name, boolean isDomainSpecificApiFlag)
    {
        super(s, i);
        this.value = value;
        this.name = name;
        this.isDomainSpecificApiFlag = isDomainSpecificApiFlag;
    }

    public String toString()
    {
        return name;
    }

    public int getValue()
    {
        return value;
    }

    public boolean isSet(int value)
    {
        if(isDomainSpecificApiFlag)
            return (value & this.value) != 0;
        else
            return (value & 7) == this.value;
    }

    public boolean isDomainSpecificApiFlag()
    {
        return isDomainSpecificApiFlag;
    }

    public static Set getAllFlags(int value)
    {
        HiddenApiRestriction normalRestriction = hiddenApiFlags[value & 7];
        int domainSpecificPart = value & -8;
        if(domainSpecificPart == 0)
            return ImmutableSet.of(normalRestriction);
        com.google.common.collect.ImmutableSet.Builder builder = ImmutableSet.builder();
        builder.add(normalRestriction);
        HiddenApiRestriction ahiddenapirestriction[] = domainSpecificApiFlags;
        int i = ahiddenapirestriction.length;
        for(int j = 0; j < i; j++)
        {
            HiddenApiRestriction domainSpecificApiFlag = ahiddenapirestriction[j];
            if(domainSpecificApiFlag.isSet(value))
                builder.add(domainSpecificApiFlag);
        }

        return builder.build();
    }

    public static String formatHiddenRestrictions(int value)
    {
        StringJoiner joiner = new StringJoiner("|");
        HiddenApiRestriction hiddenApiRestriction;
        for(Iterator iterator = getAllFlags(value).iterator(); iterator.hasNext(); joiner.add(hiddenApiRestriction.toString()))
            hiddenApiRestriction = (HiddenApiRestriction)iterator.next();

        return joiner.toString();
    }

    public static int combineFlags(Iterable flags)
    {
        boolean gotHiddenApiFlag = false;
        int value = 0;
        for(Iterator iterator = flags.iterator(); iterator.hasNext();)
        {
            HiddenApiRestriction flag = (HiddenApiRestriction)iterator.next();
            if(flag.isDomainSpecificApiFlag)
            {
                value += flag.value;
            } else
            {
                if(gotHiddenApiFlag)
                    throw new IllegalArgumentException("Cannot combine multiple flags for hidden api restrictions");
                gotHiddenApiFlag = true;
                value += flag.value;
            }
        }

        return value;
    }

    public static HiddenApiRestriction forName(String name)
    {
        return (HiddenApiRestriction)hiddenApiRestrictionsByName.get(name);
    }

    public static final HiddenApiRestriction WHITELIST;
    public static final HiddenApiRestriction GREYLIST;
    public static final HiddenApiRestriction BLACKLIST;
    public static final HiddenApiRestriction GREYLIST_MAX_O;
    public static final HiddenApiRestriction GREYLIST_MAX_P;
    public static final HiddenApiRestriction GREYLIST_MAX_Q;
    public static final HiddenApiRestriction CORE_PLATFORM_API;
    public static final HiddenApiRestriction TEST_API;
    private static final HiddenApiRestriction hiddenApiFlags[];
    private static final HiddenApiRestriction domainSpecificApiFlags[];
    private static final Map hiddenApiRestrictionsByName;
    private static final int HIDDENAPI_FLAG_MASK = 7;
    private final int value;
    private final String name;
    private final boolean isDomainSpecificApiFlag;
    private static final HiddenApiRestriction $VALUES[];

    static 
    {
        WHITELIST = new HiddenApiRestriction("WHITELIST", 0, 0, "whitelist", false);
        GREYLIST = new HiddenApiRestriction("GREYLIST", 1, 1, "greylist", false);
        BLACKLIST = new HiddenApiRestriction("BLACKLIST", 2, 2, "blacklist", false);
        GREYLIST_MAX_O = new HiddenApiRestriction("GREYLIST_MAX_O", 3, 3, "greylist-max-o", false);
        GREYLIST_MAX_P = new HiddenApiRestriction("GREYLIST_MAX_P", 4, 4, "greylist-max-p", false);
        GREYLIST_MAX_Q = new HiddenApiRestriction("GREYLIST_MAX_Q", 5, 5, "greylist-max-q", false);
        CORE_PLATFORM_API = new HiddenApiRestriction("CORE_PLATFORM_API", 6, 8, "core-platform-api", true);
        TEST_API = new HiddenApiRestriction("TEST_API", 7, 16, "test-api", true);
        $VALUES = (new HiddenApiRestriction[] {
            WHITELIST, GREYLIST, BLACKLIST, GREYLIST_MAX_O, GREYLIST_MAX_P, GREYLIST_MAX_Q, CORE_PLATFORM_API, TEST_API
        });
        hiddenApiFlags = (new HiddenApiRestriction[] {
            WHITELIST, GREYLIST, BLACKLIST, GREYLIST_MAX_O, GREYLIST_MAX_P, GREYLIST_MAX_Q
        });
        domainSpecificApiFlags = (new HiddenApiRestriction[] {
            CORE_PLATFORM_API, TEST_API
        });
        hiddenApiRestrictionsByName = new HashMap();
        HiddenApiRestriction ahiddenapirestriction[] = values();
        int i = ahiddenapirestriction.length;
        for(int j = 0; j < i; j++)
        {
            HiddenApiRestriction hiddenApiRestriction = ahiddenapirestriction[j];
            hiddenApiRestrictionsByName.put(hiddenApiRestriction.toString(), hiddenApiRestriction);
        }

    }
}
