// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGIntermediateRep.java

package soot.util.cfgcmd;

import soot.Body;
import soot.baf.Baf;
import soot.grimp.Grimp;
import soot.jimple.JimpleBody;
import soot.shimple.Shimple;

// Referenced classes of package soot.util.cfgcmd:
//            CFGOptionMatcher

public abstract class CFGIntermediateRep extends CFGOptionMatcher.CFGOption
{

    private CFGIntermediateRep(String name)
    {
        super(name);
    }

    public abstract Body getBody(JimpleBody jimplebody);

    public static CFGIntermediateRep getIR(String name)
    {
        return (CFGIntermediateRep)irOptions.match(name);
    }

    public static String help(int initialIndent, int rightMargin, int hangingIndent)
    {
        return irOptions.help(initialIndent, rightMargin, hangingIndent);
    }


    public static final CFGIntermediateRep JIMPLE_IR;
    public static final CFGIntermediateRep BAF_IR;
    public static final CFGIntermediateRep GRIMP_IR;
    public static final CFGIntermediateRep SHIMPLE_IR;
    public static final CFGIntermediateRep VIA_SHIMPLE_JIMPLE_IR;
    private static final CFGOptionMatcher irOptions;

    static 
    {
        JIMPLE_IR = new CFGIntermediateRep("jimple") {

            public Body getBody(JimpleBody b)
            {
                return b;
            }

        }
;
        BAF_IR = new CFGIntermediateRep("baf") {

            public Body getBody(JimpleBody b)
            {
                return Baf.v().newBody(b);
            }

        }
;
        GRIMP_IR = new CFGIntermediateRep("grimp") {

            public Body getBody(JimpleBody b)
            {
                return Grimp.v().newBody(b, "gb");
            }

        }
;
        SHIMPLE_IR = new CFGIntermediateRep("shimple") {

            public Body getBody(JimpleBody b)
            {
                return Shimple.v().newBody(b);
            }

        }
;
        VIA_SHIMPLE_JIMPLE_IR = new CFGIntermediateRep("viaShimpleJimple") {

            public Body getBody(JimpleBody b)
            {
                return Shimple.v().newJimpleBody(Shimple.v().newBody(b));
            }

        }
;
        irOptions = new CFGOptionMatcher(new CFGIntermediateRep[] {
            JIMPLE_IR, BAF_IR, GRIMP_IR, SHIMPLE_IR, VIA_SHIMPLE_JIMPLE_IR
        });
    }
}
