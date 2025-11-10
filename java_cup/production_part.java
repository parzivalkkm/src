// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   production_part.java

package java_cup;


public abstract class production_part
{

    public production_part(String lab)
    {
        _label = lab;
    }

    public String label()
    {
        return _label;
    }

    public abstract boolean is_action();

    public boolean equals(production_part other)
    {
        if(other == null)
            return false;
        if(label() != null)
            return label().equals(other.label());
        return other.label() == null;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof production_part))
            return false;
        else
            return equals((production_part)other);
    }

    public int hashCode()
    {
        return label() != null ? label().hashCode() : 0;
    }

    public String toString()
    {
        if(label() != null)
            return (new StringBuilder(String.valueOf(label()))).append(":").toString();
        else
            return " ";
    }

    protected String _label;
}
