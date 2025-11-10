// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongSerializationPolicy.java

package com.google.gson;


// Referenced classes of package com.google.gson:
//            JsonElement, JsonPrimitive, JsonNull

public abstract class LongSerializationPolicy extends Enum
{

    public static LongSerializationPolicy[] values()
    {
        return (LongSerializationPolicy[])$VALUES.clone();
    }

    public static LongSerializationPolicy valueOf(String name)
    {
        return (LongSerializationPolicy)Enum.valueOf(com/google/gson/LongSerializationPolicy, name);
    }

    private LongSerializationPolicy(String s, int i)
    {
        super(s, i);
    }

    public abstract JsonElement serialize(Long long1);


    public static final LongSerializationPolicy DEFAULT;
    public static final LongSerializationPolicy STRING;
    private static final LongSerializationPolicy $VALUES[];

    static 
    {
        DEFAULT = new LongSerializationPolicy("DEFAULT", 0) {

            public JsonElement serialize(Long value)
            {
                if(value == null)
                    return JsonNull.INSTANCE;
                else
                    return new JsonPrimitive(value);
            }

        }
;
        STRING = new LongSerializationPolicy("STRING", 1) {

            public JsonElement serialize(Long value)
            {
                if(value == null)
                    return JsonNull.INSTANCE;
                else
                    return new JsonPrimitive(value.toString());
            }

        }
;
        $VALUES = (new LongSerializationPolicy[] {
            DEFAULT, STRING
        });
    }
}
