// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwingTextField.java

package soot.jimple.infoflow.resources.controls;

import java.util.Collections;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

// Referenced classes of package soot.jimple.infoflow.resources.controls:
//            JavaSwingLayoutControl

public class SwingTextField extends JavaSwingLayoutControl
{

    public SwingTextField()
    {
    }

    public ISourceSinkDefinition getSourceDefinition()
    {
        return UI_SOURCE_DEF;
    }

    protected static final ISourceSinkDefinition UI_SOURCE_DEF;

    static 
    {
        UI_SOURCE_DEF = new MethodSourceSinkDefinition(null, null, Collections.singleton(AccessPathTuple.fromPathElements("javax.swing.JTextField", Collections.singletonList("content"), Collections.singletonList("java.lang.String"), SourceSinkType.Source)), soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
        UI_SOURCE_DEF.setCategory(new ISourceSinkCategory() {

            public String getHumanReadableDescription()
            {
                return "Text Input";
            }

            public String toString()
            {
                return "Text Input";
            }

            public String getID()
            {
                return "TEXTINPUT";
            }

        }
);
    }
}
