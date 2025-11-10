// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            ByteCode, cp_info

abstract class Instruction
    implements Cloneable
{

    public Instruction(byte c)
    {
        code = c;
        next = null;
        branches = false;
        calls = false;
        returns = false;
    }

    protected Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public String toString()
    {
        return (new StringBuilder()).append(label).append(": ").append(name).append("[").append(originalIndex).append("]").toString();
    }

    public abstract int parse(byte abyte0[], int i);

    public abstract int compile(byte abyte0[], int i);

    public void offsetToPointer(ByteCode bytecode)
    {
    }

    public int nextOffset(int curr)
    {
        return curr + 1;
    }

    public Instruction[] branchpoints(Instruction next)
    {
        return null;
    }

    public void markCPRefs(boolean aflag[])
    {
    }

    public void redirectCPRefs(short aword0[])
    {
    }

    public int hashCode()
    {
        return (new Integer(label)).hashCode();
    }

    public boolean equals(Instruction i)
    {
        return this == i;
    }

    public static short getShort(byte bc[], int index)
    {
        short bh = bc[index];
        short bl = bc[index + 1];
        short s = (short)(bh << 8 & 0xff00 | bl & 0xff);
        return s;
    }

    public static int getInt(byte bc[], int index)
    {
        int bhh = bc[index] << 24 & 0xff000000;
        int bhl = bc[index + 1] << 16 & 0xff0000;
        int blh = bc[index + 2] << 8 & 0xff00;
        int bll = bc[index + 3] & 0xff;
        int i = bhh | bhl | blh | bll;
        return i;
    }

    public static int shortToBytes(short s, byte bc[], int index)
    {
        bc[index++] = (byte)(s >> 8 & 0xff);
        bc[index++] = (byte)(s & 0xff);
        return index;
    }

    public static int intToBytes(int s, byte bc[], int index)
    {
        bc[index++] = (byte)(s >> 24 & 0xff);
        bc[index++] = (byte)(s >> 16 & 0xff);
        bc[index++] = (byte)(s >> 8 & 0xff);
        bc[index++] = (byte)(s & 0xff);
        return index;
    }

    public String toString(cp_info constant_pool[])
    {
        int i = code & 0xff;
        if(name == null)
            name = (new StringBuilder()).append("null???=").append(Integer.toString(i)).toString();
        return name;
    }

    public static final String argsep = " ";
    public static final String LOCALPREFIX = "local_";
    public byte code;
    public int label;
    public String name;
    public Instruction next;
    public Instruction prev;
    public boolean labelled;
    public boolean branches;
    public boolean calls;
    public boolean returns;
    public Instruction succs[];
    int originalIndex;
}
