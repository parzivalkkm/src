// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SqlTypesSupport.java

package com.google.gson.internal.sql;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import java.sql.Date;
import java.sql.Timestamp;

// Referenced classes of package com.google.gson.internal.sql:
//            SqlDateTypeAdapter, SqlTimeTypeAdapter, SqlTimestampTypeAdapter

public final class SqlTypesSupport
{

    private SqlTypesSupport()
    {
    }

    public static final boolean SUPPORTS_SQL_TYPES;
    public static final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType DATE_DATE_TYPE;
    public static final com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType TIMESTAMP_DATE_TYPE;
    public static final TypeAdapterFactory DATE_FACTORY;
    public static final TypeAdapterFactory TIME_FACTORY;
    public static final TypeAdapterFactory TIMESTAMP_FACTORY;

    static 
    {
        boolean sqlTypesSupport;
        try
        {
            Class.forName("java.sql.Date");
            sqlTypesSupport = true;
        }
        catch(ClassNotFoundException classNotFoundException)
        {
            sqlTypesSupport = false;
        }
        SUPPORTS_SQL_TYPES = sqlTypesSupport;
        if(SUPPORTS_SQL_TYPES)
        {
            DATE_DATE_TYPE = new com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType(java/sql/Date) {

                protected Date deserialize(java.util.Date date)
                {
                    return new Date(date.getTime());
                }

                protected volatile java.util.Date deserialize(java.util.Date date)
                {
                    return deserialize(date);
                }

            }
;
            TIMESTAMP_DATE_TYPE = new com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType(java/sql/Timestamp) {

                protected Timestamp deserialize(java.util.Date date)
                {
                    return new Timestamp(date.getTime());
                }

                protected volatile java.util.Date deserialize(java.util.Date date)
                {
                    return deserialize(date);
                }

            }
;
            DATE_FACTORY = SqlDateTypeAdapter.FACTORY;
            TIME_FACTORY = SqlTimeTypeAdapter.FACTORY;
            TIMESTAMP_FACTORY = SqlTimestampTypeAdapter.FACTORY;
        } else
        {
            DATE_DATE_TYPE = null;
            TIMESTAMP_DATE_TYPE = null;
            DATE_FACTORY = null;
            TIME_FACTORY = null;
            TIMESTAMP_FACTORY = null;
        }
    }
}
