// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassHierarchy.java

package soot.jimple.toolkits.typing.integer;

import soot.*;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeNode, InternalTypingException

public class ClassHierarchy
{

    public ClassHierarchy(soot.Singletons.Global g)
    {
        lca_1 = (new TypeNode[][] {
            new TypeNode[] {
                BOOLEAN, TOP, TOP, TOP, TOP, TOP, BOOLEAN, TOP, TOP
            }, new TypeNode[] {
                TOP, BYTE, SHORT, INT, INT, TOP, BYTE, BYTE, SHORT
            }, new TypeNode[] {
                TOP, SHORT, SHORT, INT, INT, TOP, SHORT, SHORT, SHORT
            }, new TypeNode[] {
                TOP, INT, INT, CHAR, INT, TOP, CHAR, CHAR, CHAR
            }, new TypeNode[] {
                TOP, INT, INT, INT, INT, TOP, INT, INT, INT
            }, new TypeNode[] {
                TOP, TOP, TOP, TOP, TOP, TOP, TOP, TOP, TOP
            }, new TypeNode[] {
                BOOLEAN, BYTE, SHORT, CHAR, INT, TOP, R0_1, R0_127, R0_32767
            }, new TypeNode[] {
                TOP, BYTE, SHORT, CHAR, INT, TOP, R0_127, R0_127, R0_32767
            }, new TypeNode[] {
                TOP, SHORT, SHORT, CHAR, INT, TOP, R0_32767, R0_32767, R0_32767
            }
        });
        lca_2 = (new TypeNode[][] {
            new TypeNode[] {
                BOOLEAN, BYTE, SHORT, CHAR, INT, null, null, R0_127, R0_32767
            }, new TypeNode[] {
                BYTE, BYTE, SHORT, INT, INT, null, null, BYTE, SHORT
            }, new TypeNode[] {
                SHORT, SHORT, SHORT, INT, INT, null, null, SHORT, SHORT
            }, new TypeNode[] {
                CHAR, INT, INT, CHAR, INT, null, null, CHAR, CHAR
            }, new TypeNode[] {
                INT, INT, INT, INT, INT, null, null, INT, INT
            }, new TypeNode[0], new TypeNode[0], new TypeNode[] {
                R0_127, BYTE, SHORT, CHAR, INT, null, null, R0_127, R0_32767
            }, new TypeNode[] {
                R0_32767, SHORT, SHORT, CHAR, INT, null, null, R0_32767, R0_32767
            }
        });
        gcd_1 = (new TypeNode[][] {
            new TypeNode[] {
                BOOLEAN, R0_1, R0_1, R0_1, R0_1, BOOLEAN, R0_1, R0_1, R0_1
            }, new TypeNode[] {
                R0_1, BYTE, BYTE, R0_127, BYTE, BYTE, R0_1, R0_127, R0_127
            }, new TypeNode[] {
                R0_1, BYTE, SHORT, R0_32767, SHORT, SHORT, R0_1, R0_127, R0_32767
            }, new TypeNode[] {
                R0_1, R0_127, R0_32767, CHAR, CHAR, CHAR, R0_1, R0_127, R0_32767
            }, new TypeNode[] {
                R0_1, BYTE, SHORT, CHAR, INT, INT, R0_1, R0_127, R0_32767
            }, new TypeNode[] {
                BOOLEAN, BYTE, SHORT, CHAR, INT, TOP, R0_1, R0_127, R0_32767
            }, new TypeNode[] {
                R0_1, R0_1, R0_1, R0_1, R0_1, R0_1, R0_1, R0_1, R0_1
            }, new TypeNode[] {
                R0_1, R0_127, R0_127, R0_127, R0_127, R0_127, R0_1, R0_127, R0_127
            }, new TypeNode[] {
                R0_1, R0_127, R0_32767, R0_32767, R0_32767, R0_32767, R0_1, R0_127, R0_32767
            }
        });
        gcd_2 = (new TypeNode[][] {
            new TypeNode[] {
                BOOLEAN, BOOLEAN, BOOLEAN, BOOLEAN, BOOLEAN, null, null, BOOLEAN, BOOLEAN
            }, new TypeNode[] {
                BOOLEAN, BYTE, BYTE, R0_127, BYTE, null, null, R0_127, R0_127
            }, new TypeNode[] {
                BOOLEAN, BYTE, SHORT, R0_32767, SHORT, null, null, R0_127, R0_32767
            }, new TypeNode[] {
                BOOLEAN, R0_127, R0_32767, CHAR, CHAR, null, null, R0_127, R0_32767
            }, new TypeNode[] {
                BOOLEAN, BYTE, SHORT, CHAR, INT, null, null, R0_127, R0_32767
            }, new TypeNode[0], new TypeNode[0], new TypeNode[] {
                BOOLEAN, R0_127, R0_127, R0_127, R0_127, null, null, R0_127, R0_127
            }, new TypeNode[] {
                BOOLEAN, R0_127, R0_32767, R0_32767, R0_32767, null, null, R0_127, R0_32767
            }
        });
    }

