import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.analysis.*;
public class Check { public static void run(byte[] b) throws Exception { var c=new ClassNode(); new ClassReader(b).accept(c,0);
 for(var m:c.methods) new Analyzer<>(new BasicVerifier()).analyze(c.name,m); } }
