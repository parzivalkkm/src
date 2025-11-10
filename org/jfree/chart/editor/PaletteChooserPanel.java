// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaletteChooserPanel.java

package org.jfree.chart.editor;

import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import org.jfree.chart.plot.ColorPalette;
import org.jfree.chart.plot.RainbowPalette;

// Referenced classes of package org.jfree.chart.editor:
//            PaletteSample

/**
 * @deprecated Class PaletteChooserPanel is deprecated
 */

class PaletteChooserPanel extends JPanel
{

    public PaletteChooserPanel(PaletteSample current, PaletteSample available[])
    {
        setLayout(new BorderLayout());
        selector = new JComboBox(available);
        selector.setSelectedItem(current);
        selector.setRenderer(new PaletteSample(new RainbowPalette()));
        add(selector);
    }

    public ColorPalette getSelectedPalette()
    {
        PaletteSample sample = (PaletteSample)selector.getSelectedItem();
        return sample.getPalette();
    }

    private JComboBox selector;
}
