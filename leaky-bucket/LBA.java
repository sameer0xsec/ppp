import java.util.*;
public class LBA{
public static void main(String args[])
{
int op;
Scanner s = new Scanner(System.in);
int remain = 0;
int bktCap = 0;
System.out.println("Enter the total capacity of the bucket: ");
bktCap = s.nextInt();
System.out.println("Enter the number of inputs(Value of n): ");
int n = s.nextInt();
int pkt[] = new int[10];
System.out.println("Enter the output datarate: ");
int dr = s.nextInt();
System.out.println("\nEnter the input values: ");
for(int i=0;i<n;i++)
{
int val = s.nextInt();
pkt[i] = val;
}
for(int i=0;i<=n; i++)
{
int total = pkt[i]+remain;
if(total>bktCap)
{
if(pkt[i]>bktCap)
{
System.out.println("Incoming packet size "+pkt[i]+" bytes is greater than bucket capacity of "+bktCap+" bytes");
}
else
{
System.out.println("Bucket Exceeded- Packet is REJECTED\n");
}
}
else
{
remain += pkt[i];
System.out.println("Incoming packet size is: "+pkt[i]);
if(remain<=dr)
{
op = remain;
remain = 0;
}
else
{
op = dr;
remain -= dr;
}
System.out.println("Packet of size "+op+" is transmitted");
System.out.println("Remaining capacity is: "+remain);
System.out.println();
}
}
} }