    public static ClassHierarchy v()
    {
        return G.v().soot_jimple_toolkits_typing_integer_ClassHierarchy();
    }

    public TypeNode typeNode(Type type)
    {
        if(type instanceof IntType)
            return INT;
        if(type instanceof BooleanType)
            return BOOLEAN;
        if(type instanceof ByteType)
            return BYTE;
        if(type instanceof ShortType)
            return SHORT;
        if(type instanceof CharType)
            return CHAR;
        else
            throw new InternalTypingException(type);
    }

    public boolean hasAncestor_1(int t1, int t2)
    {
        return ancestors_1[t1][t2];
    }

    public boolean hasAncestor_2(int t1, int t2)
    {
        return ancestors_2[t1][t2];
    }

    public boolean hasDescendant_1(int t1, int t2)
    {
        return descendants_1[t1][t2];
    }

    public boolean hasDescendant_2(int t1, int t2)
    {
        return descendants_2[t1][t2];
    }

    public TypeNode lca_1(int t1, int t2)
    {
        return lca_1[t1][t2];
    }

    private int convert(int n)
    {
        switch(n)
        {
        case 5: // '\005'
            return 4;

        case 6: // '\006'
            return 0;
        }
        return n;
    }

    public TypeNode lca_2(int t1, int t2)
    {
        return lca_2[convert(t1)][convert(t2)];
    }

    public TypeNode gcd_1(int t1, int t2)
    {
        return gcd_1[t1][t2];
    }

    public TypeNode gcd_2(int t1, int t2)
    {
        return gcd_2[convert(t1)][convert(t2)];
    }

    public final TypeNode BOOLEAN = new TypeNode(0, BooleanType.v());
    public final TypeNode BYTE = new TypeNode(1, ByteType.v());
    public final TypeNode SHORT = new TypeNode(2, ShortType.v());
    public final TypeNode CHAR = new TypeNode(3, CharType.v());
    public final TypeNode INT = new TypeNode(4, IntType.v());
    public final TypeNode TOP = new TypeNode(5, null);
    public final TypeNode R0_1 = new TypeNode(6, null);
    public final TypeNode R0_127 = new TypeNode(7, null);
    public final TypeNode R0_32767 = new TypeNode(8, null);
    private final boolean ancestors_1[][] = {
        {
            false, false, false, false, false, true, false, false, false
        }, {
            false, false, true, false, true, true, false, false, false
        }, {
            false, false, false, false, true, true, false, false, false
        }, {
            false, false, false, false, true, true, false, false, false
        }, {
            false, false, false, false, false, true, false, false, false
        }, {
            false, false, false, false, false, false, false, false, false
        }, {
            true, true, true, true, true, true, false, true, true
        }, {
            false, true, true, true, true, true, false, false, true
        }, {
            false, false, true, true, true, true, false, false, false
        }
    };
    private final boolean ancestors_2[][] = {
        {
            false, true, true, true, true, false, false, true, true
        }, {
            false, false, true, false, true, false, false, false, false
        }, {
            false, false, false, false, true, false, false, false, false
        }, {
            false, false, false, false, true, false, false, false, false
        }, {
            false, false, false, false, false, false, false, false, false
        }, new boolean[0], new boolean[0], {
            false, true, true, true, true, false, false, false, true
        }, {
            false, false, true, true, true, false, false, false, false
        }
    };
    private final boolean descendants_1[][] = {
        {
            false, false, false, false, false, false, true, false, false
        }, {
            false, false, false, false, false, false, true, true, false
        }, {
            false, true, false, false, false, false, true, true, true
        }, {
            false, false, false, false, false, false, true, true, true
        }, {
            false, true, true, true, false, false, true, true, true
        }, {
            true, true, true, true, true, false, true, true, true
        }, {
            false, false, false, false, false, false, false, false, false
        }, {
            false, false, false, false, false, false, true, false, false
        }, {
            false, false, false, false, false, false, true, true, false
        }
    };
    private final boolean descendants_2[][] = {
        {
            false, false, false, false, false, false, false, false, false
        }, {
            true, false, false, false, false, false, false, true, false
        }, {
            true, true, false, false, false, false, false, true, true
        }, {
            true, false, false, false, false, false, false, true, true
        }, {
            true, true, true, true, false, false, false, true, true
        }, new boolean[0], new boolean[0], {
            true, false, false, false, false, false, false, false, false
        }, {
            true, false, false, false, false, false, false, true, false
        }
    };
    private final TypeNode lca_1[][];
    private final TypeNode lca_2[][];
    private final TypeNode gcd_1[][];
    private final TypeNode gcd_2[][];
}
