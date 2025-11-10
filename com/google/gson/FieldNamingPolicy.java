// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldNamingPolicy.java

package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

// Referenced classes of package com.google.gson:
//            FieldNamingStrategy

public abstract class FieldNamingPolicy extends Enum
    implements FieldNamingStrategy
{

    public static FieldNamingPolicy[] values()
    {
        return (FieldNamingPolicy[])$VALUES.clone();
    }

    public static FieldNamingPolicy valueOf(String name)
    {
        return (FieldNamingPolicy)Enum.valueOf(com/google/gson/FieldNamingPolicy, name);
    }

    private FieldNamingPolicy(String s, int i)
    {
        super(s, i);
    }

    static String separateCamelCase(String name, String separator)
    {
        StringBuilder translation = new StringBuilder();
        int i = 0;
        for(int length = name.length(); i < length; i++)
        {
            char character = name.charAt(i);
            if(Character.isUpperCase(character) && translation.length() != 0)
                translation.append(separator);
            translation.append(character);
        }

        return translation.toString();
    }

    static String upperCaseFirstLetter(String name)
    {
        int firstLetterIndex = 0;
        for(int limit = name.length() - 1; !Character.isLetter(name.charAt(firstLetterIndex)) && firstLetterIndex < limit; firstLetterIndex++);
        char firstLetter = name.charAt(firstLetterIndex);
        if(Character.isUpperCase(firstLetter))
            return name;
        char uppercased = Character.toUpperCase(firstLetter);
        if(firstLetterIndex == 0)
            return (new StringBuilder()).append(uppercased).append(name.substring(1)).toString();
        else
            return (new StringBuilder()).append(name.substring(0, firstLetterIndex)).append(uppercased).append(name.substring(firstLetterIndex + 1)).toString();
    }


    public static final FieldNamingPolicy IDENTITY;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS;
    private static final FieldNamingPolicy $VALUES[];

    static 
    {
        IDENTITY = new FieldNamingPolicy("IDENTITY", 0) {

            public String translateName(Field f)
            {
                return f.getName();
            }

        }
;
        UPPER_CAMEL_CASE = new FieldNamingPolicy("UPPER_CAMEL_CASE", 1) {

            public String translateName(Field f)
            {
                return upperCaseFirstLetter(f.getName());
            }

        }
;
        UPPER_CAMEL_CASE_WITH_SPACES = new FieldNamingPolicy("UPPER_CAMEL_CASE_WITH_SPACES", 2) {

            public String translateName(Field f)
            {
                return upperCaseFirstLetter(separateCamelCase(f.getName(), " "));
            }

        }
;
        LOWER_CASE_WITH_UNDERSCORES = new FieldNamingPolicy("LOWER_CASE_WITH_UNDERSCORES", 3) {

            public String translateName(Field f)
            {
                return separateCamelCase(f.getName(), "_").toLowerCase(Locale.ENGLISH);
            }

        }
;
        LOWER_CASE_WITH_DASHES = new FieldNamingPolicy("LOWER_CASE_WITH_DASHES", 4) {

            public String translateName(Field f)
            {
                return separateCamelCase(f.getName(), "-").toLowerCase(Locale.ENGLISH);
            }

        }
;
        LOWER_CASE_WITH_DOTS = new FieldNamingPolicy("LOWER_CASE_WITH_DOTS", 5) {

            public String translateName(Field f)
            {
                return separateCamelCase(f.getName(), ".").toLowerCase(Locale.ENGLISH);
            }

        }
;
        $VALUES = (new FieldNamingPolicy[] {
            IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES, LOWER_CASE_WITH_DOTS
        });
    }
}
