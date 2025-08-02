package linear;
class SNode{
	int data;
	SNode next;
	public SNode(int data) {
		this.data=data;
	}
}

public class stack {
      static SNode top;
      static int count=-1;
      
      public static void push(int data) {
    	  SNode node=new SNode(data);
    	  if(count==-1) {
    		  System.out.println("stack is empty");
    		  return;
    	  }
      }
 
public static void main(String[]args) {
	push(3);
}
}
