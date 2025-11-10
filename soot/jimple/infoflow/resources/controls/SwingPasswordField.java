// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwingPasswordField.java

package soot.jimple.infoflow.resources.controls;

import java.util.Collections;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

// Referenced classes of package soot.jimple.infoflow.resources.controls:
//            JavaSwingLayoutControl

public class SwingPasswordField extends JavaSwingLayoutControl
{

    public SwingPasswordField()
    {
    }

    public boolean isSensitive()
    {
        return true;
    }

    public ISourceSinkDefinition getSourceDefinition()
    {
        return UI_PASSWORD_SOURCE_DEF;
    }

    protected static final ISourceSinkDefinition UI_PASSWORD_SOURCE_DEF;

    static 
    {
        UI_PASSWORD_SOURCE_DEF = new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.fromPathElements("javax.swing.JPasswordField", Collections.singletonList("content"), Collections.singletonList("java.lang.String"), SourceSinkType.Source)), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
        UI_PASSWORD_SOURCE_DEF.setCategory(new ISourceSinkCategory() {

            public String getHumanReadableDescription()
            {
                return "Password Input";
            }

            public String toString()
            {
                return "Password Input";
            }

            public String getID()
            {
                return "PASSWORD";
            }

        }
);
    }
}
