class CharAtDemo {     
    public static void main(String[] args) { 
                char ch = "abc".charAt(1);      
                   System.out.println("\"abc\".charAt(1) = " + ch);  
                            String s = "Hello";   
                                  for (int i = 0; i < s.length(); i++)     
                                            System.out.println("Index " + i + " : " + s.charAt(i));           
                                               String text = "Object Oriented";   
                                                     int vowels = 0;     
                                                         for (int i = 0; i < text.length(); i++) {  
                                                                       char c = Character.toLowerCase(text.charAt(i));           
                                                                         if ("aeiou".indexOf(c) != -1) vowels++;         
                                                                        }         
 System.out.println("Vowels in \"" + text + "\": " + vowels);     } 
} 
