// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextBlockDemo.java

package org.jfree.demo;

import java.awt.Font;
import javax.swing.JPanel;
import org.jfree.ui.ApplicationFrame;
import org.jfree.ui.RefineryUtilities;

// Referenced classes of package org.jfree.demo:
//            TextBlockPanel

public class TextBlockDemo extends ApplicationFrame
{

    public TextBlockDemo(String title)
    {
        super(title);
        setContentPane(createContentPane());
    }

    private JPanel createContentPane()
    {
        JPanel content = new TextBlockPanel("This is some really long text that we will use for testing purposes.  You'll need to resize the window to see how the TextBlock is dynamically updated.  Also note what happens when there is a really long word like ABCDEFGHIJKLMNOPQRSTUVWXYZ (OK, that's not really a word).", new Font("Serif", 0, 14));
        return content;
    }

    public static void main(String args[])
    {
        TextBlockDemo demo = new TextBlockDemo("TextBlock Demo");
        demo.pack();
        RefineryUtilities.centerFrameOnScreen(demo);
        demo.setVisible(true);
    }
}
