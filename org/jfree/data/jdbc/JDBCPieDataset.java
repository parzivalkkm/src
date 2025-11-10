// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JDBCPieDataset.java

package org.jfree.data.jdbc;

import java.io.PrintStream;
import java.sql.*;
import org.jfree.data.general.DefaultPieDataset;

public class JDBCPieDataset extends DefaultPieDataset
{

    public JDBCPieDataset(String url, String driverName, String user, String password)
        throws SQLException, ClassNotFoundException
    {
        Class.forName(driverName);
        connection = DriverManager.getConnection(url, user, password);
    }

    public JDBCPieDataset(Connection con)
    {
        if(con == null)
        {
            throw new NullPointerException("A connection must be supplied.");
        } else
        {
            connection = con;
            return;
        }
    }

    public JDBCPieDataset(Connection con, String query)
        throws SQLException
    {
        this(con);
        executeQuery(query);
    }

    public void executeQuery(String query)
        throws SQLException
    {
        executeQuery(connection, query);
    }

    public void executeQuery(Connection con, String query)
        throws SQLException
    {
        Statement statement;
        ResultSet resultSet;
        statement = null;
        resultSet = null;
        statement = con.createStatement();
        resultSet = statement.executeQuery(query);
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();
        if(columnCount != 2)
            throw new SQLException("Invalid sql generated.  PieDataSet requires 2 columns only");
        int columnType = metaData.getColumnType(2);
        do
        {
            if(!resultSet.next())
                break;
            Comparable key = resultSet.getString(1);
            switch(columnType)
            {
            case -5: 
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            {
                double value = resultSet.getDouble(2);
                setValue(key, value);
                break;
            }

            case 91: // '['
            case 92: // '\\'
            case 93: // ']'
            {
                Timestamp date = resultSet.getTimestamp(2);
                double value = date.getTime();
                setValue(key, value);
                break;
            }

            default:
            {
                System.err.println("JDBCPieDataset - unknown data type");
                break;
            }
            }
        } while(true);
        fireDatasetChanged();
        if(resultSet != null)
            try
            {
                resultSet.close();
            }
            catch(Exception e)
            {
                System.err.println("JDBCPieDataset: swallowing exception.");
            }
        if(statement != null)
            try
            {
                statement.close();
            }
            catch(Exception e)
            {
                System.err.println("JDBCPieDataset: swallowing exception.");
            }
        break MISSING_BLOCK_LABEL_345;
        Exception exception;
        exception;
        if(resultSet != null)
            try
            {
                resultSet.close();
            }
            catch(Exception e)
            {
                System.err.println("JDBCPieDataset: swallowing exception.");
            }
        if(statement != null)
            try
            {
                statement.close();
            }
            catch(Exception e)
            {
                System.err.println("JDBCPieDataset: swallowing exception.");
            }
        throw exception;
    }

    public void close()
    {
        try
        {
            connection.close();
        }
        catch(Exception e)
        {
            System.err.println("JdbcXYDataset: swallowing exception.");
        }
    }

    static final long serialVersionUID = 0x868653a57e279b84L;
    private transient Connection connection;
}
