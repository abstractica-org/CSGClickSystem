package org.abstractica.clicksystem.examples;

import org.abstractica.clicksystem.ClickSystem;
import org.abstractica.clicksystem.ClickSystemFactory;
import org.abstractica.javacsg.Geometry3D;
import org.abstractica.javacsg.JavaCSG;
import org.abstractica.javacsg.JavaCSGFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Double clickers with plain (non-clicking) ends, as test printed for system_12_8_6_medium on 2026-12-10:
 * click 12 / click 12, click 12 / plain 12, click 6 / plain 12 and plain 12 / plain 12, lying on a flat (print orientation).
 */
public class PlainEndExample
{
    public static void main(String[] args)
    {
        JavaCSG csg = JavaCSGFactory.createDefault();
        ClickSystem cs = ClickSystemFactory.system_12_8_6_medium(csg);
        double u = cs.getUnit();
        List<Geometry3D> pins = new ArrayList<>();
        pins.add(cs.getDoubleClicker(u, u, 0));                 // both ends click (same as getDoubleClicker(u, true, u, true, 0))
        pins.add(cs.getDoubleClicker(u, true, u, false, 0));
        pins.add(cs.getDoubleClicker(0.5*u, true, u, false, 0));
        pins.add(cs.getDoubleClicker(u, false, u, false, 0));
        List<Geometry3D> placed = new ArrayList<>();
        for(int i = 0; i < pins.size(); i++)
        {
            placed.add(csg.translate3DX(i*15).transform(pins.get(i)));
        }
        csg.view(csg.union3D(placed));
    }
}
