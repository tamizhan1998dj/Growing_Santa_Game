import java.util.*;
public class Project2 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter row:");
int r=sc.nextInt();//5
System.out.println("Enter column:");
int c=sc.nextInt();//5
while(r<2 || c<2){
    System.out.println("rows and columns must 2 or above");
    r=sc.nextInt();
    c=sc.nextInt();
}
String arr[][]=new String[r][c];
final String head= "🎅";
final String body = "⭐";
final String gift = "🎁";
final String empty = "⬜";
final String exitgate= "🚧";
for(int i=0;i<r;i++){
    for(int j=0;j<c;j++){
        arr[i][j]=empty;
    }
}
System.out.println("Enter no.of.gifts: ");
int giftcount=sc.nextInt();
while(giftcount<1 || giftcount>r*c-2){
    System.out.println("Enter a number from 1 to "+(r*c-2)+":");
    giftcount=sc.nextInt();
}
int giftrem=giftcount;
int score=0;
int moves=0;
boolean exit=true;
boolean gate=false;
boolean won=false;
int exitr=0;
int exitc=0;
String msg="";
List<Integer[]>sarr=new ArrayList<>();
int snr=(int)(Math.random()*r);
int snc=(int)(Math.random()*c);
arr[snr][snc]=head;
sarr.add(new Integer[]{snr,snc});
int giftr;
int giftc;
do{
    giftr=(int)(Math.random()*r);
    giftc=(int)(Math.random()*c);
}while(!arr[giftr][giftc].equals(empty));
arr[giftr][giftc]=gift;
while(exit)
{
System.out.println("_____________________________");
System.out.println("        🎅Santa game");
System.out.println("___________________________");
System.out.println("score: "+score);
System.out.println("gifts collected: "+(giftcount-giftrem)+"/"+giftcount);
System.out.println("gifts remaining: "+giftrem);
System.out.println("santa length: "+sarr.size());
System.out.println("moves: "+moves);
System.out.println();
for(int i=0;i<r;i++){//display
    for(int j=0;j<c;j++){
      System.out.print(arr[i][j]);
    }
    System.out.println();
}
System.out.println();
if(!msg.equals("")){
    System.out.println(msg);
    msg="";
}
if(gate){
    System.out.println("exit gate is opened !!");
}
System.out.print("enter your move (w/s/a/d): ");
char move=sc.next().charAt(0);
if(move=='W'|| move=='w'){
  if(snr==0){
    snr=r-1;
  }
  else{
    snr--;
  }
}
else if(move=='S' || move=='s'){
  if(snr==r-1){
    snr=0;
  }
  else{
    snr++;
  }
}
else if(move=='A' || move=='a'){
  if(snc==0){
    snc=c-1;
  }
  else{
    snc--;
  }
}
else if(move=='D' || move=='d'){
  if(snc==c-1){
    snc=0;
  }
  else{
    snc++;
  }
}
else if(move=='q' || move=='Q'){
  System.out.println("game mudinjiruchu dude !!");
  break;
}
else{
  msg="invalid move";
  continue;
}
moves++;
if(gate && snr==exitr && snc==exitc){
    won=true;
    break;
}
boolean eat=giftrem>0 && snr==giftr && snc==giftc;
if(!eat){
    Integer tail[]=sarr.remove(sarr.size()-1);
    arr[tail[0]][tail[1]]=empty;
}
for(int i=0;i<sarr.size();i++){
    if(sarr.get(i)[0]==snr && sarr.get(i)[1]==snc){
        while(sarr.size()>i){
            Integer cut[]=sarr.remove(sarr.size()-1);
            arr[cut[0]][cut[1]]=empty;
        }
        msg="santa got accident !!";
        break;
    }
}
if(sarr.size()>0){
    arr[sarr.get(0)[0]][sarr.get(0)[1]]=body;
}
sarr.add(0,new Integer[]{snr,snc});
arr[snr][snc]=head;
if(eat){
    score++;
    giftrem--;
    msg="gift collected";
    if(giftrem>0){
        do{
            giftr=(int)(Math.random()*r);
            giftc=(int)(Math.random()*c);
        }while(!arr[giftr][giftc].equals(empty));
        arr[giftr][giftc]=gift;
    }
    else{
        do{
            exitr=(int)(Math.random()*r);
            exitc=(int)(Math.random()*c);
        }while(!arr[exitr][exitc].equals(empty));
        arr[exitr][exitc]=exitgate;
        gate=true;
        System.out.println("Vazhthukal exit gate is opened !!");
    }
}
}
if(won){
   System.out.println();
    System.out.println("Vazhthukal you win");
    System.out.println("game mudinjiruchu Buddy !!");
}
System.out.println();
System.out.println("final score: "+score);
System.out.println("gifts collected: "+(giftcount-giftrem));
System.out.println("santa length: "+sarr.size());
System.out.println("total moves:"+moves);
}
}