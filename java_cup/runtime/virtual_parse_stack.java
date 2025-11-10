// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   virtual_parse_stack.java

package java_cup.runtime;

import java.util.Stack;

// Referenced classes of package java_cup.runtime:
//            Symbol

public class virtual_parse_stack
{

    public virtual_parse_stack(Stack shadowing_stack)
        throws Exception
    {
        if(shadowing_stack == null)
        {
            throw new Exception("Internal parser error: attempt to create null virtual stack");
        } else
        {
            real_stack = shadowing_stack;
            vstack = new Stack();
            real_next = 0;
            get_from_real();
            return;
        }
    }

    protected void get_from_real()
    {
        if(real_next >= real_stack.size())
        {
            return;
        } else
        {
            Symbol stack_sym = (Symbol)real_stack.elementAt(real_stack.size() - 1 - real_next);
            real_next++;
            vstack.push(new Integer(stack_sym.parse_state));
            return;
        }
    }

    public boolean empty()
    {
        return vstack.empty();
    }

    public int top()
        throws Exception
    {
        if(vstack.empty())
            throw new Exception("Internal parser error: top() called on empty virtual stack");
        else
            return ((Integer)vstack.peek()).intValue();
    }

    public void pop()
        throws Exception
    {
        if(vstack.empty())
            throw new Exception("Internal parser error: pop from empty virtual stack");
        vstack.pop();
        if(vstack.empty())
            get_from_real();
    }

    public void push(int state_num)
    {
        vstack.push(new Integer(state_num));
    }

    protected Stack real_stack;
    protected int real_next;
    protected Stack vstack;
}
