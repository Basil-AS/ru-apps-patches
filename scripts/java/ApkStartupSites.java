import com.android.tools.smali.dexlib2.iface.*;
import com.android.tools.smali.dexlib2.iface.instruction.*;
import com.android.tools.smali.dexlib2.util.ReferenceUtil;
import java.util.*;
public class ApkStartupSites {
 public static void main(String[] args) throws Exception {
  ApkMethodDiff.each(args[0],(c,m)->{
   var impl=m.getImplementation();if(impl==null)return;
   List<String> hits=new ArrayList<>();
   for(var ins:impl.getInstructions())if(ins instanceof ReferenceInstruction r){
    String ref=ReferenceUtil.getReferenceString(r.getReference());
    if(ref.startsWith("Ljava/lang/System;->load")||ref.startsWith("Ljava/lang/Runtime;->load")||ref.startsWith("Ljava/lang/System;->exit")||ref.startsWith("Ljava/lang/Runtime;->exit")||ref.startsWith("Ljava/lang/Runtime;->halt")||ref.startsWith("Landroid/os/Process;->killProcess")||ref.startsWith("Lcom/alibaba/wireless/security/open/SecurityGuardManager;->getInstance")||ref.startsWith("Lcom/my/tracker/MyTracker;->initTracker")||ref.startsWith("Lio/appmetrica/analytics/AppMetrica;->activate"))hits.add(ref);
   }
   if(!hits.isEmpty()){
    StringBuilder hitsJson=new StringBuilder("[");
    for(int i=0;i<hits.size();i++){if(i>0)hitsJson.append(',');hitsJson.append(ApkMethodDiff.q(hits.get(i)));}
    hitsJson.append(']');
    System.out.println("{\"method\":"+ApkMethodDiff.q(ApkMethodDiff.desc(m))+",\"hits\":"+hitsJson+",\"canonical\":"+ApkMethodDiff.q(ApkMethodDiff.canonical(m))+"}");
   }
  });
 }
}
