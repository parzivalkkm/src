// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemPropertiesTableModel.java

package org.jfree.ui.about;

import java.util.*;
import org.jfree.ui.SortableTableModel;
import org.jfree.util.ResourceBundleWrapper;

public class SystemPropertiesTableModel extends SortableTableModel
{
    protected static class SystemPropertyComparator
        implements Comparator
    {

        public int compare(Object o1, Object o2)
        {
            if((o1 instanceof SystemProperty) && (o2 instanceof SystemProperty))
            {
                SystemProperty sp1 = (SystemProperty)o1;
                SystemProperty sp2 = (SystemProperty)o2;
                if(ascending)
                    return sp1.getName().compareTo(sp2.getName());
                else
                    return sp2.getName().compareTo(sp1.getName());
            } else
            {
                return 0;
            }
        }

        public boolean equals(Object o)
        {
            if(this == o)
                return true;
            if(!(o instanceof SystemPropertyComparator))
                return false;
            SystemPropertyComparator systemPropertyComparator = (SystemPropertyComparator)o;
            return ascending == systemPropertyComparator.ascending;
        }

        public int hashCode()
        {
            return ascending ? 1 : 0;
        }

        private boolean ascending;

        public SystemPropertyComparator(boolean ascending)
        {
            this.ascending = ascending;
        }
    }

    protected static class SystemProperty
    {

        public String getName()
        {
            return name;
        }

        public String getValue()
        {
            return value;
        }

        private String name;
        private String value;

        public SystemProperty(String name, String value)
        {
            this.name = name;
            this.value = value;
        }
    }


    public SystemPropertiesTableModel()
    {
        properties = new ArrayList();
        try
        {
            Properties p = System.getProperties();
            SystemProperty sp;
            for(Iterator iterator = p.keySet().iterator(); iterator.hasNext(); properties.add(sp))
            {
                String name = (String)iterator.next();
                String value = System.getProperty(name);
                sp = new SystemProperty(name, value);
            }

        }
        catch(SecurityException se) { }
        Collections.sort(properties, new SystemPropertyComparator(true));
        String baseName = "org.jfree.ui.about.resources.AboutResources";
        ResourceBundle resources = ResourceBundleWrapper.getBundle("org.jfree.ui.about.resources.AboutResources");
        nameColumnLabel = resources.getString("system-properties-table.column.name");
        valueColumnLabel = resources.getString("system-properties-table.column.value");
    }

    public boolean isSortable(int column)
    {
        return column == 0;
    }

    public int getRowCount()
    {
        return properties.size();
    }

    public int getColumnCount()
    {
        return 2;
    }

    public String getColumnName(int column)
    {
        if(column == 0)
            return nameColumnLabel;
        else
            return valueColumnLabel;
    }

    public Object getValueAt(int row, int column)
    {
        SystemProperty sp = (SystemProperty)properties.get(row);
        if(column == 0)
            return sp.getName();
        if(column == 1)
            return sp.getValue();
        else
            return null;
    }

    public void sortByColumn(int column, boolean ascending)
    {
        if(isSortable(column))
        {
            super.sortByColumn(column, ascending);
            Collections.sort(properties, new SystemPropertyComparator(ascending));
        }
    }

    private List properties;
    private String nameColumnLabel;
    private String valueColumnLabel;
}
