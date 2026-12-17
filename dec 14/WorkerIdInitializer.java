import java.util.Arrays;
public class WorkerIdInitializer{
static void initWorkerIds(String[] workerIds,String prefix){
if(workerIds.length>=10000)
Arrays.parallelSetAll(workerIds,i->prefix+String.format("%03d",i));
else
Arrays.setAll(workerIds,i->prefix+String.format("%03d",i));
}
public static void main(String[] args){
String[] workers=new String[5];
initWorkerIds(workers,"worker-");
System.out.println(Arrays.toString(workers));
}
}