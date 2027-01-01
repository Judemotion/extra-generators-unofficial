import org.objectweb.asm.*; import org.objectweb.asm.tree.*;

import java.nio.file.*; import static org.objectweb.asm.Opcodes.*;
public class Patch {
 static final String B="io/github/lucaargolo/extragenerators/", FIX=B+"fix/", L2248="Lnet/minecraft/class_2248;";
 static Path root;
 interface Edit { void run(ClassNode c) throws Exception; }
 static void edit(String name, Edit e) throws Exception {
  Path p=root.resolve(B+name+".class"); var c=new ClassNode(); new ClassReader(Files.readAllBytes(p)).accept(c,0); e.run(c);
  var w=new ClassWriter(0); c.accept(w); Files.write(p,w.toByteArray());
  var chk=new ClassNode(); new ClassReader(w.toByteArray()).accept(chk,0);
  Check.run(w.toByteArray());
  System.out.println("patched+checked "+name);
 }
 static MethodNode find(ClassNode c,String name,String descPart){
  var l=c.methods.stream().filter(m->m.name.equals(name)&&m.desc.contains(descPart)&&(m.access&ACC_BRIDGE)==0).toList();
  if(l.size()!=1) throw new IllegalStateException(c.name+"."+name+" matches "+l.size()); return l.get(0); }
 /** prepends: if (cond) { body; return } */
 static void prepend(MethodNode m,InsnList cond,InsnList body){
  var skip=new LabelNode(); var out=new InsnList(); out.add(cond); out.add(new JumpInsnNode(IFEQ,skip)); out.add(body); out.add(skip);
  out.add(new FrameNode(F_SAME,0,null,0,null)); m.instructions.insert(out); m.maxStack=Math.max(m.maxStack,6); }
 static InsnList isThermo(String owner){ var i=new InsnList(); i.add(new VarInsnNode(ALOAD,0)); i.add(new FieldInsnNode(GETFIELD,owner,"block",L2248));
  i.add(new MethodInsnNode(INVOKESTATIC,FIX+"ThermoScene","is","("+L2248+")Z")); return i; }
 static InsnList list(AbstractInsnNode... n){ var i=new InsnList(); for(var x:n) i.add(x); return i; }
 public static void main(String[] a) throws Exception {
  root=Paths.get(a[0]);
  String cat=B+"compat/JeiCategory", emi=B+"compat/GeneratorEmiRecipe";
  String J="L"+B+"compat/JeiRecipe;";
  edit("compat/JeiCategory",c->{
   prepend(find(c,"getHeight","()I"),isThermo(cat),list(new IntInsnNode(BIPUSH,92),new InsnNode(IRETURN)));
   prepend(find(c,"setRecipe","compat/JeiRecipe;"),isThermo(cat),list(new VarInsnNode(ALOAD,1),new VarInsnNode(ALOAD,2),
     new MethodInsnNode(INVOKESTATIC,FIX+"ThermoJei","slots","(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;"+J+")V"),new InsnNode(RETURN)));
   prepend(find(c,"draw","compat/JeiRecipe;"),isThermo(cat),list(new VarInsnNode(ALOAD,3),new VarInsnNode(ALOAD,1),
     new MethodInsnNode(INVOKESTATIC,FIX+"ThermoJei","draw","(Lnet/minecraft/class_332;"+J+")V"),new InsnNode(RETURN)));
  });
  edit("compat/GeneratorEmiRecipe",c->{
   prepend(find(c,"getDisplayHeight","()I"),isThermo(emi),list(new IntInsnNode(BIPUSH,92),new InsnNode(IRETURN)));
   prepend(find(c,"addWidgets","WidgetHolder;"),isThermo(emi),list(new VarInsnNode(ALOAD,1),
     new VarInsnNode(ALOAD,0),new FieldInsnNode(GETFIELD,emi,"recipeInputs","Ljava/util/List;"),
     new VarInsnNode(ALOAD,0),new FieldInsnNode(GETFIELD,emi,"temperature","Ljava/lang/Integer;"),
     new MethodInsnNode(INVOKESTATIC,FIX+"ThermoEmi","widgets","(Ldev/emi/emi/api/widget/WidgetHolder;Ljava/util/List;Ljava/lang/Integer;)V"),new InsnNode(RETURN)));
  });
  edit("network/PacketCompendium",c->{
   var m=find(c,"onInitialize$lambda$31$lambda$30","class_3222;)V");  // (World, BlockPos, Player)
   var cont=new LabelNode();
   var i=list(new VarInsnNode(ALOAD,2),new VarInsnNode(ALOAD,1),
     new MethodInsnNode(INVOKESTATIC,FIX+"TankGuard","allowed","(Lnet/minecraft/class_1657;Lnet/minecraft/class_2338;)Z"),
     new JumpInsnNode(IFNE,cont),new InsnNode(RETURN),cont,new FrameNode(F_SAME,0,null,0,null));
   m.instructions.insert(i); m.maxStack=Math.max(m.maxStack,2);
  });
 }
}
