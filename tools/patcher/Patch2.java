import org.objectweb.asm.*; import org.objectweb.asm.tree.*; import java.nio.file.*;
import static org.objectweb.asm.Opcodes.*;
public class Patch2 {
 static final String B="io/github/lucaargolo/extragenerators/";
 static Path root;
 interface Edit { void run(ClassNode c) throws Exception; }
 static void edit(String name, Edit e) throws Exception {
  Path p=root.resolve(B+name+".class"); var c=new ClassNode(); new ClassReader(Files.readAllBytes(p)).accept(c,0); e.run(c);
  var w=new ClassWriter(0); c.accept(w); Files.write(p,w.toByteArray()); Check.run(w.toByteArray()); System.out.println("patched+checked "+name); }
 public static void main(String[] a) throws Exception {
  root=Paths.get(a[0]);
  // deepslate: hardness 3.0, blast resistance 6.0
  edit("common/block/AbstractGeneratorBlock", c->{ for(var m:c.methods) if(m.name.equals("<init>")) {
    var i=new InsnList(); i.add(new VarInsnNode(ALOAD,1)); i.add(new LdcInsnNode(3.0f)); i.add(new LdcInsnNode(6.0f));
    i.add(new MethodInsnNode(INVOKEVIRTUAL,"net/minecraft/class_4970$class_2251","method_9629","(FF)Lnet/minecraft/class_4970$class_2251;"));
    i.add(new InsnNode(POP)); m.instructions.insert(i); m.maxStack=Math.max(m.maxStack,4); } });
  edit("ExtraGenerators", c->{ int n=0; for(var m:c.methods) if(m.name.equals("onInitialize")) { n++;
    m.instructions.insert(new MethodInsnNode(INVOKESTATIC,B+"fix/Wrench","register","()V")); }
    if(n!=1) throw new IllegalStateException("onInitialize "+n); });
  // item tooltip read a key that the machines never write
  edit("common/block/BlockCompendium", c->replace(c));
  for(var f:Files.newDirectoryStream(root.resolve(B+"common/block"),"BlockCompendium$registerBlockItems*.class"))
   edit("common/block/"+f.getFileName().toString().replace(".class",""), c->replace(c));
 }
 static void replace(ClassNode c){ for(var m:c.methods) for(var i:m.instructions) if(i instanceof LdcInsnNode l && "storedPower".equals(l.cst)) { l.cst="storedEnergy"; System.out.println("  tooltip key in "+c.name); } }
}
