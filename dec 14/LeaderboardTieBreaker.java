import java.util.*;
public class LeaderboardTieBreaker{
static void rankPlayers(String[] players,int[] scores){
Integer[] index=new Integer[players.length];
for(int i=0;i<index.length;i++)index[i]=i;
Arrays.sort(index,(a,b)->scores[b]!=scores[a]?Integer.compare(scores[b],scores[a]):players[a].compareToIgnoreCase(players[b]));
String[] result=new String[players.length];
for(int i=0;i<index.length;i++)result[i]=players[index[i]];
System.arraycopy(result,0,players,0,players.length);
}
public static void main(String[] args){
String[] p={"John","alex","Mike"};
int[] s={80,95,80};
rankPlayers(p,s);
System.out.println(Arrays.toString(p));
}
}