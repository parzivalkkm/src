// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DbState.java

package fj.control.db;

import fj.Unit;
import java.sql.*;

// Referenced classes of package fj.control.db:
//            Connector, DB

public final class DbState
{

    private DbState(Connector pc, DB terminal)
    {
        this.pc = pc;
        this.terminal = terminal;
    }

    public static Connector driverManager(String url)
    {
        return new Connector(url) {

            public Connection connect()
                throws SQLException
            {
                return DriverManager.getConnection(url);
            }

            final String val$url;

            
            {
                url = s;
                super();
            }
        }
;
    }

    public static DbState reader(String url)
    {
        return new DbState(driverManager(url), rollback);
    }

    public static DbState writer(String url)
    {
        return new DbState(driverManager(url), commit);
    }

    public static DbState reader(Connector pc)
    {
        return new DbState(pc, rollback);
    }

    public static DbState writer(Connector pc)
    {
        return new DbState(pc, commit);
    }

    public Object run(DB dba)
        throws SQLException
    {
        Connection c;
        c = pc.connect();
        c.setAutoCommit(false);
        Object obj;
        try
        {
            Object a = dba.run(c);
            terminal.run(c);
            obj = a;
        }
        catch(SQLException e)
        {
            c.rollback();
            throw e;
        }
        c.close();
        return obj;
        Exception exception;
        exception;
        c.close();
        throw exception;
    }

    private final Connector pc;
    private final DB terminal;
    private static final DB rollback = new DB() {

        public Unit run(Connection c)
            throws SQLException
        {
            c.rollback();
            return Unit.unit();
        }

        public volatile Object run(Connection connection)
            throws SQLException
        {
            return run(connection);
        }

    }
;
    private static final DB commit = new DB() {

        public Unit run(Connection c)
            throws SQLException
        {
            c.commit();
            return Unit.unit();
        }

        public volatile Object run(Connection connection)
            throws SQLException
        {
            return run(connection);
        }

    }
;

}
