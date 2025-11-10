// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JDBCCategoryDataset.java

package org.jfree.data.jdbc;

import java.sql.*;
import org.jfree.data.category.DefaultCategoryDataset;

public class JDBCCategoryDataset extends DefaultCategoryDataset
{

    public JDBCCategoryDataset(String url, String driverName, String user, String passwd)
        throws ClassNotFoundException, SQLException
    {
        transpose = true;
        Class.forName(driverName);
        connection = DriverManager.getConnection(url, user, passwd);
    }

    public JDBCCategoryDataset(Connection connection)
    {
        transpose = true;
        if(connection == null)
        {
            throw new NullPointerException("A connection must be supplied.");
        } else
        {
            this.connection = connection;
            return;
        }
    }

    public JDBCCategoryDataset(Connection connection, String query)
        throws SQLException
    {
        this(connection);
        executeQuery(query);
    }

    public boolean getTranspose()
    {
        return transpose;
    }

    public void setTranspose(boolean transpose)
    {
        this.transpose = transpose;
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
        if(columnCount < 2)
            throw new SQLException("JDBCCategoryDataset.executeQuery() : insufficient columns returned from the database.");
        for(int i = getRowCount(); --i >= 0;)
            removeRow(i);

        while(resultSet.next()) 
        {
            Comparable rowKey = resultSet.getString(1);
            int column = 2;
            while(column <= columnCount) 
            {
                Comparable columnKey = metaData.getColumnName(column);
                int columnType = metaData.getColumnType(column);
                switch(columnType)
                {
                default:
                    break;

                case -6: 
                case -5: 
                case 2: // '\002'
                case 3: // '\003'
                case 4: // '\004'
                case 5: // '\005'
                case 6: // '\006'
                case 7: // '\007'
                case 8: // '\b'
                {
                    Number value = (Number)resultSet.getObject(column);
                    if(transpose)
                        setValue(value, columnKey, rowKey);
                    else
                        setValue(value, rowKey, columnKey);
                    break;
                }

                case 91: // '['
                case 92: // '\\'
                case 93: // ']'
                {
                    Date date = (Date)resultSet.getObject(column);
                    Number value = new Long(date.getTime());
                    if(transpose)
                        setValue(value, columnKey, rowKey);
                    else
                        setValue(value, rowKey, columnKey);
                    break;
                }

                case -1: 
                case 1: // '\001'
                case 12: // '\f'
                {
                    String string = (String)resultSet.getObject(column);
                    try
                    {
                        Number value = Double.valueOf(string);
                        if(transpose)
                            setValue(value, columnKey, rowKey);
                        else
                            setValue(value, rowKey, columnKey);
                    }
                    catch(NumberFormatException e) { }
                    break;
                }
                }
                column++;
            }
        }
        fireDatasetChanged();
        if(resultSet != null)
            try
            {
                resultSet.close();
            }
            catch(Exception e) { }
        if(statement != null)
            try
            {
                statement.close();
            }
            catch(Exception e) { }
        break MISSING_BLOCK_LABEL_516;
        Exception exception;
        exception;
        if(resultSet != null)
            try
            {
                resultSet.close();
            }
            catch(Exception e) { }
        if(statement != null)
            try
            {
                statement.close();
            }
            catch(Exception e) { }
        throw exception;
    }

    static final long serialVersionUID = 0xd5403cc5179fd3dbL;
    private transient Connection connection;
    private boolean transpose;
}
