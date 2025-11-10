// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Flags.java

package polyglot.types;

import java.io.Serializable;
import polyglot.util.InternalCompilerError;

public class Flags
    implements Serializable
{

    public static Flags createFlag(String name, Flags after)
    {
        return createFlag(name, "", "", after);
    }

    public static Flags createFlag(String name, String cHeadName, String cBodyName, Flags after)
    {
        if(next_bit >= flag_names.length)
            throw new InternalCompilerError("too many flags");
        if(print_order[next_bit] != 0)
            throw new InternalCompilerError("print_order and next_bit inconsistent");
        if(flag_names[next_bit] != null)
            throw new InternalCompilerError("flag_names and next_bit inconsistent");
        int bit = next_bit++;
        flag_names[bit] = name;
        c_head_flag_names[bit] = cHeadName;
        c_body_flag_names[bit] = cBodyName;
        if(after == null)
        {
            print_order[bit] = bit;
        } else
        {
            for(int i = bit; i > 0 && (after.bits & (long)print_order[i]) == 0L; i--)
            {
                print_order[i] = print_order[i - 1];
                print_order[i - 1] = bit;
            }

        }
        return new Flags(1L << bit);
    }

    protected Flags(long bits)
    {
        this.bits = bits;
    }

    public Flags set(Flags other)
    {
        return new Flags(bits | other.bits);
    }

    public Flags clear(Flags other)
    {
        return new Flags(bits & ~other.bits);
    }

    public Flags retain(Flags other)
    {
        return new Flags(bits & other.bits);
    }

    public boolean intersects(Flags other)
    {
        return (bits & other.bits) != 0L;
    }

    public boolean contains(Flags other)
    {
        return (bits & other.bits) == other.bits;
    }

    public Flags Public()
    {
        return set(PUBLIC);
    }

    public Flags clearPublic()
    {
        return clear(PUBLIC);
    }

    public boolean isPublic()
    {
        return contains(PUBLIC);
    }

    public Flags Private()
    {
        return set(PRIVATE);
    }

    public Flags clearPrivate()
    {
        return clear(PRIVATE);
    }

    public boolean isPrivate()
    {
        return contains(PRIVATE);
    }

    public Flags Protected()
    {
        return set(PROTECTED);
    }

    public Flags clearProtected()
    {
        return clear(PROTECTED);
    }

    public boolean isProtected()
    {
        return contains(PROTECTED);
    }

    public Flags Package()
    {
        return clear(ACCESS_FLAGS);
    }

    public boolean isPackage()
    {
        return !intersects(ACCESS_FLAGS);
    }

    public Flags Static()
    {
        return set(STATIC);
    }

    public Flags clearStatic()
    {
        return clear(STATIC);
    }

    public boolean isStatic()
    {
        return contains(STATIC);
    }

    public Flags Final()
    {
        return set(FINAL);
    }

    public Flags clearFinal()
    {
        return clear(FINAL);
    }

    public boolean isFinal()
    {
        return contains(FINAL);
    }

    public Flags Synchronized()
    {
        return set(SYNCHRONIZED);
    }

    public Flags clearSynchronized()
    {
        return clear(SYNCHRONIZED);
    }

    public boolean isSynchronized()
    {
        return contains(SYNCHRONIZED);
    }

    public Flags Transient()
    {
        return set(TRANSIENT);
    }

    public Flags clearTransient()
    {
        return clear(TRANSIENT);
    }

    public boolean isTransient()
    {
        return contains(TRANSIENT);
    }

    public Flags Native()
    {
        return set(NATIVE);
    }

    public Flags clearNative()
    {
        return clear(NATIVE);
    }

    public boolean isNative()
    {
        return contains(NATIVE);
    }

    public Flags Interface()
    {
        return set(INTERFACE);
    }

    public Flags clearInterface()
    {
        return clear(INTERFACE);
    }

    public boolean isInterface()
    {
        return contains(INTERFACE);
    }

    public Flags Abstract()
    {
        return set(ABSTRACT);
    }

    public Flags clearAbstract()
    {
        return clear(ABSTRACT);
    }

    public boolean isAbstract()
    {
        return contains(ABSTRACT);
    }

    public Flags Volatile()
    {
        return set(VOLATILE);
    }

    public Flags clearVolatile()
    {
        return clear(VOLATILE);
    }

    public boolean isVolatile()
    {
        return contains(VOLATILE);
    }

    public Flags StrictFP()
    {
        return set(STRICTFP);
    }

    public Flags clearStrictFP()
    {
        return clear(STRICTFP);
    }

    public boolean isStrictFP()
    {
        return contains(STRICTFP);
    }

    public boolean moreRestrictiveThan(Flags f)
    {
        if(isPrivate() && (f.isProtected() || f.isPackage() || f.isPublic()))
            return true;
        if(isPackage() && (f.isProtected() || f.isPublic()))
            return true;
        return isProtected() && f.isPublic();
    }

    public String toString()
    {
        return translate().trim();
    }

    public String translate()
    {
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i < next_bit; i++)
        {
            int bit = print_order[i];
            if((bits & 1L << bit) != 0L)
            {
                sb.append(flag_names[bit]);
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public String translateCBody()
    {
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i < next_bit; i++)
        {
            int bit = print_order[i];
            if((bits & 1L << bit) != 0L)
            {
                sb.append(c_body_flag_names[bit]);
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public String translateCHead()
    {
        StringBuffer sb = new StringBuffer();
        for(int i = 0; i < next_bit; i++)
        {
            int bit = print_order[i];
            if((bits & 1L << bit) != 0L)
            {
                sb.append(c_head_flag_names[bit]);
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public int hashCode()
    {
        return (int)(bits >> 32 | bits) * 37;
    }

    public boolean equals(Object o)
    {
        return (o instanceof Flags) && bits == ((Flags)o).bits;
    }

    static final int print_order[] = new int[64];
    static int next_bit = 0;
    static final String flag_names[] = new String[64];
    static final String c_body_flag_names[] = new String[64];
    static final String c_head_flag_names[] = new String[64];
    public static final Flags NONE = new Flags(0L);
    public static final Flags PUBLIC;
    public static final Flags PRIVATE;
    public static final Flags PROTECTED;
    public static final Flags STATIC = createFlag("static", "static", "", null);
    public static final Flags FINAL = createFlag("final", "", "", null);
    public static final Flags SYNCHRONIZED = createFlag("synchronized", "", "", null);
    public static final Flags TRANSIENT = createFlag("transient", "", "", null);
    public static final Flags NATIVE = createFlag("native", "", "", null);
    public static final Flags INTERFACE = createFlag("interface", "", "", null);
    public static final Flags ABSTRACT = createFlag("abstract", "", "", null);
    public static final Flags VOLATILE = createFlag("volatile", "", "", null);
    public static final Flags STRICTFP = createFlag("strictfp", "", "", null);
    protected static final Flags ACCESS_FLAGS;
    protected long bits;

    static 
    {
        PUBLIC = createFlag("public", "", "", null);
        PRIVATE = createFlag("private", "", "", null);
        PROTECTED = createFlag("protected", "", "", null);
        ACCESS_FLAGS = PUBLIC.set(PRIVATE).set(PROTECTED);
    }
}
