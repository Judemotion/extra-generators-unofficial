package net.fabricmc.fabric.api.event.player; import net.minecraft.*; import net.fabricmc.fabric.api.event.Event;
public final class PlayerBlockBreakEvents { public static final Event<Before> BEFORE=null;
 public interface Before { boolean beforeBlockBreak(class_1937 w,class_1657 p,class_2338 pos,class_2680 s,class_2586 be); } }
