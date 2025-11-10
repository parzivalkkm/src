// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   shift_action.java

package java_cup;


// Referenced classes of package java_cup:
//            parse_action, internal_error, lalr_state

public class shift_action extends parse_action
{

    public shift_action(lalr_state shft_to)
        throws internal_error
    {
        if(shft_to == null)
        {
            throw new internal_error("Attempt to create a shift_action to a null state");
        } else
        {
            _shift_to = shft_to;
            return;
        }
    }

    public lalr_state shift_to()
    {
        return _shift_to;
    }

    public int kind()
    {
        return 1;
    }

    public boolean equals(shift_action other)
    {
        return other != null && other.shift_to() == shift_to();
    }

    public boolean equals(Object other)
    {
        if(other instanceof shift_action)
            return equals((shift_action)other);
        else
            return false;
    }

    public int hashCode()
    {
        return shift_to().hashCode();
    }

    public String toString()
    {
        return (new StringBuilder("SHIFT(to state ")).append(shift_to().index()).append(")").toString();
    }

    protected lalr_state _shift_to;
}
