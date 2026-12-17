class Notification{
String recipient;
String message;
Notification(String recipient,String message){
this.recipient=recipient;
this.message=message;
}
Notification(Notification n){
this(n.recipient,n.message);
}
}
class EmailNotification extends Notification{
String subject;
boolean attachment;
EmailNotification(String recipient,String message,String subject,boolean attachment){
super(recipient,message);
this.subject=subject;
this.attachment=attachment;
}
EmailNotification(EmailNotification e){
super(e);
subject=e.subject;
attachment=e.attachment;
}
void send(){
System.out.println("Email Notification");
System.out.println("Recipient: "+recipient);
System.out.println("Subject: "+subject);
System.out.println("Message: "+message);
System.out.println("Attachment: "+attachment);
}
}
class SMSNotification extends Notification{
String phoneNumber;
int characterLimit;
SMSNotification(String recipient,String message,String phoneNumber,int characterLimit){
super(recipient,message);
this.phoneNumber=phoneNumber;
this.characterLimit=characterLimit;
}
SMSNotification(SMSNotification s){
super(s);
phoneNumber=s.phoneNumber;
characterLimit=s.characterLimit;
}
void send(){
String text=message;
if(text.length()>characterLimit){
text=text.substring(0,characterLimit);
}
System.out.println("SMS Notification");
System.out.println("Phone Number: "+phoneNumber);
System.out.println("Message: "+text);
}
}
class PushNotification extends Notification{
String deviceId;
String priority;
PushNotification(String recipient,String message,String deviceId,String priority){
super(recipient,message);
this.deviceId=deviceId;
this.priority=priority;
}
PushNotification(PushNotification p){
super(p);
deviceId=p.deviceId;
priority=p.priority;
}
void send(){
System.out.println("Push Notification");
System.out.println("Recipient: "+recipient);
System.out.println("Device ID: "+deviceId);
System.out.println("Priority: "+priority);
System.out.println("Message: "+message);
}
}
public class NotificationService{
public static void main(String[] args){
EmailNotification e=new EmailNotification("Arun","Welcome to our service","Welcome",true);
SMSNotification s=new SMSNotification("Arun","Welcome to our service","9876543210",10);
PushNotification p=new PushNotification("Arun","Welcome to our service","DEV101","High");
EmailNotification eCopy=new EmailNotification(e);
SMSNotification sCopy=new SMSNotification(s);
PushNotification pCopy=new PushNotification(p);
eCopy.send();
System.out.println();
sCopy.send();
System.out.println();
pCopy.send();
}
}