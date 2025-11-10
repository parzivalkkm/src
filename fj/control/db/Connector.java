// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Connector.java

package fj.control.db;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class Connector
{

    public Connector()
    {
    }

    public abstract Connection connect()
        throws SQLException;
}
