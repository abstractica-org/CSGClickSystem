package org.abstractica.clicksystem;

import org.abstractica.javacsg.Geometry3D;
import org.abstractica.javacsg.JavaCSG;

public interface ClickSystem
{
    JavaCSG getJavaCSG();
    double getUnit();

    Geometry3D getClicker(double length, double extraHeadLength);
    Geometry3D getDoubleClicker(double sideALength, double sideBLength, double extraMiddleHeadLength);

    /**
     * Double clicker whose ends are each either a clicking end or a plain (non-clicking) end that slides in a hole.
     * A plain end is round with the system's plainEndRadialClearance to the hole, and plainEndFlatClearance across
     * the flats, taken off the +Z flat; its -Z edges are chamfered 45 degrees so it prints lying on the -Z flat, as
     * the clickers do. getDoubleClicker(a, true, b, true, extra) is getDoubleClicker(a, b, extra).
     */
    Geometry3D getDoubleClicker(double sideALength, boolean sideAClicks, double sideBLength, boolean sideBClicks, double extraMiddleHeadLength);
    Geometry3D getClickerLock();

    Geometry3D getTurnHole(double length, boolean leadInTop, boolean leadInBottom, int repeats, boolean fixOverhang);
    Geometry3D getFixedHole(double length, boolean leadInTop, boolean leadInBottom, int repeats,  boolean fixOverhang);
    Geometry3D getTurnHeadThroughHole(double length, boolean fixOverhang);
    Geometry3D getFixedHeadThroughHole(double length,  boolean fixOverhang);

    //Tools
    Geometry3D getInsertTool();
    Geometry3D getRemoveTool();
    Geometry3D getLockTool();
}
