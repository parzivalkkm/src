// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   reduce_action.java

package java_cup;


// Referenced classes of package java_cup:
//            parse_action, internal_error, production

public class reduce_action extends parse_action
{

    public reduce_action(production prod)
        throws internal_error
    {
        if(prod == null)
        {
            throw new internal_error("Attempt to create a reduce_action with a null production");
        } else
        {
            _reduce_with = prod;
            return;
        }
    }

    public production reduce_with()
    {
        return _reduce_with;
    }

    public int kind()
    {
        return 2;
    }

    public boolean equals(reduce_action other)
    {
        return other != null && other.reduce_with() == reduce_with();
    }

    public boolean equals(Object other)
    {
        if(other instanceof reduce_action)
            return equals((reduce_action)other);
        else
            return false;
    }

    public int hashCode()
    {
        return reduce_with().hashCode();
    }

    public String toString()
    {
        return (new StringBuilder("REDUCE(with prod ")).append(reduce_with().index()).append(")").toString();
    }

    protected production _reduce_with;
}
